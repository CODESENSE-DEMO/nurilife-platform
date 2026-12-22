package kr.co.nurilife.sfa.ac.service;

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

/** 영업일정 : 검증, 산식, 연계파일, 상태 전이 */
public class AcScheduleRuleTest {

	private static AcScheduleVO sample() {
		AcScheduleVO vo = new AcScheduleVO();
		vo.setScheduleNo("AS000002024001");
		vo.setAgentCd("AG000962");
		vo.setScheduleNm("일정명 1");
		vo.setStartDt("20220708");
		vo.setEndDt("20220728");
		vo.setScheduleTypeCd("01");
		vo.setRepeatCd("02");
		vo.setAlarmMi("25");
		vo.setShareYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), AcScheduleValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		AcScheduleVO vo = sample();
		vo.setScheduleNo("");
		assertEquals(1, AcScheduleValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		AcScheduleVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(AcScheduleValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		AcScheduleVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(AcScheduleValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		AcScheduleIfRecord record = new AcScheduleIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<AcScheduleVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(AcScheduleIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getScheduleNo(), list.get(0).getScheduleNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getScheduleNm(), list.get(0).getScheduleNm());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getScheduleTypeCd(), list.get(0).getScheduleTypeCd());
		assertEquals(sample().getRepeatCd(), list.get(0).getRepeatCd());
		assertEquals(sample().getAlarmMi(), list.get(0).getAlarmMi());
		assertEquals(sample().getShareYn(), list.get(0).getShareYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new AcScheduleIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new AcScheduleIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (AcScheduleIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = AcScheduleFlow.INIT;
		state = AcScheduleFlow.RULE.next("assign", state);
		state = AcScheduleFlow.RULE.next("start", state);
		state = AcScheduleFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		AcScheduleFlow.RULE.next("complete", AcScheduleFlow.INIT);
	}
}
