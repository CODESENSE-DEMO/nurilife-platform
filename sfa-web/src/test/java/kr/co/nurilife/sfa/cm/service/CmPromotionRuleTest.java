package kr.co.nurilife.sfa.cm.service;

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

/** 시책 : 검증, 산식, 연계파일, 상태 전이 */
public class CmPromotionRuleTest {

	private static CmPromotionVO sample() {
		CmPromotionVO vo = new CmPromotionVO();
		vo.setPromoNo("CP000002024001");
		vo.setPromoNm("시책명 1");
		vo.setApplyStartDt("20240502");
		vo.setApplyEndDt("20240511");
		vo.setProdCatCd("02");
		vo.setMinContCnt("162");
		vo.setMinPremAmt("300000");
		vo.setRewardAmt("100000");
		vo.setRewardLimitAmt("500000");
		vo.setDupYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CmPromotionValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CmPromotionVO vo = sample();
		vo.setPromoNo("");
		assertEquals(1, CmPromotionValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CmPromotionVO vo = sample();
		vo.setApplyStartDt("20230230");
		assertFalse(CmPromotionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyStartDt_applyEndDt() {
		CmPromotionVO vo = sample();
		vo.setApplyStartDt(DtUtil.addDays(vo.getApplyEndDt(), 1));
		assertFalse(CmPromotionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_rewardAmt_rewardLimitAmt() {
		CmPromotionVO vo = sample();
		vo.setRewardAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getRewardLimitAmt()).add(BigDecimal.ONE)));
		assertFalse(CmPromotionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CmPromotionIfRecord record = new CmPromotionIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CmPromotionVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CmPromotionIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getPromoNo(), list.get(0).getPromoNo());
		assertEquals(sample().getPromoNm(), list.get(0).getPromoNm());
		assertEquals(sample().getApplyStartDt(), list.get(0).getApplyStartDt());
		assertEquals(sample().getApplyEndDt(), list.get(0).getApplyEndDt());
		assertEquals(sample().getProdCatCd(), list.get(0).getProdCatCd());
		assertEquals(sample().getMinContCnt(), list.get(0).getMinContCnt());
		assertEquals(sample().getMinPremAmt(), list.get(0).getMinPremAmt());
		assertEquals(sample().getRewardAmt(), list.get(0).getRewardAmt());
		assertEquals(sample().getRewardLimitAmt(), list.get(0).getRewardLimitAmt());
		assertEquals(sample().getDupYn(), list.get(0).getDupYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CmPromotionIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CmPromotionIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CmPromotionIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CmPromotionFlow.INIT;
		state = CmPromotionFlow.RULE.next("assign", state);
		state = CmPromotionFlow.RULE.next("start", state);
		state = CmPromotionFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CmPromotionFlow.RULE.next("complete", CmPromotionFlow.INIT);
	}
}
