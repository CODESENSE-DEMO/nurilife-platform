package kr.co.nurilife.fis.tx.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : TxTaxInvoiceValidator.java
 * @Description : 세금계산서 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     윤태식         최초생성
 * @ 2021.05.10     한승우         CSR-2021-0685 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class TxTaxInvoiceValidator {

	private TxTaxInvoiceValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(TxTaxInvoiceVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(TxTaxInvoiceVO vo) {
		List<String> errors = new ArrayList<String>();
		checkInvoiceNo(vo, errors);
		checkWriteDt(vo, errors);
		checkSendDt(vo, errors);
		checkSupplierBizNo(vo, errors);
		checkBuyerBizNo(vo, errors);
		checkBuyerNm(vo, errors);
		checkSupplyAmt(vo, errors);
		checkTaxAmt(vo, errors);
		checkInvoiceTypeCd(vo, errors);
		checkNtsAprvNo(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 계산서번호 (INVOICE_NO) */
	private static void checkInvoiceNo(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getInvoiceNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계산서번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 24) {
			errors.add("계산서번호 값이 너무 깁니다. (최대 24바이트)");
		}
	}

	/** 작성일자 (WRITE_DT) */
	private static void checkWriteDt(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getWriteDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("작성일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("작성일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 전송일자 (SEND_DT) */
	private static void checkSendDt(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getSendDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("전송일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 공급자사업자번호 (SUPPLIER_BIZ_NO) */
	private static void checkSupplierBizNo(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getSupplierBizNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 12) {
			errors.add("공급자사업자번호 값이 너무 깁니다. (최대 12바이트)");
		}
		if (!ValidUtil.isBizNo(value)) {
			errors.add("공급자사업자번호 검증번호가 맞지 않습니다.");
		}
	}

	/** 매입자사업자번호 (BUYER_BIZ_NO) */
	private static void checkBuyerBizNo(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getBuyerBizNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 12) {
			errors.add("매입자사업자번호 값이 너무 깁니다. (최대 12바이트)");
		}
		if (!ValidUtil.isBizNo(value)) {
			errors.add("매입자사업자번호 검증번호가 맞지 않습니다.");
		}
	}

	/** 매입자명 (BUYER_NM) */
	private static void checkBuyerNm(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getBuyerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("매입자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("매입자명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 공급금액 (SUPPLY_AMT) */
	private static void checkSupplyAmt(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getSupplyAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("공급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("공급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("공급금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 세액금액 (TAX_AMT) */
	private static void checkTaxAmt(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("세액금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("세액금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("세액금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 계산서유형 (INVOICE_TYPE_CD) */
	private static void checkInvoiceTypeCd(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getInvoiceTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("계산서유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 국세청승인번호 (NTS_APRV_NO) */
	private static void checkNtsAprvNo(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getNtsAprvNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 24) {
			errors.add("국세청승인번호 값이 너무 깁니다. (최대 24바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(TxTaxInvoiceVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(TxTaxInvoiceVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getTaxAmt()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getSupplyAmt()), new BigDecimal("10"), 0)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (세액금액 = 공급금액 / 10)");
		}
		if (!ValidUtil.isEmpty(vo.getWriteDt()) && !ValidUtil.isEmpty(vo.getSendDt()) && vo.getWriteDt().compareTo(vo.getSendDt()) > 0) {
			errors.add("작성일자은(는) 전송일자보다 늦을 수 없습니다.");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(TxTaxInvoiceVO vo) {
		// 세액금액 = 공급금액 / 10
		vo.setTaxAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getSupplyAmt()), new BigDecimal("10"), 0)));
	}
}
