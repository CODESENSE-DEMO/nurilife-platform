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

/** 캠페인 : 검증, 산식, 연계파일, 상태 전이 */
public class CmCampaignRuleTest {

	private static CmCampaignVO sample() {
		CmCampaignVO vo = new CmCampaignVO();
		vo.setCampNo("CC000002024001");
		vo.setCampNm("캠페인명 1");
		vo.setCampTypeCd("05");
		vo.setStartDt("20230324");
		vo.setEndDt("20230324");
		vo.setTargetCnt("320");
		vo.setBudgetAmt("500000");
		vo.setUsedAmt("100000");
		vo.setGoalRate("7.7");
		vo.setOwnerDeptCd("OW00000491");
		vo.setContactLimitCnt("121");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CmCampaignValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CmCampaignVO vo = sample();
		vo.setCampNo("");
		assertEquals(1, CmCampaignValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CmCampaignVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(CmCampaignValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		CmCampaignVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(CmCampaignValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_usedAmt_budgetAmt() {
		CmCampaignVO vo = sample();
		vo.setUsedAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getBudgetAmt()).add(BigDecimal.ONE)));
		assertFalse(CmCampaignValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CmCampaignIfRecord record = new CmCampaignIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CmCampaignVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CmCampaignIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCampNo(), list.get(0).getCampNo());
		assertEquals(sample().getCampNm(), list.get(0).getCampNm());
		assertEquals(sample().getCampTypeCd(), list.get(0).getCampTypeCd());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getTargetCnt(), list.get(0).getTargetCnt());
		assertEquals(sample().getBudgetAmt(), list.get(0).getBudgetAmt());
		assertEquals(sample().getUsedAmt(), list.get(0).getUsedAmt());
		assertEquals(sample().getGoalRate(), list.get(0).getGoalRate());
		assertEquals(sample().getOwnerDeptCd(), list.get(0).getOwnerDeptCd());
		assertEquals(sample().getContactLimitCnt(), list.get(0).getContactLimitCnt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CmCampaignIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CmCampaignIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CmCampaignIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CmCampaignFlow.INIT;
		state = CmCampaignFlow.RULE.next("assign", state);
		state = CmCampaignFlow.RULE.next("start", state);
		state = CmCampaignFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CmCampaignFlow.RULE.next("complete", CmCampaignFlow.INIT);
	}
}
