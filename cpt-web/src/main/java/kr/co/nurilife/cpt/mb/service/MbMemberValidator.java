package kr.co.nurilife.cpt.mb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MbMemberValidator.java
 * @Description : 포털회원 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     한승우         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class MbMemberValidator {

	private MbMemberValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(MbMemberVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(MbMemberVO vo) {
		List<String> errors = new ArrayList<String>();
		checkMemberNo(vo, errors);
		checkLoginId(vo, errors);
		checkMemberNm(vo, errors);
		checkBirthDt(vo, errors);
		checkMobileNo(vo, errors);
		checkEmailAddr(vo, errors);
		checkJoinDt(vo, errors);
		checkLastLoginDt(vo, errors);
		checkPwdFailCnt(vo, errors);
		checkDormantYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(MbMemberVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 로그인ID (LOGIN_ID) */
	private static void checkLoginId(MbMemberVO vo, List<String> errors) {
		String value = vo.getLoginId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("로그인ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(MbMemberVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 생년월일 (BIRTH_DT) */
	private static void checkBirthDt(MbMemberVO vo, List<String> errors) {
		String value = vo.getBirthDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("생년월일은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("생년월일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 휴대폰번호 (MOBILE_NO) */
	private static void checkMobileNo(MbMemberVO vo, List<String> errors) {
		String value = vo.getMobileNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("휴대폰번호 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("휴대폰번호 형식이 올바르지 않습니다.");
		}
	}

	/** 이메일 (EMAIL_ADDR) */
	private static void checkEmailAddr(MbMemberVO vo, List<String> errors) {
		String value = vo.getEmailAddr();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("이메일 값이 너무 깁니다. (최대 100바이트)");
		}
		if (!ValidUtil.isEmail(value)) {
			errors.add("이메일 형식이 올바르지 않습니다.");
		}
	}

	/** 가입일자 (JOIN_DT) */
	private static void checkJoinDt(MbMemberVO vo, List<String> errors) {
		String value = vo.getJoinDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("가입일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 최종로그인일자 (LAST_LOGIN_DT) */
	private static void checkLastLoginDt(MbMemberVO vo, List<String> errors) {
		String value = vo.getLastLoginDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("최종로그인일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 비밀번호오류횟수 (PWD_FAIL_CNT) */
	private static void checkPwdFailCnt(MbMemberVO vo, List<String> errors) {
		String value = vo.getPwdFailCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("비밀번호오류횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("비밀번호오류횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 2) {
			errors.add("비밀번호오류횟수 값은 2자리를 넘을 수 없습니다.");
		}
	}

	/** 휴면여부 (DORMANT_YN) */
	private static void checkDormantYn(MbMemberVO vo, List<String> errors) {
		String value = vo.getDormantYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("휴면여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(MbMemberVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(MbMemberVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(MbMemberVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(MbMemberVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getJoinDt()) && !ValidUtil.isEmpty(vo.getLastLoginDt()) && vo.getJoinDt().compareTo(vo.getLastLoginDt()) > 0) {
			errors.add("가입일자은(는) 최종로그인일자보다 늦을 수 없습니다.");
		}
	}
}
