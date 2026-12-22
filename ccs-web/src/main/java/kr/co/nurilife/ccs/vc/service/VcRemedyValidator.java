package kr.co.nurilife.ccs.vc.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : VcRemedyValidator.java
 * @Description : 개선과제 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     강민호         최초생성
 * @ 2017.02.19     최동욱         CSR-2017-0009 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class VcRemedyValidator {

	private VcRemedyValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(VcRemedyVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(VcRemedyVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRemedyNo(vo, errors);
		checkRemedyNm(vo, errors);
		checkDeptCd(vo, errors);
		checkPlanStartDt(vo, errors);
		checkPlanEndDt(vo, errors);
		checkProgressRate(vo, errors);
		checkCostAmt(vo, errors);
		checkEffectAmt(vo, errors);
		checkGradeCd(vo, errors);
		checkReportYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 과제번호 (REMEDY_NO) */
	private static void checkRemedyNo(VcRemedyVO vo, List<String> errors) {
		String value = vo.getRemedyNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("과제번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("과제번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 과제명 (REMEDY_NM) */
	private static void checkRemedyNm(VcRemedyVO vo, List<String> errors) {
		String value = vo.getRemedyNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("과제명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("과제명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 담당부서 (DEPT_CD) */
	private static void checkDeptCd(VcRemedyVO vo, List<String> errors) {
		String value = vo.getDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("담당부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 계획시작일자 (PLAN_START_DT) */
	private static void checkPlanStartDt(VcRemedyVO vo, List<String> errors) {
		String value = vo.getPlanStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계획시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("계획시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 계획종료일자 (PLAN_END_DT) */
	private static void checkPlanEndDt(VcRemedyVO vo, List<String> errors) {
		String value = vo.getPlanEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("계획종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 진척률 (PROGRESS_RATE) */
	private static void checkProgressRate(VcRemedyVO vo, List<String> errors) {
		String value = vo.getProgressRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("진척률 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("진척률 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("진척률 값이 허용 범위를 넘습니다.");
		}
	}

	/** 소요비용금액 (COST_AMT) */
	private static void checkCostAmt(VcRemedyVO vo, List<String> errors) {
		String value = vo.getCostAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("소요비용금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("소요비용금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("소요비용금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 기대효과금액 (EFFECT_AMT) */
	private static void checkEffectAmt(VcRemedyVO vo, List<String> errors) {
		String value = vo.getEffectAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("기대효과금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("기대효과금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("기대효과금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 중요도 (GRADE_CD) */
	private static void checkGradeCd(VcRemedyVO vo, List<String> errors) {
		String value = vo.getGradeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("중요도 코드는 숫자 1자리입니다.");
		}
	}

	/** 경영진보고여부 (REPORT_YN) */
	private static void checkReportYn(VcRemedyVO vo, List<String> errors) {
		String value = vo.getReportYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("경영진보고여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(VcRemedyVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(VcRemedyVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(VcRemedyVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(VcRemedyVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getPlanStartDt()) && !ValidUtil.isEmpty(vo.getPlanEndDt()) && vo.getPlanStartDt().compareTo(vo.getPlanEndDt()) > 0) {
			errors.add("계획시작일자은(는) 계획종료일자보다 늦을 수 없습니다.");
		}
	}
}
