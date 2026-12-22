package kr.co.nurilife.sfa.ed.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : EdCourseValidator.java
 * @Description : 교육과정 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     오지은         최초생성
 * @ 2018.03.17     임재현         CSR-2018-0319 금감원 지적사항 반영
 * @ 2023.08.12     한승우         CSR-2023-0266 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class EdCourseValidator {

	private EdCourseValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(EdCourseVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(EdCourseVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCourseNo(vo, errors);
		checkCourseNm(vo, errors);
		checkCourseTypeCd(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkEduHour(vo, errors);
		checkCapacityCnt(vo, errors);
		checkApplyCnt(vo, errors);
		checkLecturerNm(vo, errors);
		checkCostAmt(vo, errors);
		checkLegalYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 과정번호 (COURSE_NO) */
	private static void checkCourseNo(EdCourseVO vo, List<String> errors) {
		String value = vo.getCourseNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("과정번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("과정번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 과정명 (COURSE_NM) */
	private static void checkCourseNm(EdCourseVO vo, List<String> errors) {
		String value = vo.getCourseNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("과정명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("과정명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 과정유형 (COURSE_TYPE_CD) */
	private static void checkCourseTypeCd(EdCourseVO vo, List<String> errors) {
		String value = vo.getCourseTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("과정유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 시작일자 (START_DT) */
	private static void checkStartDt(EdCourseVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 종료일자 (END_DT) */
	private static void checkEndDt(EdCourseVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 교육시간 (EDU_HOUR) */
	private static void checkEduHour(EdCourseVO vo, List<String> errors) {
		String value = vo.getEduHour();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("교육시간 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("교육시간 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("교육시간 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 정원수 (CAPACITY_CNT) */
	private static void checkCapacityCnt(EdCourseVO vo, List<String> errors) {
		String value = vo.getCapacityCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("정원수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("정원수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("정원수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 신청자수 (APPLY_CNT) */
	private static void checkApplyCnt(EdCourseVO vo, List<String> errors) {
		String value = vo.getApplyCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("신청자수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("신청자수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("신청자수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 강사명 (LECTURER_NM) */
	private static void checkLecturerNm(EdCourseVO vo, List<String> errors) {
		String value = vo.getLecturerNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("강사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 교육비금액 (COST_AMT) */
	private static void checkCostAmt(EdCourseVO vo, List<String> errors) {
		String value = vo.getCostAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("교육비금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("교육비금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("교육비금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 법정교육여부 (LEGAL_YN) */
	private static void checkLegalYn(EdCourseVO vo, List<String> errors) {
		String value = vo.getLegalYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("법정교육여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(EdCourseVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(EdCourseVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(EdCourseVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(EdCourseVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("시작일자은(는) 종료일자보다 늦을 수 없습니다.");
		}
		if (AmtUtil.toDec(vo.getApplyCnt()).compareTo(AmtUtil.toDec(vo.getCapacityCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (신청자수 ≤ 정원수)");
		}
	}
}
