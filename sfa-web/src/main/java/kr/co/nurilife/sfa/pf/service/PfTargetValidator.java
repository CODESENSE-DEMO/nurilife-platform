package kr.co.nurilife.sfa.pf.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PfTargetValidator.java
 * @Description : 영업목표 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     김성훈         최초생성
 * @ 2016.07.13     황보람         CSR-2016-0285 금감원 지적사항 반영
 * @ 2018.05.08     박지영         CSR-2018-0632 개인정보 마스킹 적용
 * @ 2023.05.21     임재현         CSR-2023-0261 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PfTargetValidator {

	private PfTargetValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PfTargetVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PfTargetVO vo) {
		List<String> errors = new ArrayList<String>();
		checkTargetNo(vo, errors);
		checkTargetYm(vo, errors);
		checkOrgCd(vo, errors);
		checkOrgNm(vo, errors);
		checkTargetTypeCd(vo, errors);
		checkTargetCnt(vo, errors);
		checkTargetAmt(vo, errors);
		checkResultCnt(vo, errors);
		checkResultAmt(vo, errors);
		checkBaseDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 목표번호 (TARGET_NO) */
	private static void checkTargetNo(PfTargetVO vo, List<String> errors) {
		String value = vo.getTargetNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("목표번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("목표번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 목표년월 (TARGET_YM) */
	private static void checkTargetYm(PfTargetVO vo, List<String> errors) {
		String value = vo.getTargetYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("목표년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("목표년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 조직코드 (ORG_CD) */
	private static void checkOrgCd(PfTargetVO vo, List<String> errors) {
		String value = vo.getOrgCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("조직코드 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 조직명 (ORG_NM) */
	private static void checkOrgNm(PfTargetVO vo, List<String> errors) {
		String value = vo.getOrgNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("조직명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("조직명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 목표유형 (TARGET_TYPE_CD) */
	private static void checkTargetTypeCd(PfTargetVO vo, List<String> errors) {
		String value = vo.getTargetTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("목표유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 목표건수 (TARGET_CNT) */
	private static void checkTargetCnt(PfTargetVO vo, List<String> errors) {
		String value = vo.getTargetCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("목표건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("목표건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("목표건수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 목표금액 (TARGET_AMT) */
	private static void checkTargetAmt(PfTargetVO vo, List<String> errors) {
		String value = vo.getTargetAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("목표금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("목표금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("목표금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 실적건수 (RESULT_CNT) */
	private static void checkResultCnt(PfTargetVO vo, List<String> errors) {
		String value = vo.getResultCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("실적건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("실적건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("실적건수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 실적금액 (RESULT_AMT) */
	private static void checkResultAmt(PfTargetVO vo, List<String> errors) {
		String value = vo.getResultAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("실적금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("실적금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("실적금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(PfTargetVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PfTargetVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PfTargetVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PfTargetVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
