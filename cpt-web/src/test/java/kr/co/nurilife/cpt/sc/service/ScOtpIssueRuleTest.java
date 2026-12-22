package kr.co.nurilife.cpt.sc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 인증번호발급 : 검증, 산식, 연계파일, 상태 전이 */
public class ScOtpIssueRuleTest {

	private static ScOtpIssueVO sample() {
		ScOtpIssueVO vo = new ScOtpIssueVO();
		vo.setOtpNo("SOI00002024001");
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("이서연");
		vo.setMobileNo("010-8106-1391");
		vo.setPurposeCd("01");
		vo.setIssueDt("20221018");
		vo.setExpireSec("6");
		vo.setTryCnt("86");
		vo.setVerifyYn("Y");
		vo.setOtpHash("인증번호해시 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ScOtpIssueValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ScOtpIssueVO vo = sample();
		vo.setOtpNo("");
		assertEquals(1, ScOtpIssueValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ScOtpIssueVO vo = sample();
		vo.setIssueDt("20230230");
		assertFalse(ScOtpIssueValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ScOtpIssueIfRecord record = new ScOtpIssueIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ScOtpIssueVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ScOtpIssueIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getOtpNo(), list.get(0).getOtpNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getMobileNo(), list.get(0).getMobileNo());
		assertEquals(sample().getPurposeCd(), list.get(0).getPurposeCd());
		assertEquals(sample().getIssueDt(), list.get(0).getIssueDt());
		assertEquals(sample().getExpireSec(), list.get(0).getExpireSec());
		assertEquals(sample().getTryCnt(), list.get(0).getTryCnt());
		assertEquals(sample().getVerifyYn(), list.get(0).getVerifyYn());
		assertEquals(sample().getOtpHash(), list.get(0).getOtpHash());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ScOtpIssueIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ScOtpIssueIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ScOtpIssueIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ScOtpIssueFlow.INIT;
		state = ScOtpIssueFlow.RULE.next("verify", state);
		state = ScOtpIssueFlow.RULE.next("receive", state);
		state = ScOtpIssueFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ScOtpIssueFlow.RULE.next("complete", ScOtpIssueFlow.INIT);
	}
}
