package kr.co.nurilife.ccs.ws.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 근무계획 : 검증, 산식, 연계파일, 상태 전이 */
public class WsWorkPlanRuleTest {

	private static WsWorkPlanVO sample() {
		WsWorkPlanVO vo = new WsWorkPlanVO();
		vo.setWorkPlanNo("WWP00002024001");
		vo.setWorkDt("20230426");
		vo.setAgentId("user01");
		vo.setAgentNm("최지우");
		vo.setTeamCd("TE5769");
		vo.setShiftCd("05");
		vo.setStartTm("1017");
		vo.setEndTm("0931");
		vo.setBreakMi("24");
		vo.setOvertimeYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), WsWorkPlanValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		WsWorkPlanVO vo = sample();
		vo.setWorkPlanNo("");
		assertEquals(1, WsWorkPlanValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		WsWorkPlanVO vo = sample();
		vo.setWorkDt("20230230");
		assertFalse(WsWorkPlanValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		WsWorkPlanIfRecord record = new WsWorkPlanIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<WsWorkPlanVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(WsWorkPlanIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getWorkPlanNo(), list.get(0).getWorkPlanNo());
		assertEquals(sample().getWorkDt(), list.get(0).getWorkDt());
		assertEquals(sample().getAgentId(), list.get(0).getAgentId());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getTeamCd(), list.get(0).getTeamCd());
		assertEquals(sample().getShiftCd(), list.get(0).getShiftCd());
		assertEquals(sample().getStartTm(), list.get(0).getStartTm());
		assertEquals(sample().getEndTm(), list.get(0).getEndTm());
		assertEquals(sample().getBreakMi(), list.get(0).getBreakMi());
		assertEquals(sample().getOvertimeYn(), list.get(0).getOvertimeYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new WsWorkPlanIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new WsWorkPlanIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (WsWorkPlanIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = WsWorkPlanFlow.INIT;
		state = WsWorkPlanFlow.RULE.next("allocate", state);
		state = WsWorkPlanFlow.RULE.next("begin", state);
		state = WsWorkPlanFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		WsWorkPlanFlow.RULE.next("finish", WsWorkPlanFlow.INIT);
	}
}
