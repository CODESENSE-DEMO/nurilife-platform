package kr.co.nurilife.cpt.bd.service;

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

/** 공지사항 : 검증, 산식, 연계파일, 상태 전이 */
public class BdNoticeRuleTest {

	private static BdNoticeVO sample() {
		BdNoticeVO vo = new BdNoticeVO();
		vo.setNoticeNo("BN000002024001");
		vo.setNoticeNm("공지제목 1");
		vo.setNoticeCn("공지내용 1");
		vo.setNoticeTypeCd("02");
		vo.setStartDt("20230217");
		vo.setEndDt("20230220");
		vo.setViewCnt("328");
		vo.setTopYn("N");
		vo.setPopupYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), BdNoticeValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		BdNoticeVO vo = sample();
		vo.setNoticeNo("");
		assertEquals(1, BdNoticeValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		BdNoticeVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(BdNoticeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		BdNoticeVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(BdNoticeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		BdNoticeIfRecord record = new BdNoticeIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<BdNoticeVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(BdNoticeIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getNoticeNo(), list.get(0).getNoticeNo());
		assertEquals(sample().getNoticeNm(), list.get(0).getNoticeNm());
		assertEquals(sample().getNoticeCn(), list.get(0).getNoticeCn());
		assertEquals(sample().getNoticeTypeCd(), list.get(0).getNoticeTypeCd());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getViewCnt(), list.get(0).getViewCnt());
		assertEquals(sample().getTopYn(), list.get(0).getTopYn());
		assertEquals(sample().getPopupYn(), list.get(0).getPopupYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new BdNoticeIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new BdNoticeIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (BdNoticeIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = BdNoticeFlow.INIT;
		state = BdNoticeFlow.RULE.next("verify", state);
		state = BdNoticeFlow.RULE.next("receive", state);
		state = BdNoticeFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		BdNoticeFlow.RULE.next("complete", BdNoticeFlow.INIT);
	}
}
