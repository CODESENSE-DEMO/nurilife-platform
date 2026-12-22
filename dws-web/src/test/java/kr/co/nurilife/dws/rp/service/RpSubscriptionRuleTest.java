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

/** 보고서구독 : 검증, 산식, 연계파일, 상태 전이 */
public class RpSubscriptionRuleTest {

	private static RpSubscriptionVO sample() {
		RpSubscriptionVO vo = new RpSubscriptionVO();
		vo.setSubscNo("RS000002024001");
		vo.setReportNo("RR000002024001");
		vo.setUserId("user01");
		vo.setUserNm("최지우");
		vo.setChannelCd("01");
		vo.setStartDt("20241213");
		vo.setEndDt("20241222");
		vo.setSendTm("1214");
		vo.setFormatCd("01");
		vo.setSendCnt("121");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RpSubscriptionValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RpSubscriptionVO vo = sample();
		vo.setSubscNo("");
		assertEquals(1, RpSubscriptionValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RpSubscriptionVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(RpSubscriptionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		RpSubscriptionVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(RpSubscriptionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RpSubscriptionIfRecord record = new RpSubscriptionIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RpSubscriptionVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RpSubscriptionIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSubscNo(), list.get(0).getSubscNo());
		assertEquals(sample().getReportNo(), list.get(0).getReportNo());
		assertEquals(sample().getUserId(), list.get(0).getUserId());
		assertEquals(sample().getUserNm(), list.get(0).getUserNm());
		assertEquals(sample().getChannelCd(), list.get(0).getChannelCd());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getSendTm(), list.get(0).getSendTm());
		assertEquals(sample().getFormatCd(), list.get(0).getFormatCd());
		assertEquals(sample().getSendCnt(), list.get(0).getSendCnt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RpSubscriptionIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RpSubscriptionIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RpSubscriptionIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RpSubscriptionFlow.INIT;
		state = RpSubscriptionFlow.RULE.next("extract", state);
		state = RpSubscriptionFlow.RULE.next("cleanse", state);
		state = RpSubscriptionFlow.RULE.next("load", state);
		state = RpSubscriptionFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RpSubscriptionFlow.RULE.next("verify", RpSubscriptionFlow.INIT);
	}
}
