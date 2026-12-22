package kr.co.nurilife.ccs.qa.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : QaEvaluationValidator.java
 * @Description : 상담품질평가 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     서준호         최초생성
 * @ 2014.03.26     장혜린         CSR-2014-0029 컬럼 추가에 따른 수정
 * @ 2020.06.26     박지영         CSR-2020-0175 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class QaEvaluationValidator {

	private QaEvaluationValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(QaEvaluationVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(QaEvaluationVO vo) {
		List<String> errors = new ArrayList<String>();
		checkEvalNo(vo, errors);
		checkEvalYm(vo, errors);
		checkAgentId(vo, errors);
		checkAgentNm(vo, errors);
		checkCallNo(vo, errors);
		checkEvalDt(vo, errors);
		checkScoreTot(vo, errors);
		checkScoreScript(vo, errors);
		checkScoreKind(vo, errors);
		checkScoreSkill(vo, errors);
		checkEvaluatorId(vo, errors);
		checkObjectionYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 평가번호 (EVAL_NO) */
	private static void checkEvalNo(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getEvalNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("평가번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("평가번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 평가년월 (EVAL_YM) */
	private static void checkEvalYm(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getEvalYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("평가년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("평가년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 상담원ID (AGENT_ID) */
	private static void checkAgentId(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getAgentId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("상담원ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 상담원명 (AGENT_NM) */
	private static void checkAgentNm(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상담원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("상담원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 콜번호 (CALL_NO) */
	private static void checkCallNo(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getCallNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("콜번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 평가일자 (EVAL_DT) */
	private static void checkEvalDt(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getEvalDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("평가일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("평가일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 총점 (SCORE_TOT) */
	private static void checkScoreTot(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getScoreTot();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("총점 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("총점 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("총점 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 스크립트점수 (SCORE_SCRIPT) */
	private static void checkScoreScript(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getScoreScript();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("스크립트점수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("스크립트점수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("스크립트점수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 친절도점수 (SCORE_KIND) */
	private static void checkScoreKind(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getScoreKind();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("친절도점수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("친절도점수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("친절도점수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 업무지식점수 (SCORE_SKILL) */
	private static void checkScoreSkill(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getScoreSkill();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("업무지식점수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("업무지식점수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("업무지식점수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 평가자ID (EVALUATOR_ID) */
	private static void checkEvaluatorId(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getEvaluatorId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("평가자ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 이의신청여부 (OBJECTION_YN) */
	private static void checkObjectionYn(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getObjectionYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("이의신청여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(QaEvaluationVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(QaEvaluationVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getScoreTot()).compareTo(AmtUtil.toDec(vo.getScoreScript()).add(AmtUtil.toDec(vo.getScoreKind())).add(AmtUtil.toDec(vo.getScoreSkill()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (총점 = 스크립트점수 + 친절도점수 + 업무지식점수)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(QaEvaluationVO vo) {
		// 총점 = 스크립트점수 + 친절도점수 + 업무지식점수
		vo.setScoreTot(AmtUtil.toStr(AmtUtil.toDec(vo.getScoreScript()).add(AmtUtil.toDec(vo.getScoreKind())).add(AmtUtil.toDec(vo.getScoreSkill()))));
	}
}
