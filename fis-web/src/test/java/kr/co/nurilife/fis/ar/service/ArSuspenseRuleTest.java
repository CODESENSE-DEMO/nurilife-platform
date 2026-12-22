package kr.co.nurilife.fis.ar.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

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

/** 가수금 : 검증, 산식, 연계파일, 상태 전이 */
public class ArSuspenseRuleTest {

	private static ArSuspenseVO sample() {
		ArSuspenseVO vo = new ArSuspenseVO();
		vo.setSuspNo("AS000002024001");
		vo.setDepositDt("20231005");
		vo.setBankCd("579");
		vo.setDepositorNm("이서연");
		vo.setDepositAmt("100000");
		vo.setClearAmt("50000");
		vo.setClearDueDt("20231021");
		vo.setSuspTypeCd("04");
		vo.setContNo("CO00000471");
		vo.setAutoMatchYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ArSuspenseValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ArSuspenseVO vo = sample();
		vo.setSuspNo("");
		assertEquals(1, ArSuspenseValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ArSuspenseVO vo = sample();
		vo.setDepositDt("20230230");
		assertFalse(ArSuspenseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_clearAmt_depositAmt() {
		ArSuspenseVO vo = sample();
		vo.setClearAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getDepositAmt()).add(BigDecimal.ONE)));
		assertFalse(ArSuspenseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_depositDt_clearDueDt() {
		ArSuspenseVO vo = sample();
		vo.setDepositDt(DtUtil.addDays(vo.getClearDueDt(), 1));
		assertFalse(ArSuspenseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ArSuspenseIfRecord record = new ArSuspenseIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ArSuspenseVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ArSuspenseIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSuspNo(), list.get(0).getSuspNo());
		assertEquals(sample().getDepositDt(), list.get(0).getDepositDt());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getDepositorNm(), list.get(0).getDepositorNm());
		assertEquals(sample().getDepositAmt(), list.get(0).getDepositAmt());
		assertEquals(sample().getClearAmt(), list.get(0).getClearAmt());
		assertEquals(sample().getClearDueDt(), list.get(0).getClearDueDt());
		assertEquals(sample().getSuspTypeCd(), list.get(0).getSuspTypeCd());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getAutoMatchYn(), list.get(0).getAutoMatchYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ArSuspenseIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ArSuspenseIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ArSuspenseIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ArSuspenseFlow.INIT;
		state = ArSuspenseFlow.RULE.next("requestAprv", state);
		state = ArSuspenseFlow.RULE.next("approve", state);
		state = ArSuspenseFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ArSuspenseFlow.RULE.next("post", ArSuspenseFlow.INIT);
	}
}
