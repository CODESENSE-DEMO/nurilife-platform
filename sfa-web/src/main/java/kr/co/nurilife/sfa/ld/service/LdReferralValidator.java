package kr.co.nurilife.sfa.ld.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : LdReferralValidator.java
 * @Description : 소개 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     조은비         최초생성
 * @ 2016.06.19     최동욱         CSR-2016-0721 불필요 로그 정리
 * @ 2022.02.23     정수진         CSR-2022-0581 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class LdReferralValidator {

	private LdReferralValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(LdReferralVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(LdReferralVO vo) {
		List<String> errors = new ArrayList<String>();
		checkReferNo(vo, errors);
		checkReferrerNo(vo, errors);
		checkReferrerNm(vo, errors);
		checkTargetNm(vo, errors);
		checkTargetMobileNo(vo, errors);
		checkReferDt(vo, errors);
		checkRelCd(vo, errors);
		checkRewardAmt(vo, errors);
		checkContractYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 소개번호 (REFER_NO) */
	private static void checkReferNo(LdReferralVO vo, List<String> errors) {
		String value = vo.getReferNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("소개번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("소개번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 소개자고객번호 (REFERRER_NO) */
	private static void checkReferrerNo(LdReferralVO vo, List<String> errors) {
		String value = vo.getReferrerNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("소개자고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 소개자명 (REFERRER_NM) */
	private static void checkReferrerNm(LdReferralVO vo, List<String> errors) {
		String value = vo.getReferrerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("소개자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("소개자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 피소개자명 (TARGET_NM) */
	private static void checkTargetNm(LdReferralVO vo, List<String> errors) {
		String value = vo.getTargetNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("피소개자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 피소개자휴대폰 (TARGET_MOBILE_NO) */
	private static void checkTargetMobileNo(LdReferralVO vo, List<String> errors) {
		String value = vo.getTargetMobileNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("피소개자휴대폰 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("피소개자휴대폰 형식이 올바르지 않습니다.");
		}
	}

	/** 소개일자 (REFER_DT) */
	private static void checkReferDt(LdReferralVO vo, List<String> errors) {
		String value = vo.getReferDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("소개일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("소개일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 관계 (REL_CD) */
	private static void checkRelCd(LdReferralVO vo, List<String> errors) {
		String value = vo.getRelCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("관계 코드는 숫자 2자리입니다.");
		}
	}

	/** 사례금액 (REWARD_AMT) */
	private static void checkRewardAmt(LdReferralVO vo, List<String> errors) {
		String value = vo.getRewardAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("사례금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("사례금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("사례금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 체결여부 (CONTRACT_YN) */
	private static void checkContractYn(LdReferralVO vo, List<String> errors) {
		String value = vo.getContractYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("체결여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(LdReferralVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(LdReferralVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(LdReferralVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
