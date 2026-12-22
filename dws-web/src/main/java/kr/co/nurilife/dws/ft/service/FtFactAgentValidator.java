package kr.co.nurilife.dws.ft.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FtFactAgentValidator.java
 * @Description : 설계사실적팩트 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     서준호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class FtFactAgentValidator {

	private FtFactAgentValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(FtFactAgentVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(FtFactAgentVO vo) {
		List<String> errors = new ArrayList<String>();
		checkFactAgentNo(vo, errors);
		checkBaseDt(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkOrgKey(vo, errors);
		checkNewContCnt(vo, errors);
		checkPremAmt(vo, errors);
		checkCommAmt(vo, errors);
		checkPersistRate(vo, errors);
		checkActiveYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 팩트번호 (FACT_AGENT_NO) */
	private static void checkFactAgentNo(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getFactAgentNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("팩트번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("팩트번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 조직키 (ORG_KEY) */
	private static void checkOrgKey(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getOrgKey();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("조직키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 신계약건수 (NEW_CONT_CNT) */
	private static void checkNewContCnt(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getNewContCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("신계약건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("신계약건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("신계약건수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 월초보험료금액 (PREM_AMT) */
	private static void checkPremAmt(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("월초보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("월초보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("월초보험료금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 수수료금액 (COMM_AMT) */
	private static void checkCommAmt(FtFactAgentVO vo, List<String> errors) {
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
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("수수료금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 유지율 (PERSIST_RATE) */
	private static void checkPersistRate(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getPersistRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유지율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유지율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("유지율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 가동여부 (ACTIVE_YN) */
	private static void checkActiveYn(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getActiveYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("가동여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(FtFactAgentVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
