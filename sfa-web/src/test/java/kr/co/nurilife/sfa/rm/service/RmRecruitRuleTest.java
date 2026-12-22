package kr.co.nurilife.sfa.rm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 위촉 : 검증, 산식, 연계파일, 상태 전이 */
public class RmRecruitRuleTest {

	private static RmRecruitVO sample() {
		RmRecruitVO vo = new RmRecruitVO();
		vo.setRecruitNo("RR000002024001");
		vo.setAgentNm("최지우");
		vo.setMobileNo("010-7854-8993");
		vo.setOrgCd("OR4632");
		vo.setRecruiterCd("RE005846");
		vo.setApplyDt("20240606");
		vo.setRecruitDt("20240608");
		vo.setCareerTypeCd("01");
		vo.setSettleAmt("1000000");
		vo.setGuaranteeAmt("1000000");
		vo.setCrossSellYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RmRecruitValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RmRecruitVO vo = sample();
		vo.setRecruitNo("");
		assertEquals(1, RmRecruitValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RmRecruitVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(RmRecruitValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyDt_recruitDt() {
		RmRecruitVO vo = sample();
		vo.setApplyDt(DtUtil.addDays(vo.getRecruitDt(), 1));
		assertFalse(RmRecruitValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RmRecruitIfRecord record = new RmRecruitIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RmRecruitVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RmRecruitIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRecruitNo(), list.get(0).getRecruitNo());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getMobileNo(), list.get(0).getMobileNo());
		assertEquals(sample().getOrgCd(), list.get(0).getOrgCd());
		assertEquals(sample().getRecruiterCd(), list.get(0).getRecruiterCd());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getRecruitDt(), list.get(0).getRecruitDt());
		assertEquals(sample().getCareerTypeCd(), list.get(0).getCareerTypeCd());
		assertEquals(sample().getSettleAmt(), list.get(0).getSettleAmt());
		assertEquals(sample().getGuaranteeAmt(), list.get(0).getGuaranteeAmt());
		assertEquals(sample().getCrossSellYn(), list.get(0).getCrossSellYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RmRecruitIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RmRecruitIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RmRecruitIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RmRecruitFlow.INIT;
		state = RmRecruitFlow.RULE.next("assign", state);
		state = RmRecruitFlow.RULE.next("start", state);
		state = RmRecruitFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RmRecruitFlow.RULE.next("complete", RmRecruitFlow.INIT);
	}
}
