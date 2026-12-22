package kr.co.nurilife.fis.gl.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : GlClosingValidator.java
 * @Description : 결산작업 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     임재현         최초생성
 * @ 2021.12.17     강민호         CSR-2021-0037 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GlClosingValidator {

	private GlClosingValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(GlClosingVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(GlClosingVO vo) {
		List<String> errors = new ArrayList<String>();
		checkClosingNo(vo, errors);
		checkClosingYm(vo, errors);
		checkClosingTypeCd(vo, errors);
		checkClosingNm(vo, errors);
		checkWorkOrdr(vo, errors);
		checkPlanDt(vo, errors);
		checkFinishDt(vo, errors);
		checkTargetCnt(vo, errors);
		checkProfitAmt(vo, errors);
		checkForceYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 결산번호 (CLOSING_NO) */
	private static void checkClosingNo(GlClosingVO vo, List<String> errors) {
		String value = vo.getClosingNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("결산번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("결산번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 결산년월 (CLOSING_YM) */
	private static void checkClosingYm(GlClosingVO vo, List<String> errors) {
		String value = vo.getClosingYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("결산년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("결산년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 결산구분 (CLOSING_TYPE_CD) */
	private static void checkClosingTypeCd(GlClosingVO vo, List<String> errors) {
		String value = vo.getClosingTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("결산구분 코드는 숫자 2자리입니다.");
		}
	}

	/** 결산작업명 (CLOSING_NM) */
	private static void checkClosingNm(GlClosingVO vo, List<String> errors) {
		String value = vo.getClosingNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("결산작업명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("결산작업명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 작업순서 (WORK_ORDR) */
	private static void checkWorkOrdr(GlClosingVO vo, List<String> errors) {
		String value = vo.getWorkOrdr();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("작업순서 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("작업순서 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("작업순서 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 예정일자 (PLAN_DT) */
	private static void checkPlanDt(GlClosingVO vo, List<String> errors) {
		String value = vo.getPlanDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예정일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("예정일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 완료일자 (FINISH_DT) */
	private static void checkFinishDt(GlClosingVO vo, List<String> errors) {
		String value = vo.getFinishDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("완료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 대상건수 (TARGET_CNT) */
	private static void checkTargetCnt(GlClosingVO vo, List<String> errors) {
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

	/** 당기손익금액 (PROFIT_AMT) */
	private static void checkProfitAmt(GlClosingVO vo, List<String> errors) {
		String value = vo.getProfitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("당기손익금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("당기손익금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 강제마감여부 (FORCE_YN) */
	private static void checkForceYn(GlClosingVO vo, List<String> errors) {
		String value = vo.getForceYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("강제마감여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(GlClosingVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(GlClosingVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(GlClosingVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(GlClosingVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getPlanDt()) && !ValidUtil.isEmpty(vo.getFinishDt()) && vo.getPlanDt().compareTo(vo.getFinishDt()) > 0) {
			errors.add("예정일자은(는) 완료일자보다 늦을 수 없습니다.");
		}
	}
}
