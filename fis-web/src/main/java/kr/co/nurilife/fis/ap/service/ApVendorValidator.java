package kr.co.nurilife.fis.ap.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ApVendorValidator.java
 * @Description : 거래처 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     신미경         최초생성
 * @ 2020.02.19     김성훈         CSR-2020-0136 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ApVendorValidator {

	private ApVendorValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ApVendorVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ApVendorVO vo) {
		List<String> errors = new ArrayList<String>();
		checkVendorCd(vo, errors);
		checkVendorNm(vo, errors);
		checkBizNo(vo, errors);
		checkCeoNm(vo, errors);
		checkBizTypeNm(vo, errors);
		checkTelNo(vo, errors);
		checkZip(vo, errors);
		checkAddr(vo, errors);
		checkCreditLimitAmt(vo, errors);
		checkContractStartDt(vo, errors);
		checkContractEndDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 거래처코드 (VENDOR_CD) */
	private static void checkVendorCd(ApVendorVO vo, List<String> errors) {
		String value = vo.getVendorCd();
		if (ValidUtil.isEmpty(value)) {
			errors.add("거래처코드은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("거래처코드 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 거래처명 (VENDOR_NM) */
	private static void checkVendorNm(ApVendorVO vo, List<String> errors) {
		String value = vo.getVendorNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("거래처명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("거래처명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 사업자등록번호 (BIZ_NO) */
	private static void checkBizNo(ApVendorVO vo, List<String> errors) {
		String value = vo.getBizNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 12) {
			errors.add("사업자등록번호 값이 너무 깁니다. (최대 12바이트)");
		}
		if (!ValidUtil.isBizNo(value)) {
			errors.add("사업자등록번호 검증번호가 맞지 않습니다.");
		}
	}

	/** 대표자명 (CEO_NM) */
	private static void checkCeoNm(ApVendorVO vo, List<String> errors) {
		String value = vo.getCeoNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("대표자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 업태 (BIZ_TYPE_NM) */
	private static void checkBizTypeNm(ApVendorVO vo, List<String> errors) {
		String value = vo.getBizTypeNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("업태 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 전화번호 (TEL_NO) */
	private static void checkTelNo(ApVendorVO vo, List<String> errors) {
		String value = vo.getTelNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("전화번호 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("전화번호 형식이 올바르지 않습니다.");
		}
	}

	/** 우편번호 (ZIP) */
	private static void checkZip(ApVendorVO vo, List<String> errors) {
		String value = vo.getZip();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("우편번호 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!value.matches("[0-9]{5}")) {
			errors.add("우편번호 값은 5자리 숫자입니다.");
		}
	}

	/** 주소 (ADDR) */
	private static void checkAddr(ApVendorVO vo, List<String> errors) {
		String value = vo.getAddr();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("주소 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 여신한도금액 (CREDIT_LIMIT_AMT) */
	private static void checkCreditLimitAmt(ApVendorVO vo, List<String> errors) {
		String value = vo.getCreditLimitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("여신한도금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("여신한도금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("여신한도금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 거래시작일 (CONTRACT_START_DT) */
	private static void checkContractStartDt(ApVendorVO vo, List<String> errors) {
		String value = vo.getContractStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("거래시작일은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("거래시작일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 거래종료일 (CONTRACT_END_DT) */
	private static void checkContractEndDt(ApVendorVO vo, List<String> errors) {
		String value = vo.getContractEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("거래종료일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ApVendorVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ApVendorVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ApVendorVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(ApVendorVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getContractStartDt()) && !ValidUtil.isEmpty(vo.getContractEndDt()) && vo.getContractStartDt().compareTo(vo.getContractEndDt()) > 0) {
			errors.add("거래시작일은(는) 거래종료일보다 늦을 수 없습니다.");
		}
	}
}
