package kr.co.nurilife.cpt.py.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PyAutoTransferValidator.java
 * @Description : 자동이체신청 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PyAutoTransferValidator {

	private PyAutoTransferValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PyAutoTransferVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PyAutoTransferVO vo) {
		List<String> errors = new ArrayList<String>();
		checkAutoTransferNo(vo, errors);
		checkContNo(vo, errors);
		checkDepositorNm(vo, errors);
		checkBankCd(vo, errors);
		checkAcctNo(vo, errors);
		checkTransferDay(vo, errors);
		checkReqDt(vo, errors);
		checkApplyDt(vo, errors);
		checkAgreeFileYn(vo, errors);
		checkResultCd(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 이체신청번호 (AUTO_TRANSFER_NO) */
	private static void checkAutoTransferNo(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getAutoTransferNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이체신청번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("이체신청번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 예금주명 (DEPOSITOR_NM) */
	private static void checkDepositorNm(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getDepositorNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예금주명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("예금주명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 은행코드 (BANK_CD) */
	private static void checkBankCd(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("은행코드 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 계좌번호 (ACCT_NO) */
	private static void checkAcctNo(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getAcctNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("계좌번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 이체일 (TRANSFER_DAY) */
	private static void checkTransferDay(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getTransferDay();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이체일 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이체일 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 2) {
			errors.add("이체일 값은 2자리를 넘을 수 없습니다.");
		}
	}

	/** 신청일자 (REQ_DT) */
	private static void checkReqDt(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 적용일자 (APPLY_DT) */
	private static void checkApplyDt(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 동의자료등록여부 (AGREE_FILE_YN) */
	private static void checkAgreeFileYn(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getAgreeFileYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("동의자료등록여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 등록결과 (RESULT_CD) */
	private static void checkResultCd(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getResultCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("등록결과 코드는 숫자 2자리입니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PyAutoTransferVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(PyAutoTransferVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getApplyDt()) && vo.getReqDt().compareTo(vo.getApplyDt()) > 0) {
			errors.add("신청일자은(는) 적용일자보다 늦을 수 없습니다.");
		}
	}
}
