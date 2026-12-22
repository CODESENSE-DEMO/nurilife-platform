package kr.co.nurilife.sfa.rm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RmRecruitValidator.java
 * @Description : 위촉 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     박지영         최초생성
 * @ 2018.09.04     권혁진         CSR-2018-0750 검색조건 기본값 변경
 * @ 2022.06.08     신미경         CSR-2022-0020 검색조건 기본값 변경
 * @ 2023.01.23     신미경         CSR-2023-0746 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RmRecruitValidator {

	private RmRecruitValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RmRecruitVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RmRecruitVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRecruitNo(vo, errors);
		checkAgentNm(vo, errors);
		checkMobileNo(vo, errors);
		checkOrgCd(vo, errors);
		checkRecruiterCd(vo, errors);
		checkApplyDt(vo, errors);
		checkRecruitDt(vo, errors);
		checkCareerTypeCd(vo, errors);
		checkSettleAmt(vo, errors);
		checkGuaranteeAmt(vo, errors);
		checkCrossSellYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 위촉번호 (RECRUIT_NO) */
	private static void checkRecruitNo(RmRecruitVO vo, List<String> errors) {
		String value = vo.getRecruitNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("위촉번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("위촉번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(RmRecruitVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 휴대폰번호 (MOBILE_NO) */
	private static void checkMobileNo(RmRecruitVO vo, List<String> errors) {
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

	/** 소속조직 (ORG_CD) */
	private static void checkOrgCd(RmRecruitVO vo, List<String> errors) {
		String value = vo.getOrgCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("소속조직 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 유치자코드 (RECRUITER_CD) */
	private static void checkRecruiterCd(RmRecruitVO vo, List<String> errors) {
		String value = vo.getRecruiterCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("유치자코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 신청일자 (APPLY_DT) */
	private static void checkApplyDt(RmRecruitVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 위촉일자 (RECRUIT_DT) */
	private static void checkRecruitDt(RmRecruitVO vo, List<String> errors) {
		String value = vo.getRecruitDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("위촉일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 경력구분 (CAREER_TYPE_CD) */
	private static void checkCareerTypeCd(RmRecruitVO vo, List<String> errors) {
		String value = vo.getCareerTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("경력구분 코드는 숫자 2자리입니다.");
		}
	}

	/** 정착지원금액 (SETTLE_AMT) */
	private static void checkSettleAmt(RmRecruitVO vo, List<String> errors) {
		String value = vo.getSettleAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("정착지원금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("정착지원금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("정착지원금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 보증금액 (GUARANTEE_AMT) */
	private static void checkGuaranteeAmt(RmRecruitVO vo, List<String> errors) {
		String value = vo.getGuaranteeAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("보증금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("보증금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("보증금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 교차모집여부 (CROSS_SELL_YN) */
	private static void checkCrossSellYn(RmRecruitVO vo, List<String> errors) {
		String value = vo.getCrossSellYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("교차모집여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RmRecruitVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RmRecruitVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RmRecruitVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RmRecruitVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getApplyDt()) && !ValidUtil.isEmpty(vo.getRecruitDt()) && vo.getApplyDt().compareTo(vo.getRecruitDt()) > 0) {
			errors.add("신청일자은(는) 위촉일자보다 늦을 수 없습니다.");
		}
	}
}
