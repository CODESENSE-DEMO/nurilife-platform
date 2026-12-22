package kr.co.nurilife.sfa.ld.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 소개 : 검증, 산식, 연계파일, 상태 전이 */
public class LdReferralRuleTest {

	private static LdReferralVO sample() {
		LdReferralVO vo = new LdReferralVO();
		vo.setReferNo("LR000002024001");
		vo.setReferrerNo("RE00004248");
		vo.setReferrerNm("이서연");
		vo.setTargetNm("박도윤");
		vo.setTargetMobileNo("010-8434-8409");
		vo.setReferDt("20240916");
		vo.setRelCd("04");
		vo.setRewardAmt("2500000");
		vo.setContractYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), LdReferralValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		LdReferralVO vo = sample();
		vo.setReferNo("");
		assertEquals(1, LdReferralValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		LdReferralVO vo = sample();
		vo.setReferDt("20230230");
		assertFalse(LdReferralValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		LdReferralIfRecord record = new LdReferralIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<LdReferralVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(LdReferralIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getReferNo(), list.get(0).getReferNo());
		assertEquals(sample().getReferrerNo(), list.get(0).getReferrerNo());
		assertEquals(sample().getReferrerNm(), list.get(0).getReferrerNm());
		assertEquals(sample().getTargetNm(), list.get(0).getTargetNm());
		assertEquals(sample().getTargetMobileNo(), list.get(0).getTargetMobileNo());
		assertEquals(sample().getReferDt(), list.get(0).getReferDt());
		assertEquals(sample().getRelCd(), list.get(0).getRelCd());
		assertEquals(sample().getRewardAmt(), list.get(0).getRewardAmt());
		assertEquals(sample().getContractYn(), list.get(0).getContractYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new LdReferralIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new LdReferralIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (LdReferralIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = LdReferralFlow.INIT;
		state = LdReferralFlow.RULE.next("assign", state);
		state = LdReferralFlow.RULE.next("start", state);
		state = LdReferralFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		LdReferralFlow.RULE.next("complete", LdReferralFlow.INIT);
	}
}
