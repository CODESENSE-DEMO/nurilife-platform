package kr.co.nurilife.dws.dq.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : DqQualityRuleValidator.java
 * @Description : 품질규칙 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     권혁진         최초생성
 * @ 2018.12.02     김성훈         CSR-2018-0032 권한 체크 추가
 * @ 2020.02.03     한승우         CSR-2020-0839 페이징 오류 수정
 * @ 2024.12.06     서준호         CSR-2024-0242 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class DqQualityRuleValidator {

	private DqQualityRuleValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(DqQualityRuleVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(DqQualityRuleVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDqRuleNo(vo, errors);
		checkDqRuleNm(vo, errors);
		checkRuleTypeCd(vo, errors);
		checkTableNm(vo, errors);
		checkColumnNm(vo, errors);
		checkRuleSqlCn(vo, errors);
		checkThresholdRate(vo, errors);
		checkApplyDt(vo, errors);
		checkSeverityCd(vo, errors);
		checkAutoFixYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 규칙번호 (DQ_RULE_NO) */
	private static void checkDqRuleNo(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getDqRuleNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("규칙번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("규칙번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 규칙명 (DQ_RULE_NM) */
	private static void checkDqRuleNm(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getDqRuleNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("규칙명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("규칙명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 규칙유형 (RULE_TYPE_CD) */
	private static void checkRuleTypeCd(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getRuleTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("규칙유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 테이블명 (TABLE_NM) */
	private static void checkTableNm(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getTableNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("테이블명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 컬럼명 (COLUMN_NM) */
	private static void checkColumnNm(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getColumnNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("컬럼명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 점검조건 (RULE_SQL_CN) */
	private static void checkRuleSqlCn(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getRuleSqlCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 2000) {
			errors.add("점검조건 값이 너무 깁니다. (최대 2000바이트)");
		}
	}

	/** 허용오류율 (THRESHOLD_RATE) */
	private static void checkThresholdRate(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getThresholdRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("허용오류율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("허용오류율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("허용오류율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 적용일자 (APPLY_DT) */
	private static void checkApplyDt(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 심각도 (SEVERITY_CD) */
	private static void checkSeverityCd(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getSeverityCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("심각도 코드는 숫자 1자리입니다.");
		}
	}

	/** 자동보정여부 (AUTO_FIX_YN) */
	private static void checkAutoFixYn(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getAutoFixYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("자동보정여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(DqQualityRuleVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
