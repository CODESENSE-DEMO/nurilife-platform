package kr.co.nurilife.cpt.my.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MyCertIssueValidator.java
 * @Description : 증명서발급 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     강민호         최초생성
 * @ 2019.04.02     임재현         CSR-2019-0768 차세대 전환 대응
 * @ 2020.07.28     정수진         CSR-2020-0065 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class MyCertIssueValidator {

	private MyCertIssueValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(MyCertIssueVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(MyCertIssueVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCertNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNm(vo, errors);
		checkCertTypeCd(vo, errors);
		checkIssueDt(vo, errors);
		checkIssueCnt(vo, errors);
		checkExpireDt(vo, errors);
		checkSubmitOrgNm(vo, errors);
		checkEnglishYn(vo, errors);
		checkFeeAmt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 발급번호 (CERT_NO) */
	private static void checkCertNo(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getCertNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발급번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("발급번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 증명서종류 (CERT_TYPE_CD) */
	private static void checkCertTypeCd(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getCertTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("증명서종류 코드는 숫자 2자리입니다.");
		}
	}

	/** 발급일자 (ISSUE_DT) */
	private static void checkIssueDt(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getIssueDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발급일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발급일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 발급부수 (ISSUE_CNT) */
	private static void checkIssueCnt(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getIssueCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("발급부수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("발급부수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("발급부수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 유효기한일자 (EXPIRE_DT) */
	private static void checkExpireDt(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("유효기한일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 제출처명 (SUBMIT_ORG_NM) */
	private static void checkSubmitOrgNm(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getSubmitOrgNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("제출처명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 영문여부 (ENGLISH_YN) */
	private static void checkEnglishYn(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getEnglishYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("영문여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 수수료금액 (FEE_AMT) */
	private static void checkFeeAmt(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getFeeAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("수수료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("수수료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("수수료금액 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(MyCertIssueVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(MyCertIssueVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getIssueDt()) && !ValidUtil.isEmpty(vo.getExpireDt()) && vo.getIssueDt().compareTo(vo.getExpireDt()) > 0) {
			errors.add("발급일자은(는) 유효기한일자보다 늦을 수 없습니다.");
		}
	}
}
