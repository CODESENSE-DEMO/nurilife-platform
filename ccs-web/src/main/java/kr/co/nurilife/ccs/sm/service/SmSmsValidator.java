package kr.co.nurilife.ccs.sm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : SmSmsValidator.java
 * @Description : 문자발송 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class SmSmsValidator {

	private SmSmsValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(SmSmsVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(SmSmsVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSmsNo(vo, errors);
		checkSendDt(vo, errors);
		checkSendTm(vo, errors);
		checkRecvTelNo(vo, errors);
		checkCustNm(vo, errors);
		checkTemplateCd(vo, errors);
		checkMsgCn(vo, errors);
		checkMsgTypeCd(vo, errors);
		checkUnitAmt(vo, errors);
		checkResultCd(vo, errors);
		checkAdYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 발송번호 (SMS_NO) */
	private static void checkSmsNo(SmSmsVO vo, List<String> errors) {
		String value = vo.getSmsNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발송번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("발송번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 발송일자 (SEND_DT) */
	private static void checkSendDt(SmSmsVO vo, List<String> errors) {
		String value = vo.getSendDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발송일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발송일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 발송시각 (SEND_TM) */
	private static void checkSendTm(SmSmsVO vo, List<String> errors) {
		String value = vo.getSendTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("발송시각 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("발송시각 시각이 올바르지 않습니다.");
		}
	}

	/** 수신번호 (RECV_TEL_NO) */
	private static void checkRecvTelNo(SmSmsVO vo, List<String> errors) {
		String value = vo.getRecvTelNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("수신번호 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("수신번호 형식이 올바르지 않습니다.");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(SmSmsVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 템플릿코드 (TEMPLATE_CD) */
	private static void checkTemplateCd(SmSmsVO vo, List<String> errors) {
		String value = vo.getTemplateCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("템플릿코드 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 메시지내용 (MSG_CN) */
	private static void checkMsgCn(SmSmsVO vo, List<String> errors) {
		String value = vo.getMsgCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 2000) {
			errors.add("메시지내용 값이 너무 깁니다. (최대 2000바이트)");
		}
	}

	/** 메시지유형 (MSG_TYPE_CD) */
	private static void checkMsgTypeCd(SmSmsVO vo, List<String> errors) {
		String value = vo.getMsgTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("메시지유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 건당금액 (UNIT_AMT) */
	private static void checkUnitAmt(SmSmsVO vo, List<String> errors) {
		String value = vo.getUnitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("건당금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("건당금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("건당금액 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 발송결과 (RESULT_CD) */
	private static void checkResultCd(SmSmsVO vo, List<String> errors) {
		String value = vo.getResultCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("발송결과 코드는 숫자 2자리입니다.");
		}
	}

	/** 광고여부 (AD_YN) */
	private static void checkAdYn(SmSmsVO vo, List<String> errors) {
		String value = vo.getAdYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("광고여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(SmSmsVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(SmSmsVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(SmSmsVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
