package kr.co.nurilife.fis.ar.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ArSuspenseValidator.java
 * @Description : 가수금 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     오지은         최초생성
 * @ 2018.01.20     오지은         CSR-2018-0146 개인정보 마스킹 적용
 * @ 2024.05.14     신미경         CSR-2024-0183 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ArSuspenseValidator {

	private ArSuspenseValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ArSuspenseVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ArSuspenseVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSuspNo(vo, errors);
		checkDepositDt(vo, errors);
		checkBankCd(vo, errors);
		checkDepositorNm(vo, errors);
		checkDepositAmt(vo, errors);
		checkClearAmt(vo, errors);
		checkClearDueDt(vo, errors);
		checkSuspTypeCd(vo, errors);
		checkContNo(vo, errors);
		checkAutoMatchYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 가수번호 (SUSP_NO) */
	private static void checkSuspNo(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getSuspNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("가수번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("가수번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 입금일자 (DEPOSIT_DT) */
	private static void checkDepositDt(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getDepositDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("입금일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("입금일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 은행코드 (BANK_CD) */
	private static void checkBankCd(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("은행코드 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 입금자명 (DEPOSITOR_NM) */
	private static void checkDepositorNm(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getDepositorNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("입금자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("입금자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 입금금액 (DEPOSIT_AMT) */
	private static void checkDepositAmt(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getDepositAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("입금금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("입금금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("입금금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 정리금액 (CLEAR_AMT) */
	private static void checkClearAmt(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getClearAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("정리금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("정리금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("정리금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 정리기한일자 (CLEAR_DUE_DT) */
	private static void checkClearDueDt(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getClearDueDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("정리기한일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 가수유형 (SUSP_TYPE_CD) */
	private static void checkSuspTypeCd(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getSuspTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("가수유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 추정계약번호 (CONT_NO) */
	private static void checkContNo(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("추정계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 자동매칭여부 (AUTO_MATCH_YN) */
	private static void checkAutoMatchYn(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getAutoMatchYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("자동매칭여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ArSuspenseVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(ArSuspenseVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getClearAmt()).compareTo(AmtUtil.toDec(vo.getDepositAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (정리금액 ≤ 입금금액)");
		}
		if (!ValidUtil.isEmpty(vo.getDepositDt()) && !ValidUtil.isEmpty(vo.getClearDueDt()) && vo.getDepositDt().compareTo(vo.getClearDueDt()) > 0) {
			errors.add("입금일자은(는) 정리기한일자보다 늦을 수 없습니다.");
		}
	}
}
