package kr.co.nurilife.fis.tx.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : TxVatReportValidator.java
 * @Description : 부가세신고 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     권혁진         최초생성
 * @ 2016.01.18     황보람         CSR-2016-0879 페이징 오류 수정
 * @ 2017.12.18     정수진         CSR-2017-0816 컬럼 추가에 따른 수정
 * @ 2019.10.11     오지은         CSR-2019-0275 정렬순서 변경
 * @ 2020.01.09     조은비         CSR-2020-0717 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class TxVatReportValidator {

	private TxVatReportValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(TxVatReportVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(TxVatReportVO vo) {
		List<String> errors = new ArrayList<String>();
		checkVatReportNo(vo, errors);
		checkVatYy(vo, errors);
		checkVatTermCd(vo, errors);
		checkReportDt(vo, errors);
		checkSalesAmt(vo, errors);
		checkPurchaseAmt(vo, errors);
		checkSalesTaxAmt(vo, errors);
		checkPurchaseTaxAmt(vo, errors);
		checkPayTaxAmt(vo, errors);
		checkTaxOfficeNm(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 신고번호 (VAT_REPORT_NO) */
	private static void checkVatReportNo(TxVatReportVO vo, List<String> errors) {
		String value = vo.getVatReportNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신고번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("신고번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 신고연도 (VAT_YY) */
	private static void checkVatYy(TxVatReportVO vo, List<String> errors) {
		String value = vo.getVatYy();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("신고연도 값이 너무 깁니다. (최대 4바이트)");
		}
	}

	/** 신고기수 (VAT_TERM_CD) */
	private static void checkVatTermCd(TxVatReportVO vo, List<String> errors) {
		String value = vo.getVatTermCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("신고기수 코드는 숫자 1자리입니다.");
		}
	}

	/** 신고일자 (REPORT_DT) */
	private static void checkReportDt(TxVatReportVO vo, List<String> errors) {
		String value = vo.getReportDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신고일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신고일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 매출금액 (SALES_AMT) */
	private static void checkSalesAmt(TxVatReportVO vo, List<String> errors) {
		String value = vo.getSalesAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매출금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매출금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매출금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매입금액 (PURCHASE_AMT) */
	private static void checkPurchaseAmt(TxVatReportVO vo, List<String> errors) {
		String value = vo.getPurchaseAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매입금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매입금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매입금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매출세액금액 (SALES_TAX_AMT) */
	private static void checkSalesTaxAmt(TxVatReportVO vo, List<String> errors) {
		String value = vo.getSalesTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매출세액금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매출세액금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매출세액금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매입세액금액 (PURCHASE_TAX_AMT) */
	private static void checkPurchaseTaxAmt(TxVatReportVO vo, List<String> errors) {
		String value = vo.getPurchaseTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매입세액금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매입세액금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매입세액금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 납부세액금액 (PAY_TAX_AMT) */
	private static void checkPayTaxAmt(TxVatReportVO vo, List<String> errors) {
		String value = vo.getPayTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("납부세액금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("납부세액금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 관할세무서명 (TAX_OFFICE_NM) */
	private static void checkTaxOfficeNm(TxVatReportVO vo, List<String> errors) {
		String value = vo.getTaxOfficeNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("관할세무서명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("관할세무서명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(TxVatReportVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(TxVatReportVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(TxVatReportVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(TxVatReportVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getPayTaxAmt()).compareTo(AmtUtil.toDec(vo.getSalesTaxAmt()).subtract(AmtUtil.toDec(vo.getPurchaseTaxAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (납부세액금액 = 매출세액금액 - 매입세액금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(TxVatReportVO vo) {
		// 납부세액금액 = 매출세액금액 - 매입세액금액
		vo.setPayTaxAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSalesTaxAmt()).subtract(AmtUtil.toDec(vo.getPurchaseTaxAmt()))));
	}
}
