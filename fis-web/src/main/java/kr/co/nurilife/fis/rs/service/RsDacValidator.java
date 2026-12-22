package kr.co.nurilife.fis.rs.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RsDacValidator.java
 * @Description : 이연신계약비 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     오지은         최초생성
 * @ 2022.05.08     이정민         CSR-2022-0513 페이징 오류 수정
 * @ 2024.06.05     오지은         CSR-2024-0411 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RsDacValidator {

	private RsDacValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RsDacVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RsDacVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDacNo(vo, errors);
		checkContYm(vo, errors);
		checkProdCd(vo, errors);
		checkDeferAmt(vo, errors);
		checkAmortAmt(vo, errors);
		checkRemainAmt(vo, errors);
		checkAmortMm(vo, errors);
		checkStartDt(vo, errors);
		checkLapseYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 이연번호 (DAC_NO) */
	private static void checkDacNo(RsDacVO vo, List<String> errors) {
		String value = vo.getDacNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이연번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("이연번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약년월 (CONT_YM) */
	private static void checkContYm(RsDacVO vo, List<String> errors) {
		String value = vo.getContYm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계약년월은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("계약년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("계약년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 상품코드 (PROD_CD) */
	private static void checkProdCd(RsDacVO vo, List<String> errors) {
		String value = vo.getProdCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 5) {
			errors.add("상품코드 값이 너무 깁니다. (최대 5바이트)");
		}
	}

	/** 이연금액 (DEFER_AMT) */
	private static void checkDeferAmt(RsDacVO vo, List<String> errors) {
		String value = vo.getDeferAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이연금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이연금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("이연금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 상각금액 (AMORT_AMT) */
	private static void checkAmortAmt(RsDacVO vo, List<String> errors) {
		String value = vo.getAmortAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("상각금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("상각금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("상각금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 미상각금액 (REMAIN_AMT) */
	private static void checkRemainAmt(RsDacVO vo, List<String> errors) {
		String value = vo.getRemainAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("미상각금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("미상각금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("미상각금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 상각개월수 (AMORT_MM) */
	private static void checkAmortMm(RsDacVO vo, List<String> errors) {
		String value = vo.getAmortMm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("상각개월수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("상각개월수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("상각개월수 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 상각시작일자 (START_DT) */
	private static void checkStartDt(RsDacVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상각시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("상각시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 해약일시상각여부 (LAPSE_YN) */
	private static void checkLapseYn(RsDacVO vo, List<String> errors) {
		String value = vo.getLapseYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("해약일시상각여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RsDacVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RsDacVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RsDacVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RsDacVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getRemainAmt()).compareTo(AmtUtil.toDec(vo.getDeferAmt()).subtract(AmtUtil.toDec(vo.getAmortAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (미상각금액 = 이연금액 - 상각금액)");
		}
		if (AmtUtil.toDec(vo.getAmortAmt()).compareTo(AmtUtil.toDec(vo.getDeferAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (상각금액 ≤ 이연금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(RsDacVO vo) {
		// 미상각금액 = 이연금액 - 상각금액
		vo.setRemainAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getDeferAmt()).subtract(AmtUtil.toDec(vo.getAmortAmt()))));
	}
}
