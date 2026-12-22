package kr.co.nurilife.cpt.rq.service;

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

/** 온라인문의 : 검증, 산식, 연계파일, 상태 전이 */
public class RqInquiryRuleTest {

	private static RqInquiryVO sample() {
		RqInquiryVO vo = new RqInquiryVO();
		vo.setInquiryNo("RI000002024001");
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("최지우");
		vo.setInquiryTypeCd("05");
		vo.setInquiryNm("문의제목 1");
		vo.setInquiryCn("문의내용 1");
		vo.setInquiryDt("20240813");
		vo.setAnswerDt("20240828");
		vo.setAnswerCn("답변내용 1");
		vo.setSatisfyScore("13");
		vo.setSecretYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RqInquiryValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RqInquiryVO vo = sample();
		vo.setInquiryNo("");
		assertEquals(1, RqInquiryValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RqInquiryVO vo = sample();
		vo.setInquiryDt("20230230");
		assertFalse(RqInquiryValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_inquiryDt_answerDt() {
		RqInquiryVO vo = sample();
		vo.setInquiryDt(DtUtil.addDays(vo.getAnswerDt(), 1));
		assertFalse(RqInquiryValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RqInquiryIfRecord record = new RqInquiryIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RqInquiryVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RqInquiryIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getInquiryNo(), list.get(0).getInquiryNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getInquiryTypeCd(), list.get(0).getInquiryTypeCd());
		assertEquals(sample().getInquiryNm(), list.get(0).getInquiryNm());
		assertEquals(sample().getInquiryCn(), list.get(0).getInquiryCn());
		assertEquals(sample().getInquiryDt(), list.get(0).getInquiryDt());
		assertEquals(sample().getAnswerDt(), list.get(0).getAnswerDt());
		assertEquals(sample().getAnswerCn(), list.get(0).getAnswerCn());
		assertEquals(sample().getSatisfyScore(), list.get(0).getSatisfyScore());
		assertEquals(sample().getSecretYn(), list.get(0).getSecretYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RqInquiryIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RqInquiryIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RqInquiryIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RqInquiryFlow.INIT;
		state = RqInquiryFlow.RULE.next("verify", state);
		state = RqInquiryFlow.RULE.next("receive", state);
		state = RqInquiryFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RqInquiryFlow.RULE.next("complete", RqInquiryFlow.INIT);
	}
}
