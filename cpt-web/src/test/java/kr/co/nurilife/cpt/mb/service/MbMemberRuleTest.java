package kr.co.nurilife.cpt.mb.service;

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

/** 포털회원 : 검증, 산식, 연계파일, 상태 전이 */
public class MbMemberRuleTest {

	private static MbMemberVO sample() {
		MbMemberVO vo = new MbMemberVO();
		vo.setMemberNo("MM000002024001");
		vo.setLoginId("user01");
		vo.setMemberNm("박도윤");
		vo.setBirthDt("20230512");
		vo.setMobileNo("010-4632-3157");
		vo.setEmailAddr("user01@example.com");
		vo.setJoinDt("20230501");
		vo.setLastLoginDt("20230506");
		vo.setPwdFailCnt("50");
		vo.setDormantYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), MbMemberValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		MbMemberVO vo = sample();
		vo.setMemberNo("");
		assertEquals(1, MbMemberValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		MbMemberVO vo = sample();
		vo.setBirthDt("20230230");
		assertFalse(MbMemberValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_joinDt_lastLoginDt() {
		MbMemberVO vo = sample();
		vo.setJoinDt(DtUtil.addDays(vo.getLastLoginDt(), 1));
		assertFalse(MbMemberValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		MbMemberIfRecord record = new MbMemberIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<MbMemberVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(MbMemberIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getLoginId(), list.get(0).getLoginId());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getBirthDt(), list.get(0).getBirthDt());
		assertEquals(sample().getMobileNo(), list.get(0).getMobileNo());
		assertEquals(sample().getEmailAddr(), list.get(0).getEmailAddr());
		assertEquals(sample().getJoinDt(), list.get(0).getJoinDt());
		assertEquals(sample().getLastLoginDt(), list.get(0).getLastLoginDt());
		assertEquals(sample().getPwdFailCnt(), list.get(0).getPwdFailCnt());
		assertEquals(sample().getDormantYn(), list.get(0).getDormantYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new MbMemberIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new MbMemberIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (MbMemberIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = MbMemberFlow.INIT;
		state = MbMemberFlow.RULE.next("verify", state);
		state = MbMemberFlow.RULE.next("receive", state);
		state = MbMemberFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		MbMemberFlow.RULE.next("complete", MbMemberFlow.INIT);
	}
}
