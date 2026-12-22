package kr.co.nurilife.sfa.cm.service;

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
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 고객이벤트 : 검증, 산식, 연계파일, 상태 전이 */
public class CmEventRuleTest {

	private static CmEventVO sample() {
		CmEventVO vo = new CmEventVO();
		vo.setEventNo("CE000002024001");
		vo.setEventNm("이벤트명 1");
		vo.setStartDt("20220309");
		vo.setEndDt("20220313");
		vo.setWinnerCnt("176");
		vo.setGiftNm("경품명 1");
		vo.setGiftAmt("2500000");
		vo.setApplyCnt("352");
		vo.setAnnounceDt("20220320");
		vo.setTaxYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CmEventValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CmEventVO vo = sample();
		vo.setEventNo("");
		assertEquals(1, CmEventValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CmEventVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(CmEventValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		CmEventVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(CmEventValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_endDt_announceDt() {
		CmEventVO vo = sample();
		vo.setEndDt(DtUtil.addDays(vo.getAnnounceDt(), 1));
		assertFalse(CmEventValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_winnerCnt_applyCnt() {
		CmEventVO vo = sample();
		vo.setWinnerCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getApplyCnt()).add(BigDecimal.ONE)));
		assertFalse(CmEventValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CmEventIfRecord record = new CmEventIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CmEventVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CmEventIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getEventNo(), list.get(0).getEventNo());
		assertEquals(sample().getEventNm(), list.get(0).getEventNm());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getWinnerCnt(), list.get(0).getWinnerCnt());
		assertEquals(sample().getGiftNm(), list.get(0).getGiftNm());
		assertEquals(sample().getGiftAmt(), list.get(0).getGiftAmt());
		assertEquals(sample().getApplyCnt(), list.get(0).getApplyCnt());
		assertEquals(sample().getAnnounceDt(), list.get(0).getAnnounceDt());
		assertEquals(sample().getTaxYn(), list.get(0).getTaxYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CmEventIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CmEventIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CmEventIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CmEventFlow.INIT;
		state = CmEventFlow.RULE.next("assign", state);
		state = CmEventFlow.RULE.next("start", state);
		state = CmEventFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CmEventFlow.RULE.next("complete", CmEventFlow.INIT);
	}
}
