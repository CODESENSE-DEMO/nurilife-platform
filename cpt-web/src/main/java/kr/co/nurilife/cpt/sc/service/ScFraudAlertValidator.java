package kr.co.nurilife.cpt.sc.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ScFraudAlertValidator.java
 * @Description : 이상거래탐지 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     윤태식         최초생성
 * @ 2023.12.14     권혁진         CSR-2023-0776 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ScFraudAlertValidator {

	private ScFraudAlertValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ScFraudAlertVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ScFraudAlertVO vo) {
		List<String> errors = new ArrayList<String>();
		checkAlertNo(vo, errors);
		checkMemberNo(vo, errors);
		checkMemberNm(vo, errors);
		checkDetectDt(vo, errors);
		checkRuleCd(vo, errors);
		checkRiskScore(vo, errors);
		checkTranAmt(vo, errors);
		checkAccessIp(vo, errors);
		checkBlockYn(vo, errors);
		checkReleaseDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 탐지번호 (ALERT_NO) */
	private static void checkAlertNo(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getAlertNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("탐지번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("탐지번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 탐지일자 (DETECT_DT) */
	private static void checkDetectDt(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getDetectDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("탐지일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("탐지일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 탐지규칙 (RULE_CD) */
	private static void checkRuleCd(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getRuleCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("탐지규칙 코드는 숫자 2자리입니다.");
		}
	}

	/** 위험점수 (RISK_SCORE) */
	private static void checkRiskScore(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getRiskScore();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("위험점수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("위험점수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("위험점수 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 거래금액 (TRAN_AMT) */
	private static void checkTranAmt(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getTranAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("거래금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("거래금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("거래금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 접속IP (ACCESS_IP) */
	private static void checkAccessIp(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getAccessIp();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 40) {
			errors.add("접속IP 값이 너무 깁니다. (최대 40바이트)");
		}
	}

	/** 차단여부 (BLOCK_YN) */
	private static void checkBlockYn(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getBlockYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("차단여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 해제일자 (RELEASE_DT) */
	private static void checkReleaseDt(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getReleaseDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("해제일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ScFraudAlertVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(ScFraudAlertVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getDetectDt()) && !ValidUtil.isEmpty(vo.getReleaseDt()) && vo.getDetectDt().compareTo(vo.getReleaseDt()) > 0) {
			errors.add("탐지일자은(는) 해제일자보다 늦을 수 없습니다.");
		}
	}
}
