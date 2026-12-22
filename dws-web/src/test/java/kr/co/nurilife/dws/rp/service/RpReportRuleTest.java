package kr.co.nurilife.dws.rp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 정형보고서 : 검증, 산식, 연계파일, 상태 전이 */
public class RpReportRuleTest {

	private static RpReportVO sample() {
		RpReportVO vo = new RpReportVO();
		vo.setReportNo("RR000002024001");
		vo.setReportNm("보고서명 1");
		vo.setReportTypeCd("04");
		vo.setOwnerDeptCd("OW00009526");
		vo.setCycleCd("04");
		vo.setPublishDt("20221208");
		vo.setPageCnt("25");
		vo.setViewCnt("391");
		vo.setTemplatePathNm("서식경로명 1");
		vo.setSecurityYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RpReportValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RpReportVO vo = sample();
		vo.setReportNo("");
		assertEquals(1, RpReportValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RpReportVO vo = sample();
		vo.setPublishDt("20230230");
		assertFalse(RpReportValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RpReportIfRecord record = new RpReportIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RpReportVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RpReportIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getReportNo(), list.get(0).getReportNo());
		assertEquals(sample().getReportNm(), list.get(0).getReportNm());
		assertEquals(sample().getReportTypeCd(), list.get(0).getReportTypeCd());
		assertEquals(sample().getOwnerDeptCd(), list.get(0).getOwnerDeptCd());
		assertEquals(sample().getCycleCd(), list.get(0).getCycleCd());
		assertEquals(sample().getPublishDt(), list.get(0).getPublishDt());
		assertEquals(sample().getPageCnt(), list.get(0).getPageCnt());
		assertEquals(sample().getViewCnt(), list.get(0).getViewCnt());
		assertEquals(sample().getTemplatePathNm(), list.get(0).getTemplatePathNm());
		assertEquals(sample().getSecurityYn(), list.get(0).getSecurityYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RpReportIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RpReportIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RpReportIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RpReportFlow.INIT;
		state = RpReportFlow.RULE.next("extract", state);
		state = RpReportFlow.RULE.next("cleanse", state);
		state = RpReportFlow.RULE.next("load", state);
		state = RpReportFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RpReportFlow.RULE.next("verify", RpReportFlow.INIT);
	}
}
