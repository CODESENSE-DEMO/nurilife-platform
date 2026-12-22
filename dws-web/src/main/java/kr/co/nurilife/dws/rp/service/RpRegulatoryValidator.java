package kr.co.nurilife.dws.rp.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RpRegulatoryValidator.java
 * @Description : 감독보고 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     장혜린         최초생성
 * @ 2021.05.23     한승우         CSR-2021-0197 신규 상품 대응
 * @ 2023.04.14     강민호         CSR-2023-0645 개인정보 마스킹 적용
 * @ 2023.05.27     강민호         CSR-2023-0207 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RpRegulatoryValidator {

	private RpRegulatoryValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RpRegulatoryVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RpRegulatoryVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRegReportNo(vo, errors);
		checkRegReportNm(vo, errors);
		checkAgencyCd(vo, errors);
		checkBaseYm(vo, errors);
		checkDueDt(vo, errors);
		checkSubmitDt(vo, errors);
		checkItemCnt(vo, errors);
		checkTotAmt(vo, errors);
		checkResubmitCnt(vo, errors);
		checkLateYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 제출번호 (REG_REPORT_NO) */
	private static void checkRegReportNo(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getRegReportNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("제출번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("제출번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 보고서명 (REG_REPORT_NM) */
	private static void checkRegReportNm(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getRegReportNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("보고서명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("보고서명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 감독기관 (AGENCY_CD) */
	private static void checkAgencyCd(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getAgencyCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("감독기관 코드는 숫자 2자리입니다.");
		}
	}

	/** 기준년월 (BASE_YM) */
	private static void checkBaseYm(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getBaseYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("기준년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("기준년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 제출기한일자 (DUE_DT) */
	private static void checkDueDt(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getDueDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("제출기한일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("제출기한일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 제출일자 (SUBMIT_DT) */
	private static void checkSubmitDt(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getSubmitDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("제출일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 항목수 (ITEM_CNT) */
	private static void checkItemCnt(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getItemCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("항목수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("항목수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("항목수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 합계금액 (TOT_AMT) */
	private static void checkTotAmt(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getTotAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("합계금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("합계금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("합계금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 재제출횟수 (RESUBMIT_CNT) */
	private static void checkResubmitCnt(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getResubmitCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("재제출횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("재제출횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("재제출횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 지연여부 (LATE_YN) */
	private static void checkLateYn(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getLateYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("지연여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RpRegulatoryVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RpRegulatoryVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getSubmitDt()) && !ValidUtil.isEmpty(vo.getDueDt()) && vo.getSubmitDt().compareTo(vo.getDueDt()) > 0) {
			errors.add("제출일자은(는) 제출기한일자보다 늦을 수 없습니다.");
		}
	}
}
