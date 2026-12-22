package kr.co.nurilife.ccs.qa.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;

import org.junit.Test;

/** 상담품질평가 : 검증, 산식, 연계파일, 상태 전이 */
public class QaEvaluationRuleTest {

	private static QaEvaluationVO sample() {
		QaEvaluationVO vo = new QaEvaluationVO();
		vo.setEvalNo("QE000002024001");
		vo.setEvalYm("202306");
		vo.setAgentId("user01");
		vo.setAgentNm("김민준");
		vo.setCallNo("CIC00002024001");
		vo.setEvalDt("20230620");
		vo.setScoreTot("67");
		vo.setScoreScript("29");
		vo.setScoreKind("17");
		vo.setScoreSkill("21");
		vo.setEvaluatorId("user01");
		vo.setObjectionYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), QaEvaluationValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		QaEvaluationVO vo = sample();
		vo.setEvalNo("");
		assertEquals(1, QaEvaluationValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		QaEvaluationVO vo = sample();
		vo.setEvalDt("20230230");
		assertFalse(QaEvaluationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_scoreTot_scoreScript() {
		QaEvaluationVO vo = sample();
		vo.setScoreTot(AmtUtil.toStr(AmtUtil.toDec(vo.getScoreScript()).add(AmtUtil.toDec(vo.getScoreKind())).add(AmtUtil.toDec(vo.getScoreSkill())).add(BigDecimal.ONE)));
		assertFalse(QaEvaluationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_scoreTot() {
		QaEvaluationVO vo = sample();
		vo.setScoreTot("0");
		QaEvaluationValidator.calculate(vo);
		assertEquals("67", vo.getScoreTot());
		assertTrue(QaEvaluationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		QaEvaluationIfRecord record = new QaEvaluationIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<QaEvaluationVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(QaEvaluationIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getEvalNo(), list.get(0).getEvalNo());
		assertEquals(sample().getEvalYm(), list.get(0).getEvalYm());
		assertEquals(sample().getAgentId(), list.get(0).getAgentId());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getCallNo(), list.get(0).getCallNo());
		assertEquals(sample().getEvalDt(), list.get(0).getEvalDt());
		assertEquals(sample().getScoreTot(), list.get(0).getScoreTot());
		assertEquals(sample().getScoreScript(), list.get(0).getScoreScript());
		assertEquals(sample().getScoreKind(), list.get(0).getScoreKind());
		assertEquals(sample().getScoreSkill(), list.get(0).getScoreSkill());
		assertEquals(sample().getEvaluatorId(), list.get(0).getEvaluatorId());
		assertEquals(sample().getObjectionYn(), list.get(0).getObjectionYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new QaEvaluationIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new QaEvaluationIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (QaEvaluationIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = QaEvaluationFlow.INIT;
		state = QaEvaluationFlow.RULE.next("allocate", state);
		state = QaEvaluationFlow.RULE.next("begin", state);
		state = QaEvaluationFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		QaEvaluationFlow.RULE.next("finish", QaEvaluationFlow.INIT);
	}
}
