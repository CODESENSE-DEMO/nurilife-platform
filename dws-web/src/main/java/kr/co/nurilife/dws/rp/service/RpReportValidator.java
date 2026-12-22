package kr.co.nurilife.dws.rp.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RpReportValidator.java
 * @Description : 정형보고서 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     권혁진         최초생성
 * @ 2020.11.12     임재현         CSR-2020-0573 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RpReportValidator {

	private RpReportValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RpReportVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RpReportVO vo) {
		List<String> errors = new ArrayList<String>();
		checkReportNo(vo, errors);
		checkReportNm(vo, errors);
		checkReportTypeCd(vo, errors);
		checkOwnerDeptCd(vo, errors);
		checkCycleCd(vo, errors);
		checkPublishDt(vo, errors);
		checkPageCnt(vo, errors);
		checkViewCnt(vo, errors);
		checkTemplatePathNm(vo, errors);
		checkSecurityYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 보고서번호 (REPORT_NO) */
	private static void checkReportNo(RpReportVO vo, List<String> errors) {
		String value = vo.getReportNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("보고서번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("보고서번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 보고서명 (REPORT_NM) */
	private static void checkReportNm(RpReportVO vo, List<String> errors) {
		String value = vo.getReportNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("보고서명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("보고서명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 보고서유형 (REPORT_TYPE_CD) */
	private static void checkReportTypeCd(RpReportVO vo, List<String> errors) {
		String value = vo.getReportTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("보고서유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 주관부서 (OWNER_DEPT_CD) */
	private static void checkOwnerDeptCd(RpReportVO vo, List<String> errors) {
		String value = vo.getOwnerDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("주관부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 발행주기 (CYCLE_CD) */
	private static void checkCycleCd(RpReportVO vo, List<String> errors) {
		String value = vo.getCycleCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("발행주기 코드는 숫자 2자리입니다.");
		}
	}

	/** 발행일자 (PUBLISH_DT) */
	private static void checkPublishDt(RpReportVO vo, List<String> errors) {
		String value = vo.getPublishDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발행일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발행일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 페이지수 (PAGE_CNT) */
	private static void checkPageCnt(RpReportVO vo, List<String> errors) {
		String value = vo.getPageCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("페이지수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("페이지수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("페이지수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 조회수 (VIEW_CNT) */
	private static void checkViewCnt(RpReportVO vo, List<String> errors) {
		String value = vo.getViewCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("조회수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("조회수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("조회수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 서식경로명 (TEMPLATE_PATH_NM) */
	private static void checkTemplatePathNm(RpReportVO vo, List<String> errors) {
		String value = vo.getTemplatePathNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("서식경로명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 대외비여부 (SECURITY_YN) */
	private static void checkSecurityYn(RpReportVO vo, List<String> errors) {
		String value = vo.getSecurityYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("대외비여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RpReportVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RpReportVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RpReportVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
