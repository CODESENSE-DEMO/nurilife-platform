package kr.co.nurilife.dws.kp.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : KpKpiValidator.java
 * @Description : 핵심지표 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     서준호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class KpKpiValidator {

	private KpKpiValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(KpKpiVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(KpKpiVO vo) {
		List<String> errors = new ArrayList<String>();
		checkKpiNo(vo, errors);
		checkKpiNm(vo, errors);
		checkKpiGrpCd(vo, errors);
		checkFormulaCn(vo, errors);
		checkUnitCd(vo, errors);
		checkTargetVal(vo, errors);
		checkActualVal(vo, errors);
		checkWeightRate(vo, errors);
		checkBaseDt(vo, errors);
		checkHigherBetterYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 지표번호 (KPI_NO) */
	private static void checkKpiNo(KpKpiVO vo, List<String> errors) {
		String value = vo.getKpiNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("지표번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("지표번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 지표명 (KPI_NM) */
	private static void checkKpiNm(KpKpiVO vo, List<String> errors) {
		String value = vo.getKpiNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("지표명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("지표명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 지표그룹 (KPI_GRP_CD) */
	private static void checkKpiGrpCd(KpKpiVO vo, List<String> errors) {
		String value = vo.getKpiGrpCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("지표그룹 코드는 숫자 2자리입니다.");
		}
	}

	/** 산식 (FORMULA_CN) */
	private static void checkFormulaCn(KpKpiVO vo, List<String> errors) {
		String value = vo.getFormulaCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("산식 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 단위 (UNIT_CD) */
	private static void checkUnitCd(KpKpiVO vo, List<String> errors) {
		String value = vo.getUnitCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("단위 코드는 숫자 2자리입니다.");
		}
	}

	/** 목표값 (TARGET_VAL) */
	private static void checkTargetVal(KpKpiVO vo, List<String> errors) {
		String value = vo.getTargetVal();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("목표값 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("목표값 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("목표값 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 실적값 (ACTUAL_VAL) */
	private static void checkActualVal(KpKpiVO vo, List<String> errors) {
		String value = vo.getActualVal();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("실적값 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("실적값 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("실적값 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 가중치율 (WEIGHT_RATE) */
	private static void checkWeightRate(KpKpiVO vo, List<String> errors) {
		String value = vo.getWeightRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("가중치율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("가중치율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("가중치율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(KpKpiVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상향지표여부 (HIGHER_BETTER_YN) */
	private static void checkHigherBetterYn(KpKpiVO vo, List<String> errors) {
		String value = vo.getHigherBetterYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("상향지표여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(KpKpiVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(KpKpiVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(KpKpiVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
