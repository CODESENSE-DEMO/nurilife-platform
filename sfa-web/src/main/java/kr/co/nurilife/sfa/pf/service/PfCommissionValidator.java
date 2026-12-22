package kr.co.nurilife.sfa.pf.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PfCommissionValidator.java
 * @Description : 모집수수료 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     정수진         최초생성
 * @ 2020.11.24     강민호         CSR-2020-0525 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PfCommissionValidator {

	private PfCommissionValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PfCommissionVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PfCommissionVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCommNo(vo, errors);
		checkCommYm(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkContNo(vo, errors);
		checkCommTypeCd(vo, errors);
		checkBasePremAmt(vo, errors);
		checkCommRate(vo, errors);
		checkCommAmt(vo, errors);
		checkPayDt(vo, errors);
		checkClawbackYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 수수료번호 (COMM_NO) */
	private static void checkCommNo(PfCommissionVO vo, List<String> errors) {
		String value = vo.getCommNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("수수료번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("수수료번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 지급년월 (COMM_YM) */
	private static void checkCommYm(PfCommissionVO vo, List<String> errors) {
		String value = vo.getCommYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("지급년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("지급년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(PfCommissionVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(PfCommissionVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(PfCommissionVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 수수료유형 (COMM_TYPE_CD) */
	private static void checkCommTypeCd(PfCommissionVO vo, List<String> errors) {
		String value = vo.getCommTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("수수료유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 기준보험료금액 (BASE_PREM_AMT) */
	private static void checkBasePremAmt(PfCommissionVO vo, List<String> errors) {
		String value = vo.getBasePremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("기준보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("기준보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("기준보험료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 지급률 (COMM_RATE) */
	private static void checkCommRate(PfCommissionVO vo, List<String> errors) {
		String value = vo.getCommRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지급률 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지급률 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("지급률 값이 허용 범위를 넘습니다.");
		}
	}

	/** 수수료금액 (COMM_AMT) */
	private static void checkCommAmt(PfCommissionVO vo, List<String> errors) {
		String value = vo.getCommAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("수수료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("수수료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("수수료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 지급일자 (PAY_DT) */
	private static void checkPayDt(PfCommissionVO vo, List<String> errors) {
		String value = vo.getPayDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("지급일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("지급일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 환수대상여부 (CLAWBACK_YN) */
	private static void checkClawbackYn(PfCommissionVO vo, List<String> errors) {
		String value = vo.getClawbackYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("환수대상여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PfCommissionVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PfCommissionVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PfCommissionVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(PfCommissionVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getCommAmt()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getBasePremAmt()).multiply(AmtUtil.toDec(vo.getCommRate())), new BigDecimal("100"), 0)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (수수료금액 = 기준보험료금액 * 지급률 / 100)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(PfCommissionVO vo) {
		// 수수료금액 = 기준보험료금액 * 지급률 / 100
		vo.setCommAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getBasePremAmt()).multiply(AmtUtil.toDec(vo.getCommRate())), new BigDecimal("100"), 0)));
	}
}
