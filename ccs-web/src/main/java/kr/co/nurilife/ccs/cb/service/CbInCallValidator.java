package kr.co.nurilife.ccs.cb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CbInCallValidator.java
 * @Description : 인바운드콜 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     조은비         최초생성
 * @ 2014.08.07     한승우         CSR-2014-0188 예외처리 보완
 * @ 2017.07.26     김성훈         CSR-2017-0126 예외처리 보완
 * @ 2021.07.25     오지은         CSR-2021-0203 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CbInCallValidator {

	private CbInCallValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CbInCallVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CbInCallVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCallNo(vo, errors);
		checkCallDt(vo, errors);
		checkCallTm(vo, errors);
		checkCallerTelNo(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkIvrMenuCd(vo, errors);
		checkWaitSec(vo, errors);
		checkTalkSec(vo, errors);
		checkAgentId(vo, errors);
		checkAbandonYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 콜번호 (CALL_NO) */
	private static void checkCallNo(CbInCallVO vo, List<String> errors) {
		String value = vo.getCallNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("콜번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("콜번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 콜일자 (CALL_DT) */
	private static void checkCallDt(CbInCallVO vo, List<String> errors) {
		String value = vo.getCallDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("콜일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("콜일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 콜시각 (CALL_TM) */
	private static void checkCallTm(CbInCallVO vo, List<String> errors) {
		String value = vo.getCallTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("콜시각 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("콜시각 시각이 올바르지 않습니다.");
		}
	}

	/** 발신번호 (CALLER_TEL_NO) */
	private static void checkCallerTelNo(CbInCallVO vo, List<String> errors) {
		String value = vo.getCallerTelNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("발신번호 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("발신번호 형식이 올바르지 않습니다.");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(CbInCallVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(CbInCallVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** ARS메뉴 (IVR_MENU_CD) */
	private static void checkIvrMenuCd(CbInCallVO vo, List<String> errors) {
		String value = vo.getIvrMenuCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("ARS메뉴 코드는 숫자 2자리입니다.");
		}
	}

	/** 대기초 (WAIT_SEC) */
	private static void checkWaitSec(CbInCallVO vo, List<String> errors) {
		String value = vo.getWaitSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대기초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대기초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("대기초 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 통화초 (TALK_SEC) */
	private static void checkTalkSec(CbInCallVO vo, List<String> errors) {
		String value = vo.getTalkSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("통화초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("통화초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("통화초 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 상담원ID (AGENT_ID) */
	private static void checkAgentId(CbInCallVO vo, List<String> errors) {
		String value = vo.getAgentId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("상담원ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 포기호여부 (ABANDON_YN) */
	private static void checkAbandonYn(CbInCallVO vo, List<String> errors) {
		String value = vo.getAbandonYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("포기호여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CbInCallVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CbInCallVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CbInCallVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
