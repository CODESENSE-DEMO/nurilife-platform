package kr.co.nurilife.cpt.my.service;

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

/** 증명서발급 : 검증, 산식, 연계파일, 상태 전이 */
public class MyCertIssueRuleTest {

	private static MyCertIssueVO sample() {
		MyCertIssueVO vo = new MyCertIssueVO();
		vo.setCertNo("MCI00002024001");
		vo.setContNo("CO00001325");
		vo.setMemberNm("최지우");
		vo.setCertTypeCd("01");
		vo.setIssueDt("20240717");
		vo.setIssueCnt("380");
		vo.setExpireDt("20240723");
		vo.setSubmitOrgNm("제출처명 1");
		vo.setEnglishYn("N");
		vo.setFeeAmt("2500000");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), MyCertIssueValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		MyCertIssueVO vo = sample();
		vo.setCertNo("");
		assertEquals(1, MyCertIssueValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		MyCertIssueVO vo = sample();
		vo.setIssueDt("20230230");
		assertFalse(MyCertIssueValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_issueDt_expireDt() {
		MyCertIssueVO vo = sample();
		vo.setIssueDt(DtUtil.addDays(vo.getExpireDt(), 1));
		assertFalse(MyCertIssueValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		MyCertIssueIfRecord record = new MyCertIssueIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<MyCertIssueVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(MyCertIssueIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCertNo(), list.get(0).getCertNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getCertTypeCd(), list.get(0).getCertTypeCd());
		assertEquals(sample().getIssueDt(), list.get(0).getIssueDt());
		assertEquals(sample().getIssueCnt(), list.get(0).getIssueCnt());
		assertEquals(sample().getExpireDt(), list.get(0).getExpireDt());
		assertEquals(sample().getSubmitOrgNm(), list.get(0).getSubmitOrgNm());
		assertEquals(sample().getEnglishYn(), list.get(0).getEnglishYn());
		assertEquals(sample().getFeeAmt(), list.get(0).getFeeAmt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new MyCertIssueIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new MyCertIssueIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (MyCertIssueIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = MyCertIssueFlow.INIT;
		state = MyCertIssueFlow.RULE.next("verify", state);
		state = MyCertIssueFlow.RULE.next("receive", state);
		state = MyCertIssueFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		MyCertIssueFlow.RULE.next("complete", MyCertIssueFlow.INIT);
	}
}
