package kr.co.nurilife.sfa.ac.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : AcProposalValidator.java
 * @Description : 가입설계 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     오지은         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class AcProposalValidator {

	private AcProposalValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(AcProposalVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(AcProposalVO vo) {
		List<String> errors = new ArrayList<String>();
		checkProposalNo(vo, errors);
		checkAgentCd(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkProdCd(vo, errors);
		checkProposalDt(vo, errors);
		checkValidEndDt(vo, errors);
		checkSumAssuredAmt(vo, errors);
		checkPremiumAmt(vo, errors);
		checkPayCycleCd(vo, errors);
		checkSignYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 설계번호 (PROPOSAL_NO) */
	private static void checkProposalNo(AcProposalVO vo, List<String> errors) {
		String value = vo.getProposalNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("설계번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(AcProposalVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(AcProposalVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(AcProposalVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 상품코드 (PROD_CD) */
	private static void checkProdCd(AcProposalVO vo, List<String> errors) {
		String value = vo.getProdCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 5) {
			errors.add("상품코드 값이 너무 깁니다. (최대 5바이트)");
		}
	}

	/** 설계일자 (PROPOSAL_DT) */
	private static void checkProposalDt(AcProposalVO vo, List<String> errors) {
		String value = vo.getProposalDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("설계일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 유효종료일자 (VALID_END_DT) */
	private static void checkValidEndDt(AcProposalVO vo, List<String> errors) {
		String value = vo.getValidEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("유효종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 가입금액 (SUM_ASSURED_AMT) */
	private static void checkSumAssuredAmt(AcProposalVO vo, List<String> errors) {
		String value = vo.getSumAssuredAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("가입금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("가입금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("가입금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 설계보험료금액 (PREMIUM_AMT) */
	private static void checkPremiumAmt(AcProposalVO vo, List<String> errors) {
		String value = vo.getPremiumAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("설계보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("설계보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("설계보험료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 납입주기 (PAY_CYCLE_CD) */
	private static void checkPayCycleCd(AcProposalVO vo, List<String> errors) {
		String value = vo.getPayCycleCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("납입주기 코드는 숫자 2자리입니다.");
		}
	}

	/** 전자서명여부 (SIGN_YN) */
	private static void checkSignYn(AcProposalVO vo, List<String> errors) {
		String value = vo.getSignYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("전자서명여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(AcProposalVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(AcProposalVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(AcProposalVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(AcProposalVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getProposalDt()) && !ValidUtil.isEmpty(vo.getValidEndDt()) && vo.getProposalDt().compareTo(vo.getValidEndDt()) > 0) {
			errors.add("설계일자은(는) 유효종료일자보다 늦을 수 없습니다.");
		}
	}
}
