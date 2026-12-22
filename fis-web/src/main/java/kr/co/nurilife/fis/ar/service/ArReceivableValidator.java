package kr.co.nurilife.fis.ar.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ArReceivableValidator.java
 * @Description : 미수채권 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ArReceivableValidator {

	private ArReceivableValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ArReceivableVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ArReceivableVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRecvNo(vo, errors);
		checkOccurDt(vo, errors);
		checkDueDt(vo, errors);
		checkDebtorCd(vo, errors);
		checkDebtorNm(vo, errors);
		checkRecvTypeCd(vo, errors);
		checkPrincipalAmt(vo, errors);
		checkInterestAmt(vo, errors);
		checkCollectAmt(vo, errors);
		checkBadDebtYn(vo, errors);
		checkGuaranteeYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 채권번호 (RECV_NO) */
	private static void checkRecvNo(ArReceivableVO vo, List<String> errors) {
		String value = vo.getRecvNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("채권번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("채권번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 발생일자 (OCCUR_DT) */
	private static void checkOccurDt(ArReceivableVO vo, List<String> errors) {
		String value = vo.getOccurDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발생일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발생일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 만기일자 (DUE_DT) */
	private static void checkDueDt(ArReceivableVO vo, List<String> errors) {
		String value = vo.getDueDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("만기일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 채무자코드 (DEBTOR_CD) */
	private static void checkDebtorCd(ArReceivableVO vo, List<String> errors) {
		String value = vo.getDebtorCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("채무자코드 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 채무자명 (DEBTOR_NM) */
	private static void checkDebtorNm(ArReceivableVO vo, List<String> errors) {
		String value = vo.getDebtorNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("채무자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("채무자명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 채권유형 (RECV_TYPE_CD) */
	private static void checkRecvTypeCd(ArReceivableVO vo, List<String> errors) {
		String value = vo.getRecvTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("채권유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 원금금액 (PRINCIPAL_AMT) */
	private static void checkPrincipalAmt(ArReceivableVO vo, List<String> errors) {
		String value = vo.getPrincipalAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("원금금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("원금금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("원금금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 이자금액 (INTEREST_AMT) */
	private static void checkInterestAmt(ArReceivableVO vo, List<String> errors) {
		String value = vo.getInterestAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이자금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이자금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("이자금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 회수금액 (COLLECT_AMT) */
	private static void checkCollectAmt(ArReceivableVO vo, List<String> errors) {
		String value = vo.getCollectAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("회수금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("회수금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("회수금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 부실채권여부 (BAD_DEBT_YN) */
	private static void checkBadDebtYn(ArReceivableVO vo, List<String> errors) {
		String value = vo.getBadDebtYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("부실채권여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 보증여부 (GUARANTEE_YN) */
	private static void checkGuaranteeYn(ArReceivableVO vo, List<String> errors) {
		String value = vo.getGuaranteeYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("보증여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ArReceivableVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ArReceivableVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ArReceivableVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(ArReceivableVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getCollectAmt()).compareTo(AmtUtil.toDec(vo.getPrincipalAmt()).add(AmtUtil.toDec(vo.getInterestAmt()))) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (회수금액 ≤ 원금금액 + 이자금액)");
		}
		if (!ValidUtil.isEmpty(vo.getOccurDt()) && !ValidUtil.isEmpty(vo.getDueDt()) && vo.getOccurDt().compareTo(vo.getDueDt()) > 0) {
			errors.add("발생일자은(는) 만기일자보다 늦을 수 없습니다.");
		}
	}
}
