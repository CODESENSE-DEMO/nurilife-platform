package kr.co.nurilife.dws.ft.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FtFactPremiumValidator.java
 * @Description : 수입보험료팩트 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     황보람         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class FtFactPremiumValidator {

	private FtFactPremiumValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(FtFactPremiumVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(FtFactPremiumVO vo) {
		List<String> errors = new ArrayList<String>();
		checkFactPremNo(vo, errors);
		checkBaseDt(vo, errors);
		checkProdKey(vo, errors);
		checkChannelCd(vo, errors);
		checkPremNm(vo, errors);
		checkFirstPremAmt(vo, errors);
		checkContPremAmt(vo, errors);
		checkUnpaidAmt(vo, errors);
		checkPayCnt(vo, errors);
		checkAdjustYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 팩트번호 (FACT_PREM_NO) */
	private static void checkFactPremNo(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getFactPremNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("팩트번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("팩트번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상품키 (PROD_KEY) */
	private static void checkProdKey(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getProdKey();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("상품키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 채널 (CHANNEL_CD) */
	private static void checkChannelCd(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getChannelCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("채널 코드는 숫자 2자리입니다.");
		}
	}

	/** 보험료구분명 (PREM_NM) */
	private static void checkPremNm(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getPremNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("보험료구분명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("보험료구분명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 초회보험료금액 (FIRST_PREM_AMT) */
	private static void checkFirstPremAmt(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getFirstPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("초회보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("초회보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("초회보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 계속보험료금액 (CONT_PREM_AMT) */
	private static void checkContPremAmt(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getContPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("계속보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("계속보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("계속보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 미수보험료금액 (UNPAID_AMT) */
	private static void checkUnpaidAmt(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getUnpaidAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("미수보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("미수보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("미수보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 납입건수 (PAY_CNT) */
	private static void checkPayCnt(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getPayCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("납입건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("납입건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("납입건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 조정여부 (ADJUST_YN) */
	private static void checkAdjustYn(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getAdjustYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("조정여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(FtFactPremiumVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
