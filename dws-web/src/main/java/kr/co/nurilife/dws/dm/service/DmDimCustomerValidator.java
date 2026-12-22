package kr.co.nurilife.dws.dm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : DmDimCustomerValidator.java
 * @Description : 고객차원 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     오지은         최초생성
 * @ 2020.12.24     임재현         CSR-2020-0422 정렬순서 변경
 * @ 2023.05.05     김성훈         CSR-2023-0039 정렬순서 변경
 * @ 2023.06.20     조은비         CSR-2023-0605 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class DmDimCustomerValidator {

	private DmDimCustomerValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(DmDimCustomerVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(DmDimCustomerVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCustKey(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkAgeGrpCd(vo, errors);
		checkSexCd(vo, errors);
		checkRegionCd(vo, errors);
		checkCustGradeCd(vo, errors);
		checkIncomeAmt(vo, errors);
		checkValidStartDt(vo, errors);
		checkValidEndDt(vo, errors);
		checkCurrentYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 고객키 (CUST_KEY) */
	private static void checkCustKey(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getCustKey();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객키은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("고객키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 연령대 (AGE_GRP_CD) */
	private static void checkAgeGrpCd(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getAgeGrpCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("연령대 코드는 숫자 2자리입니다.");
		}
	}

	/** 성별 (SEX_CD) */
	private static void checkSexCd(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getSexCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("성별 코드는 숫자 1자리입니다.");
		}
	}

	/** 지역 (REGION_CD) */
	private static void checkRegionCd(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getRegionCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("지역 코드는 숫자 2자리입니다.");
		}
	}

	/** 고객등급 (CUST_GRADE_CD) */
	private static void checkCustGradeCd(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getCustGradeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("고객등급 코드는 숫자 2자리입니다.");
		}
	}

	/** 연소득금액 (INCOME_AMT) */
	private static void checkIncomeAmt(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getIncomeAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("연소득금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("연소득금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("연소득금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 유효시작일자 (VALID_START_DT) */
	private static void checkValidStartDt(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getValidStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("유효시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("유효시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 유효종료일자 (VALID_END_DT) */
	private static void checkValidEndDt(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getValidEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("유효종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 현재여부 (CURRENT_YN) */
	private static void checkCurrentYn(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getCurrentYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("현재여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(DmDimCustomerVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(DmDimCustomerVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getValidStartDt()) && !ValidUtil.isEmpty(vo.getValidEndDt()) && vo.getValidStartDt().compareTo(vo.getValidEndDt()) > 0) {
			errors.add("유효시작일자은(는) 유효종료일자보다 늦을 수 없습니다.");
		}
	}
}
