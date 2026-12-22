package kr.co.nurilife.fis.ap.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ApPayReqValidator.java
 * @Description : 지급요청 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ApPayReqValidator {

	private ApPayReqValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ApPayReqVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ApPayReqVO vo) {
		List<String> errors = new ArrayList<String>();
		checkPayReqNo(vo, errors);
		checkReqDt(vo, errors);
		checkPayDueDt(vo, errors);
		checkVendorCd(vo, errors);
		checkVendorNm(vo, errors);
		checkBankCd(vo, errors);
		checkAcctNo(vo, errors);
		checkSupplyAmt(vo, errors);
		checkVatAmt(vo, errors);
		checkPayAmt(vo, errors);
		checkPayTypeCd(vo, errors);
		checkUrgentYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 지급요청번호 (PAY_REQ_NO) */
	private static void checkPayReqNo(ApPayReqVO vo, List<String> errors) {
		String value = vo.getPayReqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("지급요청번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("지급요청번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 요청일자 (REQ_DT) */
	private static void checkReqDt(ApPayReqVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("요청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("요청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 지급예정일 (PAY_DUE_DT) */
	private static void checkPayDueDt(ApPayReqVO vo, List<String> errors) {
		String value = vo.getPayDueDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("지급예정일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 거래처코드 (VENDOR_CD) */
	private static void checkVendorCd(ApPayReqVO vo, List<String> errors) {
		String value = vo.getVendorCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("거래처코드 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 거래처명 (VENDOR_NM) */
	private static void checkVendorNm(ApPayReqVO vo, List<String> errors) {
		String value = vo.getVendorNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("거래처명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("거래처명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 은행코드 (BANK_CD) */
	private static void checkBankCd(ApPayReqVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("은행코드 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 계좌번호 (ACCT_NO) */
	private static void checkAcctNo(ApPayReqVO vo, List<String> errors) {
		String value = vo.getAcctNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("계좌번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 공급가액 (SUPPLY_AMT) */
	private static void checkSupplyAmt(ApPayReqVO vo, List<String> errors) {
		String value = vo.getSupplyAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("공급가액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("공급가액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("공급가액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 부가세액 (VAT_AMT) */
	private static void checkVatAmt(ApPayReqVO vo, List<String> errors) {
		String value = vo.getVatAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("부가세액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("부가세액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("부가세액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 지급금액 (PAY_AMT) */
	private static void checkPayAmt(ApPayReqVO vo, List<String> errors) {
		String value = vo.getPayAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("지급금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 지급유형 (PAY_TYPE_CD) */
	private static void checkPayTypeCd(ApPayReqVO vo, List<String> errors) {
		String value = vo.getPayTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("지급유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 긴급여부 (URGENT_YN) */
	private static void checkUrgentYn(ApPayReqVO vo, List<String> errors) {
		String value = vo.getUrgentYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("긴급여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ApPayReqVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ApPayReqVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ApPayReqVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(ApPayReqVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getPayAmt()).compareTo(AmtUtil.toDec(vo.getSupplyAmt()).add(AmtUtil.toDec(vo.getVatAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (지급금액 = 공급가액 + 부가세액)");
		}
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getPayDueDt()) && vo.getReqDt().compareTo(vo.getPayDueDt()) > 0) {
			errors.add("요청일자은(는) 지급예정일보다 늦을 수 없습니다.");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(ApPayReqVO vo) {
		// 지급금액 = 공급가액 + 부가세액
		vo.setPayAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSupplyAmt()).add(AmtUtil.toDec(vo.getVatAmt()))));
	}
}
