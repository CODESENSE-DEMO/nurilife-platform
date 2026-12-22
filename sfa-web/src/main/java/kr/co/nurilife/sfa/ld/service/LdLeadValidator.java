package kr.co.nurilife.sfa.ld.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : LdLeadValidator.java
 * @Description : 가망고객 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     장혜린         최초생성
 * @ 2019.07.03     한승우         CSR-2019-0385 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class LdLeadValidator {

	private LdLeadValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(LdLeadVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(LdLeadVO vo) {
		List<String> errors = new ArrayList<String>();
		checkLeadNo(vo, errors);
		checkLeadNm(vo, errors);
		checkMobileNo(vo, errors);
		checkBirthDt(vo, errors);
		checkSexCd(vo, errors);
		checkSourceCd(vo, errors);
		checkInterestProdCd(vo, errors);
		checkExpectPremAmt(vo, errors);
		checkAgentCd(vo, errors);
		checkAgreeYn(vo, errors);
		checkAgreeExpireDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 가망고객번호 (LEAD_NO) */
	private static void checkLeadNo(LdLeadVO vo, List<String> errors) {
		String value = vo.getLeadNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("가망고객번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("가망고객번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 가망고객명 (LEAD_NM) */
	private static void checkLeadNm(LdLeadVO vo, List<String> errors) {
		String value = vo.getLeadNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("가망고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("가망고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 휴대폰번호 (MOBILE_NO) */
	private static void checkMobileNo(LdLeadVO vo, List<String> errors) {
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

	/** 생년월일 (BIRTH_DT) */
	private static void checkBirthDt(LdLeadVO vo, List<String> errors) {
		String value = vo.getBirthDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("생년월일은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("생년월일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 성별 (SEX_CD) */
	private static void checkSexCd(LdLeadVO vo, List<String> errors) {
		String value = vo.getSexCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("성별 코드는 숫자 1자리입니다.");
		}
	}

	/** 유입경로 (SOURCE_CD) */
	private static void checkSourceCd(LdLeadVO vo, List<String> errors) {
		String value = vo.getSourceCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("유입경로 코드는 숫자 2자리입니다.");
		}
	}

	/** 관심상품 (INTEREST_PROD_CD) */
	private static void checkInterestProdCd(LdLeadVO vo, List<String> errors) {
		String value = vo.getInterestProdCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 5) {
			errors.add("관심상품 값이 너무 깁니다. (최대 5바이트)");
		}
	}

	/** 예상보험료금액 (EXPECT_PREM_AMT) */
	private static void checkExpectPremAmt(LdLeadVO vo, List<String> errors) {
		String value = vo.getExpectPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("예상보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("예상보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("예상보험료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 담당설계사 (AGENT_CD) */
	private static void checkAgentCd(LdLeadVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("담당설계사 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 마케팅동의여부 (AGREE_YN) */
	private static void checkAgreeYn(LdLeadVO vo, List<String> errors) {
		String value = vo.getAgreeYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("마케팅동의여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 동의만료일자 (AGREE_EXPIRE_DT) */
	private static void checkAgreeExpireDt(LdLeadVO vo, List<String> errors) {
		String value = vo.getAgreeExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("동의만료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(LdLeadVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(LdLeadVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(LdLeadVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
