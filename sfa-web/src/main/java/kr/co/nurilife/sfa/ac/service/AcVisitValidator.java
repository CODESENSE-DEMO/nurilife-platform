package kr.co.nurilife.sfa.ac.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : AcVisitValidator.java
 * @Description : 방문활동 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     최동욱         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class AcVisitValidator {

	private AcVisitValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(AcVisitVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(AcVisitVO vo) {
		List<String> errors = new ArrayList<String>();
		checkVisitNo(vo, errors);
		checkAgentCd(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkVisitDt(vo, errors);
		checkVisitTm(vo, errors);
		checkVisitPurposeCd(vo, errors);
		checkPlaceNm(vo, errors);
		checkDurationMi(vo, errors);
		checkNextVisitDt(vo, errors);
		checkResultCd(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 방문번호 (VISIT_NO) */
	private static void checkVisitNo(AcVisitVO vo, List<String> errors) {
		String value = vo.getVisitNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("방문번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("방문번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(AcVisitVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(AcVisitVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(AcVisitVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 방문일자 (VISIT_DT) */
	private static void checkVisitDt(AcVisitVO vo, List<String> errors) {
		String value = vo.getVisitDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("방문일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("방문일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 방문시각 (VISIT_TM) */
	private static void checkVisitTm(AcVisitVO vo, List<String> errors) {
		String value = vo.getVisitTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("방문시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("방문시각 시각이 올바르지 않습니다.");
		}
	}

	/** 방문목적 (VISIT_PURPOSE_CD) */
	private static void checkVisitPurposeCd(AcVisitVO vo, List<String> errors) {
		String value = vo.getVisitPurposeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("방문목적 코드는 숫자 2자리입니다.");
		}
	}

	/** 방문장소명 (PLACE_NM) */
	private static void checkPlaceNm(AcVisitVO vo, List<String> errors) {
		String value = vo.getPlaceNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("방문장소명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 소요시간분 (DURATION_MI) */
	private static void checkDurationMi(AcVisitVO vo, List<String> errors) {
		String value = vo.getDurationMi();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("소요시간분 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("소요시간분 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("소요시간분 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 차회방문일자 (NEXT_VISIT_DT) */
	private static void checkNextVisitDt(AcVisitVO vo, List<String> errors) {
		String value = vo.getNextVisitDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("차회방문일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 활동결과 (RESULT_CD) */
	private static void checkResultCd(AcVisitVO vo, List<String> errors) {
		String value = vo.getResultCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("활동결과 코드는 숫자 2자리입니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(AcVisitVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(AcVisitVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(AcVisitVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(AcVisitVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getVisitDt()) && !ValidUtil.isEmpty(vo.getNextVisitDt()) && vo.getVisitDt().compareTo(vo.getNextVisitDt()) > 0) {
			errors.add("방문일자은(는) 차회방문일자보다 늦을 수 없습니다.");
		}
	}
}
