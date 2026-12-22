package kr.co.nurilife.fis.tx.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : TxWithholdingValidator.java
 * @Description : 원천세 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     이정민         최초생성
 * @ 2017.04.15     서준호         CSR-2017-0155 화면 항목 변경
 * @ 2019.10.04     김성훈         CSR-2019-0646 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class TxWithholdingValidator {

	private TxWithholdingValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(TxWithholdingVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(TxWithholdingVO vo) {
		List<String> errors = new ArrayList<String>();
		checkWithholdNo(vo, errors);
		checkPayYm(vo, errors);
		checkIncomeTypeCd(vo, errors);
		checkEarnerNo(vo, errors);
		checkEarnerNm(vo, errors);
		checkIncomeAmt(vo, errors);
		checkTaxRate(vo, errors);
		checkIncomeTaxAmt(vo, errors);
		checkLocalTaxAmt(vo, errors);
		checkReportDt(vo, errors);
		checkResidentYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 원천번호 (WITHHOLD_NO) */
	private static void checkWithholdNo(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getWithholdNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("원천번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("원천번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 지급년월 (PAY_YM) */
	private static void checkPayYm(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getPayYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("지급년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("지급년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 소득구분 (INCOME_TYPE_CD) */
	private static void checkIncomeTypeCd(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getIncomeTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("소득구분 코드는 숫자 2자리입니다.");
		}
	}

	/** 소득자번호 (EARNER_NO) */
	private static void checkEarnerNo(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getEarnerNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("소득자번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 소득자명 (EARNER_NM) */
	private static void checkEarnerNm(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getEarnerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("소득자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("소득자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 지급소득금액 (INCOME_AMT) */
	private static void checkIncomeAmt(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getIncomeAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지급소득금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지급소득금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("지급소득금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 세율 (TAX_RATE) */
	private static void checkTaxRate(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getTaxRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("세율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("세율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("세율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 소득세금액 (INCOME_TAX_AMT) */
	private static void checkIncomeTaxAmt(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getIncomeTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("소득세금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("소득세금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("소득세금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 지방소득세금액 (LOCAL_TAX_AMT) */
	private static void checkLocalTaxAmt(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getLocalTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지방소득세금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지방소득세금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("지방소득세금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 신고일자 (REPORT_DT) */
	private static void checkReportDt(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getReportDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신고일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신고일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 거주자여부 (RESIDENT_YN) */
	private static void checkResidentYn(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getResidentYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("거주자여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(TxWithholdingVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(TxWithholdingVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getIncomeTaxAmt()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getIncomeAmt()).multiply(AmtUtil.toDec(vo.getTaxRate())), new BigDecimal("100"), 0)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (소득세금액 = 지급소득금액 * 세율 / 100)");
		}
		if (AmtUtil.toDec(vo.getLocalTaxAmt()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getIncomeTaxAmt()), new BigDecimal("10"), 0)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (지방소득세금액 = 소득세금액 / 10)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(TxWithholdingVO vo) {
		// 소득세금액 = 지급소득금액 * 세율 / 100
		vo.setIncomeTaxAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getIncomeAmt()).multiply(AmtUtil.toDec(vo.getTaxRate())), new BigDecimal("100"), 0)));
		// 지방소득세금액 = 소득세금액 / 10
		vo.setLocalTaxAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getIncomeTaxAmt()), new BigDecimal("10"), 0)));
	}
}
