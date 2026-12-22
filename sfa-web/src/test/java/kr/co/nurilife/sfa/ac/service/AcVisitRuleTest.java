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

/** 방문활동 : 검증, 산식, 연계파일, 상태 전이 */
public class AcVisitRuleTest {

	private static AcVisitVO sample() {
		AcVisitVO vo = new AcVisitVO();
		vo.setVisitNo("AV000002024001");
		vo.setAgentCd("AG003997");
		vo.setCustNo("CU00002766");
		vo.setCustNm("최지우");
		vo.setVisitDt("20220511");
		vo.setVisitTm("0920");
		vo.setVisitPurposeCd("02");
		vo.setPlaceNm("방문장소명 1");
		vo.setDurationMi("14");
		vo.setNextVisitDt("20220526");
		vo.setResultCd("03");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), AcVisitValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		AcVisitVO vo = sample();
		vo.setVisitNo("");
		assertEquals(1, AcVisitValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		AcVisitVO vo = sample();
		vo.setVisitDt("20230230");
		assertFalse(AcVisitValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_visitDt_nextVisitDt() {
		AcVisitVO vo = sample();
		vo.setVisitDt(DtUtil.addDays(vo.getNextVisitDt(), 1));
		assertFalse(AcVisitValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		AcVisitIfRecord record = new AcVisitIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<AcVisitVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(AcVisitIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getVisitNo(), list.get(0).getVisitNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getVisitDt(), list.get(0).getVisitDt());
		assertEquals(sample().getVisitTm(), list.get(0).getVisitTm());
		assertEquals(sample().getVisitPurposeCd(), list.get(0).getVisitPurposeCd());
		assertEquals(sample().getPlaceNm(), list.get(0).getPlaceNm());
		assertEquals(sample().getDurationMi(), list.get(0).getDurationMi());
		assertEquals(sample().getNextVisitDt(), list.get(0).getNextVisitDt());
		assertEquals(sample().getResultCd(), list.get(0).getResultCd());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new AcVisitIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new AcVisitIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (AcVisitIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = AcVisitFlow.INIT;
		state = AcVisitFlow.RULE.next("assign", state);
		state = AcVisitFlow.RULE.next("start", state);
		state = AcVisitFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		AcVisitFlow.RULE.next("complete", AcVisitFlow.INIT);
	}
}
