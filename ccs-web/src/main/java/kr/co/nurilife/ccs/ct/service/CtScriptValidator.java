package kr.co.nurilife.ccs.ct.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CtScriptValidator.java
 * @Description : 상담스크립트 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     최동욱         최초생성
 * @ 2021.02.03     최동욱         CSR-2021-0794 조회조건 추가
 * @ 2021.02.17     박지영         CSR-2021-0529 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CtScriptValidator {

	private CtScriptValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CtScriptVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CtScriptVO vo) {
		List<String> errors = new ArrayList<String>();
		checkScriptNo(vo, errors);
		checkScriptNm(vo, errors);
		checkCategoryCd(vo, errors);
		checkScriptCn(vo, errors);
		checkApplyStartDt(vo, errors);
		checkApplyEndDt(vo, errors);
		checkUseCnt(vo, errors);
		checkVersionNo(vo, errors);
		checkMandatoryYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 스크립트번호 (SCRIPT_NO) */
	private static void checkScriptNo(CtScriptVO vo, List<String> errors) {
		String value = vo.getScriptNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("스크립트번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("스크립트번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 스크립트명 (SCRIPT_NM) */
	private static void checkScriptNm(CtScriptVO vo, List<String> errors) {
		String value = vo.getScriptNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("스크립트명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("스크립트명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 분류 (CATEGORY_CD) */
	private static void checkCategoryCd(CtScriptVO vo, List<String> errors) {
		String value = vo.getCategoryCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("분류 코드는 숫자 2자리입니다.");
		}
	}

	/** 스크립트내용 (SCRIPT_CN) */
	private static void checkScriptCn(CtScriptVO vo, List<String> errors) {
		String value = vo.getScriptCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4000) {
			errors.add("스크립트내용 값이 너무 깁니다. (최대 4000바이트)");
		}
	}

	/** 적용시작일자 (APPLY_START_DT) */
	private static void checkApplyStartDt(CtScriptVO vo, List<String> errors) {
		String value = vo.getApplyStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 적용종료일자 (APPLY_END_DT) */
	private static void checkApplyEndDt(CtScriptVO vo, List<String> errors) {
		String value = vo.getApplyEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 사용횟수 (USE_CNT) */
	private static void checkUseCnt(CtScriptVO vo, List<String> errors) {
		String value = vo.getUseCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("사용횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("사용횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("사용횟수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 버전 (VERSION_NO) */
	private static void checkVersionNo(CtScriptVO vo, List<String> errors) {
		String value = vo.getVersionNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("버전 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 필수안내여부 (MANDATORY_YN) */
	private static void checkMandatoryYn(CtScriptVO vo, List<String> errors) {
		String value = vo.getMandatoryYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("필수안내여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CtScriptVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CtScriptVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CtScriptVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CtScriptVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getApplyStartDt()) && !ValidUtil.isEmpty(vo.getApplyEndDt()) && vo.getApplyStartDt().compareTo(vo.getApplyEndDt()) > 0) {
			errors.add("적용시작일자은(는) 적용종료일자보다 늦을 수 없습니다.");
		}
	}
}
