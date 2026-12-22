package kr.co.nurilife.dws.rp.service;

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

/** 감독보고 : 검증, 산식, 연계파일, 상태 전이 */
public class RpRegulatoryRuleTest {

	private static RpRegulatoryVO sample() {
		RpRegulatoryVO vo = new RpRegulatoryVO();
		vo.setRegReportNo("RR000002024001");
		vo.setRegReportNm("보고서명 1");
		vo.setAgencyCd("03");
		vo.setBaseYm("202303");
		vo.setDueDt("20230324");
		vo.setSubmitDt("20230323");
		vo.setItemCnt("229");
		vo.setTotAmt("2500000");
		vo.setResubmitCnt("291");
		vo.setLateYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RpRegulatoryValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RpRegulatoryVO vo = sample();
		vo.setRegReportNo("");
		assertEquals(1, RpRegulatoryValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RpRegulatoryVO vo = sample();
		vo.setDueDt("20230230");
		assertFalse(RpRegulatoryValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_submitDt_dueDt() {
		RpRegulatoryVO vo = sample();
		vo.setSubmitDt(DtUtil.addDays(vo.getDueDt(), 1));
		assertFalse(RpRegulatoryValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RpRegulatoryIfRecord record = new RpRegulatoryIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RpRegulatoryVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RpRegulatoryIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRegReportNo(), list.get(0).getRegReportNo());
		assertEquals(sample().getRegReportNm(), list.get(0).getRegReportNm());
		assertEquals(sample().getAgencyCd(), list.get(0).getAgencyCd());
		assertEquals(sample().getBaseYm(), list.get(0).getBaseYm());
		assertEquals(sample().getDueDt(), list.get(0).getDueDt());
		assertEquals(sample().getSubmitDt(), list.get(0).getSubmitDt());
		assertEquals(sample().getItemCnt(), list.get(0).getItemCnt());
		assertEquals(sample().getTotAmt(), list.get(0).getTotAmt());
		assertEquals(sample().getResubmitCnt(), list.get(0).getResubmitCnt());
		assertEquals(sample().getLateYn(), list.get(0).getLateYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RpRegulatoryIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RpRegulatoryIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RpRegulatoryIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RpRegulatoryFlow.INIT;
		state = RpRegulatoryFlow.RULE.next("extract", state);
		state = RpRegulatoryFlow.RULE.next("cleanse", state);
		state = RpRegulatoryFlow.RULE.next("load", state);
		state = RpRegulatoryFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RpRegulatoryFlow.RULE.next("verify", RpRegulatoryFlow.INIT);
	}
}
