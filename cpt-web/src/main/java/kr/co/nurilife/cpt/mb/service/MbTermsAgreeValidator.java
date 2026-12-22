package kr.co.nurilife.cpt.mb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MbTermsAgreeValidator.java
 * @Description : 약관동의 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     정수진         최초생성
 * @ 2019.06.21     박지영         CSR-2019-0230 컬럼 추가에 따른 수정
 * @ 2021.01.27     임재현         CSR-2021-0295 컬럼 추가에 따른 수정
 * @ 2023.10.24     신미경         CSR-2023-0323 검색조건 기본값 변경
 * @ 2024.12.19     장혜린         CSR-2024-0420 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class MbTermsAgreeValidator {

	private MbTermsAgreeValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(MbTermsAgreeVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(MbTermsAgreeVO vo) {
		List<String> errors = new ArrayList<String>();
		checkAgreeNo(vo, errors);
		checkMemberNo(vo, errors);
		checkMemberNm(vo, errors);
		checkTermsCd(vo, errors);
		checkTermsVer(vo, errors);
		checkAgreeDt(vo, errors);
		checkExpireDt(vo, errors);
		checkRequiredYn(vo, errors);
		checkAgreeYn(vo, errors);
		checkChannelCd(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 동의번호 (AGREE_NO) */
	private static void checkAgreeNo(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getAgreeNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("동의번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("동의번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 약관코드 (TERMS_CD) */
	private static void checkTermsCd(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getTermsCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("약관코드 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 약관버전 (TERMS_VER) */
	private static void checkTermsVer(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getTermsVer();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("약관버전 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 동의일자 (AGREE_DT) */
	private static void checkAgreeDt(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getAgreeDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("동의일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("동의일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 만료일자 (EXPIRE_DT) */
	private static void checkExpireDt(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("만료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 필수여부 (REQUIRED_YN) */
	private static void checkRequiredYn(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getRequiredYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("필수여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 동의여부 (AGREE_YN) */
	private static void checkAgreeYn(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getAgreeYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("동의여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 동의채널 (CHANNEL_CD) */
	private static void checkChannelCd(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getChannelCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("동의채널 코드는 숫자 2자리입니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(MbTermsAgreeVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(MbTermsAgreeVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getAgreeDt()) && !ValidUtil.isEmpty(vo.getExpireDt()) && vo.getAgreeDt().compareTo(vo.getExpireDt()) > 0) {
			errors.add("동의일자은(는) 만료일자보다 늦을 수 없습니다.");
		}
	}
}
