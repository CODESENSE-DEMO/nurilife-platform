package kr.co.nurilife.fis.iv.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : IvLoanValidator.java
 * @Description : 대출자산 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     신미경         최초생성
 * @ 2019.11.23     윤태식         CSR-2019-0696 운영 오류 수정
 * @ 2022.12.09     한승우         CSR-2022-0615 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class IvLoanValidator {

	private IvLoanValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(IvLoanVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(IvLoanVO vo) {
		List<String> errors = new ArrayList<String>();
		checkLoanNo(vo, errors);
		checkBorrowerNm(vo, errors);
		checkLoanTypeCd(vo, errors);
		checkExecDt(vo, errors);
		checkExpireDt(vo, errors);
		checkLoanAmt(vo, errors);
		checkBalanceAmt(vo, errors);
		checkIntRate(vo, errors);
		checkCollateralAmt(vo, errors);
		checkOverdueDays(vo, errors);
		checkRefixYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 대출번호 (LOAN_NO) */
	private static void checkLoanNo(IvLoanVO vo, List<String> errors) {
		String value = vo.getLoanNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("대출번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("대출번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 차주명 (BORROWER_NM) */
	private static void checkBorrowerNm(IvLoanVO vo, List<String> errors) {
		String value = vo.getBorrowerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("차주명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("차주명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 대출유형 (LOAN_TYPE_CD) */
	private static void checkLoanTypeCd(IvLoanVO vo, List<String> errors) {
		String value = vo.getLoanTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("대출유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 실행일자 (EXEC_DT) */
	private static void checkExecDt(IvLoanVO vo, List<String> errors) {
		String value = vo.getExecDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("실행일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("실행일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 만기일자 (EXPIRE_DT) */
	private static void checkExpireDt(IvLoanVO vo, List<String> errors) {
		String value = vo.getExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("만기일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 대출금액 (LOAN_AMT) */
	private static void checkLoanAmt(IvLoanVO vo, List<String> errors) {
		String value = vo.getLoanAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대출금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대출금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("대출금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 잔액금액 (BALANCE_AMT) */
	private static void checkBalanceAmt(IvLoanVO vo, List<String> errors) {
		String value = vo.getBalanceAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("잔액금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("잔액금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("잔액금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 이율 (INT_RATE) */
	private static void checkIntRate(IvLoanVO vo, List<String> errors) {
		String value = vo.getIntRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("이율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 담보금액 (COLLATERAL_AMT) */
	private static void checkCollateralAmt(IvLoanVO vo, List<String> errors) {
		String value = vo.getCollateralAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("담보금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("담보금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("담보금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 연체일수 (OVERDUE_DAYS) */
	private static void checkOverdueDays(IvLoanVO vo, List<String> errors) {
		String value = vo.getOverdueDays();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("연체일수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("연체일수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("연체일수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 금리재산정여부 (REFIX_YN) */
	private static void checkRefixYn(IvLoanVO vo, List<String> errors) {
		String value = vo.getRefixYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("금리재산정여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(IvLoanVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(IvLoanVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(IvLoanVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(IvLoanVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getBalanceAmt()).compareTo(AmtUtil.toDec(vo.getLoanAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (잔액금액 ≤ 대출금액)");
		}
		if (!ValidUtil.isEmpty(vo.getExecDt()) && !ValidUtil.isEmpty(vo.getExpireDt()) && vo.getExecDt().compareTo(vo.getExpireDt()) > 0) {
			errors.add("실행일자은(는) 만기일자보다 늦을 수 없습니다.");
		}
	}
}
