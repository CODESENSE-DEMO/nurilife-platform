package kr.co.nurilife.dws.kp.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : KpRiskIndexValidator.java
 * @Description : 리스크지표 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     이정민         최초생성
 * @ 2019.02.05     강민호         CSR-2019-0871 정렬순서 변경
 * @ 2020.07.27     박지영         CSR-2020-0891 조회조건 추가
 * @ 2021.10.21     이정민         CSR-2021-0711 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class KpRiskIndexValidator {

	private KpRiskIndexValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(KpRiskIndexVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(KpRiskIndexVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRiskNo(vo, errors);
		checkRiskNm(vo, errors);
		checkRiskTypeCd(vo, errors);
		checkBaseDt(vo, errors);
		checkExposureAmt(vo, errors);
		checkRiskAmt(vo, errors);
		checkLimitAmt(vo, errors);
		checkUsageRate(vo, errors);
		checkConfidenceRate(vo, errors);
		checkBreachYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 리스크번호 (RISK_NO) */
	private static void checkRiskNo(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getRiskNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("리스크번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("리스크번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 리스크명 (RISK_NM) */
	private static void checkRiskNm(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getRiskNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("리스크명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("리스크명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 리스크유형 (RISK_TYPE_CD) */
	private static void checkRiskTypeCd(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getRiskTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("리스크유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 익스포저금액 (EXPOSURE_AMT) */
	private static void checkExposureAmt(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getExposureAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("익스포저금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("익스포저금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("익스포저금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 요구자본금액 (RISK_AMT) */
	private static void checkRiskAmt(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getRiskAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("요구자본금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("요구자본금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("요구자본금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 한도금액 (LIMIT_AMT) */
	private static void checkLimitAmt(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getLimitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("한도금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("한도금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("한도금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 한도소진율 (USAGE_RATE) */
	private static void checkUsageRate(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getUsageRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("한도소진율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("한도소진율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("한도소진율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 신뢰수준율 (CONFIDENCE_RATE) */
	private static void checkConfidenceRate(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getConfidenceRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("신뢰수준율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("신뢰수준율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("신뢰수준율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 한도초과여부 (BREACH_YN) */
	private static void checkBreachYn(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getBreachYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("한도초과여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(KpRiskIndexVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(KpRiskIndexVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getRiskAmt()).compareTo(AmtUtil.toDec(vo.getExposureAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (요구자본금액 ≤ 익스포저금액)");
		}
		if (AmtUtil.toDec(vo.getUsageRate()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getExposureAmt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getLimitAmt()), 3)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (한도소진율 = 익스포저금액 * 100 / 한도금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(KpRiskIndexVO vo) {
		// 한도소진율 = 익스포저금액 * 100 / 한도금액
		vo.setUsageRate(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getExposureAmt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getLimitAmt()), 3)));
	}
}
