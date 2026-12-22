package kr.co.nurilife.ccs.ct.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CtConsultValidator.java
 * @Description : 상담이력 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     이정민         최초생성
 * @ 2018.12.22     황보람         CSR-2018-0096 불필요 로그 정리
 * @ 2021.01.11     조은비         CSR-2021-0505 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CtConsultValidator {

	private CtConsultValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CtConsultVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CtConsultVO vo) {
		List<String> errors = new ArrayList<String>();
		checkConsultNo(vo, errors);
		checkConsultDt(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkContNo(vo, errors);
		checkConsultTypeCd(vo, errors);
		checkConsultCn(vo, errors);
		checkAgentId(vo, errors);
		checkReContactDt(vo, errors);
		checkAuthYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 상담번호 (CONSULT_NO) */
	private static void checkConsultNo(CtConsultVO vo, List<String> errors) {
		String value = vo.getConsultNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상담번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("상담번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 상담일자 (CONSULT_DT) */
	private static void checkConsultDt(CtConsultVO vo, List<String> errors) {
		String value = vo.getConsultDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상담일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("상담일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(CtConsultVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(CtConsultVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(CtConsultVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 상담유형 (CONSULT_TYPE_CD) */
	private static void checkConsultTypeCd(CtConsultVO vo, List<String> errors) {
		String value = vo.getConsultTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상담유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 상담내용 (CONSULT_CN) */
	private static void checkConsultCn(CtConsultVO vo, List<String> errors) {
		String value = vo.getConsultCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 2000) {
			errors.add("상담내용 값이 너무 깁니다. (최대 2000바이트)");
		}
	}

	/** 상담원ID (AGENT_ID) */
	private static void checkAgentId(CtConsultVO vo, List<String> errors) {
		String value = vo.getAgentId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("상담원ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 재연락일자 (RE_CONTACT_DT) */
	private static void checkReContactDt(CtConsultVO vo, List<String> errors) {
		String value = vo.getReContactDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("재연락일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 본인확인여부 (AUTH_YN) */
	private static void checkAuthYn(CtConsultVO vo, List<String> errors) {
		String value = vo.getAuthYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("본인확인여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CtConsultVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CtConsultVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CtConsultVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CtConsultVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getConsultDt()) && !ValidUtil.isEmpty(vo.getReContactDt()) && vo.getConsultDt().compareTo(vo.getReContactDt()) > 0) {
			errors.add("상담일자은(는) 재연락일자보다 늦을 수 없습니다.");
		}
	}
}
