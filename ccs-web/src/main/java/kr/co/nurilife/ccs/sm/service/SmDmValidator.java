package kr.co.nurilife.ccs.sm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : SmDmValidator.java
 * @Description : 우편발송 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     이정민         최초생성
 * @ 2014.09.21     김성훈         CSR-2014-0321 차세대 전환 대응
 * @ 2019.08.08     임재현         CSR-2019-0133 권한 체크 추가
 * @ 2022.05.22     오지은         CSR-2022-0311 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class SmDmValidator {

	private SmDmValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(SmDmVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(SmDmVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDmNo(vo, errors);
		checkSendDt(vo, errors);
		checkDmTypeCd(vo, errors);
		checkRecvNm(vo, errors);
		checkZip(vo, errors);
		checkAddr(vo, errors);
		checkRegisterNo(vo, errors);
		checkPostageAmt(vo, errors);
		checkReturnYn(vo, errors);
		checkReturnDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 우편번호 (DM_NO) */
	private static void checkDmNo(SmDmVO vo, List<String> errors) {
		String value = vo.getDmNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("우편번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("우편번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 발송일자 (SEND_DT) */
	private static void checkSendDt(SmDmVO vo, List<String> errors) {
		String value = vo.getSendDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발송일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발송일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 우편유형 (DM_TYPE_CD) */
	private static void checkDmTypeCd(SmDmVO vo, List<String> errors) {
		String value = vo.getDmTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("우편유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 수신자명 (RECV_NM) */
	private static void checkRecvNm(SmDmVO vo, List<String> errors) {
		String value = vo.getRecvNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("수신자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("수신자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 우편번호5 (ZIP) */
	private static void checkZip(SmDmVO vo, List<String> errors) {
		String value = vo.getZip();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("우편번호5 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!value.matches("[0-9]{5}")) {
			errors.add("우편번호5 값은 5자리 숫자입니다.");
		}
	}

	/** 주소 (ADDR) */
	private static void checkAddr(SmDmVO vo, List<String> errors) {
		String value = vo.getAddr();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("주소 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 등기번호 (REGISTER_NO) */
	private static void checkRegisterNo(SmDmVO vo, List<String> errors) {
		String value = vo.getRegisterNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("등기번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 우편료금액 (POSTAGE_AMT) */
	private static void checkPostageAmt(SmDmVO vo, List<String> errors) {
		String value = vo.getPostageAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("우편료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("우편료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 8) {
			errors.add("우편료금액 값은 8자리를 넘을 수 없습니다.");
		}
	}

	/** 반송여부 (RETURN_YN) */
	private static void checkReturnYn(SmDmVO vo, List<String> errors) {
		String value = vo.getReturnYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("반송여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 반송일자 (RETURN_DT) */
	private static void checkReturnDt(SmDmVO vo, List<String> errors) {
		String value = vo.getReturnDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("반송일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(SmDmVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(SmDmVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(SmDmVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(SmDmVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getSendDt()) && !ValidUtil.isEmpty(vo.getReturnDt()) && vo.getSendDt().compareTo(vo.getReturnDt()) > 0) {
			errors.add("발송일자은(는) 반송일자보다 늦을 수 없습니다.");
		}
	}
}
