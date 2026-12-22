package kr.co.nurilife.sfa.cm.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CmCampaignValidator.java
 * @Description : 캠페인 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     이정민         최초생성
 * @ 2017.02.05     한승우         CSR-2017-0600 운영 오류 수정
 * @ 2018.04.15     오지은         CSR-2018-0650 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CmCampaignValidator {

	private CmCampaignValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CmCampaignVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CmCampaignVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCampNo(vo, errors);
		checkCampNm(vo, errors);
		checkCampTypeCd(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkTargetCnt(vo, errors);
		checkBudgetAmt(vo, errors);
		checkUsedAmt(vo, errors);
		checkGoalRate(vo, errors);
		checkOwnerDeptCd(vo, errors);
		checkContactLimitCnt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 캠페인번호 (CAMP_NO) */
	private static void checkCampNo(CmCampaignVO vo, List<String> errors) {
		String value = vo.getCampNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("캠페인번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("캠페인번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 캠페인명 (CAMP_NM) */
	private static void checkCampNm(CmCampaignVO vo, List<String> errors) {
		String value = vo.getCampNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("캠페인명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("캠페인명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 캠페인유형 (CAMP_TYPE_CD) */
	private static void checkCampTypeCd(CmCampaignVO vo, List<String> errors) {
		String value = vo.getCampTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("캠페인유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 시작일자 (START_DT) */
	private static void checkStartDt(CmCampaignVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 종료일자 (END_DT) */
	private static void checkEndDt(CmCampaignVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 대상건수 (TARGET_CNT) */
	private static void checkTargetCnt(CmCampaignVO vo, List<String> errors) {
		String value = vo.getTargetCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대상건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대상건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("대상건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 예산금액 (BUDGET_AMT) */
	private static void checkBudgetAmt(CmCampaignVO vo, List<String> errors) {
		String value = vo.getBudgetAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("예산금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("예산금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("예산금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 집행금액 (USED_AMT) */
	private static void checkUsedAmt(CmCampaignVO vo, List<String> errors) {
		String value = vo.getUsedAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("집행금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("집행금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("집행금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 목표달성률 (GOAL_RATE) */
	private static void checkGoalRate(CmCampaignVO vo, List<String> errors) {
		String value = vo.getGoalRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("목표달성률 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("목표달성률 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("목표달성률 값이 허용 범위를 넘습니다.");
		}
	}

	/** 주관부서 (OWNER_DEPT_CD) */
	private static void checkOwnerDeptCd(CmCampaignVO vo, List<String> errors) {
		String value = vo.getOwnerDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("주관부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 접촉제한횟수 (CONTACT_LIMIT_CNT) */
	private static void checkContactLimitCnt(CmCampaignVO vo, List<String> errors) {
		String value = vo.getContactLimitCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("접촉제한횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("접촉제한횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("접촉제한횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CmCampaignVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CmCampaignVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CmCampaignVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CmCampaignVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("시작일자은(는) 종료일자보다 늦을 수 없습니다.");
		}
		if (AmtUtil.toDec(vo.getUsedAmt()).compareTo(AmtUtil.toDec(vo.getBudgetAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (집행금액 ≤ 예산금액)");
		}
	}
}
