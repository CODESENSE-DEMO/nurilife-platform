package kr.co.nurilife.sfa.rm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RmDismissValidator.java
 * @Description : 해촉 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     오지은         최초생성
 * @ 2020.07.11     윤태식         CSR-2020-0383 화면 항목 변경
 * @ 2021.05.05     강민호         CSR-2021-0799 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RmDismissValidator {

	private RmDismissValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RmDismissVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RmDismissVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDismissNo(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkRequestDt(vo, errors);
		checkDismissDt(vo, errors);
		checkReasonCd(vo, errors);
		checkRemainContCnt(vo, errors);
		checkTransferAgentCd(vo, errors);
		checkUnpaidCommAmt(vo, errors);
		checkReturnAmt(vo, errors);
		checkBlackYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 해촉번호 (DISMISS_NO) */
	private static void checkDismissNo(RmDismissVO vo, List<String> errors) {
		String value = vo.getDismissNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("해촉번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("해촉번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(RmDismissVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(RmDismissVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 신청일자 (REQUEST_DT) */
	private static void checkRequestDt(RmDismissVO vo, List<String> errors) {
		String value = vo.getRequestDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 해촉일자 (DISMISS_DT) */
	private static void checkDismissDt(RmDismissVO vo, List<String> errors) {
		String value = vo.getDismissDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("해촉일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 해촉사유 (REASON_CD) */
	private static void checkReasonCd(RmDismissVO vo, List<String> errors) {
		String value = vo.getReasonCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("해촉사유 코드는 숫자 2자리입니다.");
		}
	}

	/** 잔여계약건수 (REMAIN_CONT_CNT) */
	private static void checkRemainContCnt(RmDismissVO vo, List<String> errors) {
		String value = vo.getRemainContCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("잔여계약건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("잔여계약건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("잔여계약건수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 이관설계사 (TRANSFER_AGENT_CD) */
	private static void checkTransferAgentCd(RmDismissVO vo, List<String> errors) {
		String value = vo.getTransferAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("이관설계사 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 미지급수수료금액 (UNPAID_COMM_AMT) */
	private static void checkUnpaidCommAmt(RmDismissVO vo, List<String> errors) {
		String value = vo.getUnpaidCommAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("미지급수수료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("미지급수수료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("미지급수수료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 반환금액 (RETURN_AMT) */
	private static void checkReturnAmt(RmDismissVO vo, List<String> errors) {
		String value = vo.getReturnAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("반환금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("반환금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("반환금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 재위촉제한여부 (BLACK_YN) */
	private static void checkBlackYn(RmDismissVO vo, List<String> errors) {
		String value = vo.getBlackYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("재위촉제한여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RmDismissVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RmDismissVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RmDismissVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RmDismissVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getRequestDt()) && !ValidUtil.isEmpty(vo.getDismissDt()) && vo.getRequestDt().compareTo(vo.getDismissDt()) > 0) {
			errors.add("신청일자은(는) 해촉일자보다 늦을 수 없습니다.");
		}
	}
}
