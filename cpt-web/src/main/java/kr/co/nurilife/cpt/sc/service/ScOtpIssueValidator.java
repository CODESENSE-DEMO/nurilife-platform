package kr.co.nurilife.cpt.sc.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ScOtpIssueValidator.java
 * @Description : 인증번호발급 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     윤태식         최초생성
 * @ 2022.01.24     권혁진         CSR-2022-0528 화면 항목 변경
 * @ 2022.03.20     권혁진         CSR-2022-0072 차세대 전환 대응
 * @ 2022.03.24     황보람         CSR-2022-0080 신규 상품 대응
 * @ 2023.04.12     오지은         CSR-2023-0211 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ScOtpIssueValidator {

	private ScOtpIssueValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ScOtpIssueVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ScOtpIssueVO vo) {
		List<String> errors = new ArrayList<String>();
		checkOtpNo(vo, errors);
		checkMemberNo(vo, errors);
		checkMemberNm(vo, errors);
		checkMobileNo(vo, errors);
		checkPurposeCd(vo, errors);
		checkIssueDt(vo, errors);
		checkExpireSec(vo, errors);
		checkTryCnt(vo, errors);
		checkVerifyYn(vo, errors);
		checkOtpHash(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 발급번호 (OTP_NO) */
	private static void checkOtpNo(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getOtpNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발급번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("발급번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 수신번호 (MOBILE_NO) */
	private static void checkMobileNo(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getMobileNo();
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

	/** 사용목적 (PURPOSE_CD) */
	private static void checkPurposeCd(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getPurposeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("사용목적 코드는 숫자 2자리입니다.");
		}
	}

	/** 발급일자 (ISSUE_DT) */
	private static void checkIssueDt(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getIssueDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발급일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발급일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 유효초 (EXPIRE_SEC) */
	private static void checkExpireSec(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getExpireSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유효초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유효초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("유효초 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 입력횟수 (TRY_CNT) */
	private static void checkTryCnt(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getTryCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("입력횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("입력횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 2) {
			errors.add("입력횟수 값은 2자리를 넘을 수 없습니다.");
		}
	}

	/** 인증완료여부 (VERIFY_YN) */
	private static void checkVerifyYn(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getVerifyYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("인증완료여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 인증번호해시 (OTP_HASH) */
	private static void checkOtpHash(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getOtpHash();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 64) {
			errors.add("인증번호해시 값이 너무 깁니다. (최대 64바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ScOtpIssueVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
