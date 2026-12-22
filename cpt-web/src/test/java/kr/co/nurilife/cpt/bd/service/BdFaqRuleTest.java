package kr.co.nurilife.cpt.bd.service;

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

import org.junit.Test;

/** 자주묻는질문 : 검증, 산식, 연계파일, 상태 전이 */
public class BdFaqRuleTest {

	private static BdFaqVO sample() {
		BdFaqVO vo = new BdFaqVO();
		vo.setFaqNo("BF000002024001");
		vo.setFaqNm("질문 1");
		vo.setAnswerCn("답변 1");
		vo.setCategoryCd("05");
		vo.setSortOrdr("1");
		vo.setViewCnt("194");
		vo.setHelpfulCnt("97");
		vo.setApplyDt("20241208");
		vo.setOpenYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), BdFaqValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		BdFaqVO vo = sample();
		vo.setFaqNo("");
		assertEquals(1, BdFaqValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		BdFaqVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(BdFaqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_helpfulCnt_viewCnt() {
		BdFaqVO vo = sample();
		vo.setHelpfulCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getViewCnt()).add(BigDecimal.ONE)));
		assertFalse(BdFaqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		BdFaqIfRecord record = new BdFaqIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<BdFaqVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(BdFaqIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getFaqNo(), list.get(0).getFaqNo());
		assertEquals(sample().getFaqNm(), list.get(0).getFaqNm());
		assertEquals(sample().getAnswerCn(), list.get(0).getAnswerCn());
		assertEquals(sample().getCategoryCd(), list.get(0).getCategoryCd());
		assertEquals(sample().getSortOrdr(), list.get(0).getSortOrdr());
		assertEquals(sample().getViewCnt(), list.get(0).getViewCnt());
		assertEquals(sample().getHelpfulCnt(), list.get(0).getHelpfulCnt());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getOpenYn(), list.get(0).getOpenYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new BdFaqIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new BdFaqIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (BdFaqIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = BdFaqFlow.INIT;
		state = BdFaqFlow.RULE.next("verify", state);
		state = BdFaqFlow.RULE.next("receive", state);
		state = BdFaqFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		BdFaqFlow.RULE.next("complete", BdFaqFlow.INIT);
	}
}
