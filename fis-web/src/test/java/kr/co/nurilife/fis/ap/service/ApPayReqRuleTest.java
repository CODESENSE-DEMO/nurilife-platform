package kr.co.nurilife.fis.ap.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 지급요청 : 검증, 산식, 연계파일, 상태 전이 */
public class ApPayReqRuleTest {

	private static ApPayReqVO sample() {
		ApPayReqVO vo = new ApPayReqVO();
		vo.setPayReqNo("APR00002024001");
		vo.setReqDt("20230303");
		vo.setPayDueDt("20230312");
		vo.setVendorCd("AV02024001");
		vo.setVendorNm("거래처명 1");
		vo.setBankCd("521");
		vo.setAcctNo("AC00004006");
		vo.setSupplyAmt("500000");
		vo.setVatAmt("300000");
		vo.setPayAmt("800000");
		vo.setPayTypeCd("05");
		vo.setUrgentYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ApPayReqValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ApPayReqVO vo = sample();
		vo.setPayReqNo("");
		assertEquals(1, ApPayReqValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ApPayReqVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(ApPayReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_payAmt_supplyAmt() {
		ApPayReqVO vo = sample();
		vo.setPayAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSupplyAmt()).add(AmtUtil.toDec(vo.getVatAmt())).add(BigDecimal.ONE)));
		assertFalse(ApPayReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_payAmt() {
		ApPayReqVO vo = sample();
		vo.setPayAmt("0");
		ApPayReqValidator.calculate(vo);
		assertEquals("800000", vo.getPayAmt());
		assertTrue(ApPayReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_payDueDt() {
		ApPayReqVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getPayDueDt(), 1));
		assertFalse(ApPayReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ApPayReqIfRecord record = new ApPayReqIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ApPayReqVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ApPayReqIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getPayReqNo(), list.get(0).getPayReqNo());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getPayDueDt(), list.get(0).getPayDueDt());
		assertEquals(sample().getVendorCd(), list.get(0).getVendorCd());
		assertEquals(sample().getVendorNm(), list.get(0).getVendorNm());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getAcctNo(), list.get(0).getAcctNo());
		assertEquals(sample().getSupplyAmt(), list.get(0).getSupplyAmt());
		assertEquals(sample().getVatAmt(), list.get(0).getVatAmt());
		assertEquals(sample().getPayAmt(), list.get(0).getPayAmt());
		assertEquals(sample().getPayTypeCd(), list.get(0).getPayTypeCd());
		assertEquals(sample().getUrgentYn(), list.get(0).getUrgentYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ApPayReqIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ApPayReqIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ApPayReqIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ApPayReqFlow.INIT;
		state = ApPayReqFlow.RULE.next("requestAprv", state);
		state = ApPayReqFlow.RULE.next("approve", state);
		state = ApPayReqFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ApPayReqFlow.RULE.next("post", ApPayReqFlow.INIT);
	}
}
