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

/** 스킬그룹 : 검증, 산식, 연계파일, 상태 전이 */
public class WsSkillGroupRuleTest {

	private static WsSkillGroupVO sample() {
		WsSkillGroupVO vo = new WsSkillGroupVO();
		vo.setSkillNo("WSG00002024001");
		vo.setSkillNm("스킬명 1");
		vo.setSkillTypeCd("01");
		vo.setPriorityNo("25");
		vo.setAgentCnt("302");
		vo.setSlaSec("4");
		vo.setTargetRate("19.8");
		vo.setOverflowSkillNo("OV00001886");
		vo.setApplyDt("20230204");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), WsSkillGroupValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		WsSkillGroupVO vo = sample();
		vo.setSkillNo("");
		assertEquals(1, WsSkillGroupValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		WsSkillGroupVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(WsSkillGroupValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		WsSkillGroupIfRecord record = new WsSkillGroupIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<WsSkillGroupVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(WsSkillGroupIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSkillNo(), list.get(0).getSkillNo());
		assertEquals(sample().getSkillNm(), list.get(0).getSkillNm());
		assertEquals(sample().getSkillTypeCd(), list.get(0).getSkillTypeCd());
		assertEquals(sample().getPriorityNo(), list.get(0).getPriorityNo());
		assertEquals(sample().getAgentCnt(), list.get(0).getAgentCnt());
		assertEquals(sample().getSlaSec(), list.get(0).getSlaSec());
		assertEquals(sample().getTargetRate(), list.get(0).getTargetRate());
		assertEquals(sample().getOverflowSkillNo(), list.get(0).getOverflowSkillNo());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new WsSkillGroupIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new WsSkillGroupIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (WsSkillGroupIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = WsSkillGroupFlow.INIT;
		state = WsSkillGroupFlow.RULE.next("allocate", state);
		state = WsSkillGroupFlow.RULE.next("begin", state);
		state = WsSkillGroupFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		WsSkillGroupFlow.RULE.next("finish", WsSkillGroupFlow.INIT);
	}
}
