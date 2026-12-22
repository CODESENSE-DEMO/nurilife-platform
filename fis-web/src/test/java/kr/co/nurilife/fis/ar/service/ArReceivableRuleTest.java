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

/** 미수채권 : 검증, 산식, 연계파일, 상태 전이 */
public class ArReceivableRuleTest {

	private static ArReceivableVO sample() {
		ArReceivableVO vo = new ArReceivableVO();
		vo.setRecvNo("AR000002024001");
		vo.setOccurDt("20240602");
		vo.setDueDt("20240615");
		vo.setDebtorCd("DE00005091");
		vo.setDebtorNm("박도윤");
		vo.setRecvTypeCd("03");
		vo.setPrincipalAmt("300000");
		vo.setInterestAmt("1000000");
		vo.setCollectAmt("650000");
		vo.setBadDebtYn("Y");
		vo.setGuaranteeYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ArReceivableValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ArReceivableVO vo = sample();
		vo.setRecvNo("");
		assertEquals(1, ArReceivableValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ArReceivableVO vo = sample();
		vo.setOccurDt("20230230");
		assertFalse(ArReceivableValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_collectAmt_principalAmt() {
		ArReceivableVO vo = sample();
		vo.setCollectAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPrincipalAmt()).add(AmtUtil.toDec(vo.getInterestAmt())).add(BigDecimal.ONE)));
		assertFalse(ArReceivableValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_occurDt_dueDt() {
		ArReceivableVO vo = sample();
		vo.setOccurDt(DtUtil.addDays(vo.getDueDt(), 1));
		assertFalse(ArReceivableValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ArReceivableIfRecord record = new ArReceivableIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ArReceivableVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ArReceivableIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRecvNo(), list.get(0).getRecvNo());
		assertEquals(sample().getOccurDt(), list.get(0).getOccurDt());
		assertEquals(sample().getDueDt(), list.get(0).getDueDt());
		assertEquals(sample().getDebtorCd(), list.get(0).getDebtorCd());
		assertEquals(sample().getDebtorNm(), list.get(0).getDebtorNm());
		assertEquals(sample().getRecvTypeCd(), list.get(0).getRecvTypeCd());
		assertEquals(sample().getPrincipalAmt(), list.get(0).getPrincipalAmt());
		assertEquals(sample().getInterestAmt(), list.get(0).getInterestAmt());
		assertEquals(sample().getCollectAmt(), list.get(0).getCollectAmt());
		assertEquals(sample().getBadDebtYn(), list.get(0).getBadDebtYn());
		assertEquals(sample().getGuaranteeYn(), list.get(0).getGuaranteeYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ArReceivableIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ArReceivableIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ArReceivableIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ArReceivableFlow.INIT;
		state = ArReceivableFlow.RULE.next("requestAprv", state);
		state = ArReceivableFlow.RULE.next("approve", state);
		state = ArReceivableFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ArReceivableFlow.RULE.next("post", ArReceivableFlow.INIT);
	}
}
