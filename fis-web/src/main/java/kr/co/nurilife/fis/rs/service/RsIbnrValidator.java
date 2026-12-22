package kr.co.nurilife.fis.rs.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RsIbnrValidator.java
 * @Description : 미보고발생손해액 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     임재현         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RsIbnrValidator {

	private RsIbnrValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RsIbnrVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RsIbnrVO vo) {
		List<String> errors = new ArrayList<String>();
		checkIbnrNo(vo, errors);
		checkBaseDt(vo, errors);
		checkCoverTypeCd(vo, errors);
		checkAccidentYy(vo, errors);
		checkPaidAmt(vo, errors);
		checkCaseReserveAmt(vo, errors);
		checkIbnrAmt(vo, errors);
		checkDevFactor(vo, errors);
		checkMethodCd(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 산출번호 (IBNR_NO) */
	private static void checkIbnrNo(RsIbnrVO vo, List<String> errors) {
		String value = vo.getIbnrNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("산출번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("산출번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(RsIbnrVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 담보유형 (COVER_TYPE_CD) */
	private static void checkCoverTypeCd(RsIbnrVO vo, List<String> errors) {
		String value = vo.getCoverTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("담보유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 사고연도 (ACCIDENT_YY) */
	private static void checkAccidentYy(RsIbnrVO vo, List<String> errors) {
		String value = vo.getAccidentYy();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("사고연도 값이 너무 깁니다. (최대 4바이트)");
		}
	}

	/** 지급보험금액 (PAID_AMT) */
	private static void checkPaidAmt(RsIbnrVO vo, List<String> errors) {
		String value = vo.getPaidAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지급보험금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지급보험금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("지급보험금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 개별추산금액 (CASE_RESERVE_AMT) */
	private static void checkCaseReserveAmt(RsIbnrVO vo, List<String> errors) {
		String value = vo.getCaseReserveAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("개별추산금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("개별추산금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("개별추산금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 미보고금액 (IBNR_AMT) */
	private static void checkIbnrAmt(RsIbnrVO vo, List<String> errors) {
		String value = vo.getIbnrAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("미보고금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("미보고금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("미보고금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 진전계수 (DEV_FACTOR) */
	private static void checkDevFactor(RsIbnrVO vo, List<String> errors) {
		String value = vo.getDevFactor();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("진전계수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("진전계수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("진전계수 값이 허용 범위를 넘습니다.");
		}
	}

	/** 산출방법 (METHOD_CD) */
	private static void checkMethodCd(RsIbnrVO vo, List<String> errors) {
		String value = vo.getMethodCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("산출방법 코드는 숫자 2자리입니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RsIbnrVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RsIbnrVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RsIbnrVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
