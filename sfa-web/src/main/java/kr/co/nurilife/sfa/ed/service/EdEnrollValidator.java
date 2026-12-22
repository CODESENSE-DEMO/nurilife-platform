package kr.co.nurilife.sfa.ed.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : EdEnrollValidator.java
 * @Description : 수강신청 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     황보람         최초생성
 * @ 2021.08.18     임재현         CSR-2021-0613 불필요 로그 정리
 * @ 2024.01.20     이정민         CSR-2024-0443 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class EdEnrollValidator {

	private EdEnrollValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(EdEnrollVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(EdEnrollVO vo) {
		List<String> errors = new ArrayList<String>();
		checkEnrollNo(vo, errors);
		checkCourseNo(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkApplyDt(vo, errors);
		checkAttendRate(vo, errors);
		checkScore(vo, errors);
		checkPassYn(vo, errors);
		checkCertNo(vo, errors);
		checkFinishDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 수강번호 (ENROLL_NO) */
	private static void checkEnrollNo(EdEnrollVO vo, List<String> errors) {
		String value = vo.getEnrollNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("수강번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("수강번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 과정번호 (COURSE_NO) */
	private static void checkCourseNo(EdEnrollVO vo, List<String> errors) {
		String value = vo.getCourseNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("과정번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(EdEnrollVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(EdEnrollVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 신청일자 (APPLY_DT) */
	private static void checkApplyDt(EdEnrollVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 출석률 (ATTEND_RATE) */
	private static void checkAttendRate(EdEnrollVO vo, List<String> errors) {
		String value = vo.getAttendRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("출석률 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("출석률 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("출석률 값이 허용 범위를 넘습니다.");
		}
	}

	/** 평가점수 (SCORE) */
	private static void checkScore(EdEnrollVO vo, List<String> errors) {
		String value = vo.getScore();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("평가점수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("평가점수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("평가점수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 수료여부 (PASS_YN) */
	private static void checkPassYn(EdEnrollVO vo, List<String> errors) {
		String value = vo.getPassYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("수료여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 수료증번호 (CERT_NO) */
	private static void checkCertNo(EdEnrollVO vo, List<String> errors) {
		String value = vo.getCertNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("수료증번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 수료일자 (FINISH_DT) */
	private static void checkFinishDt(EdEnrollVO vo, List<String> errors) {
		String value = vo.getFinishDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("수료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(EdEnrollVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(EdEnrollVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(EdEnrollVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(EdEnrollVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getApplyDt()) && !ValidUtil.isEmpty(vo.getFinishDt()) && vo.getApplyDt().compareTo(vo.getFinishDt()) > 0) {
			errors.add("신청일자은(는) 수료일자보다 늦을 수 없습니다.");
		}
	}
}
