package kr.co.nurilife.fis.gl.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : GlSlipValidator.java
 * @Description : 회계전표 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     박지영         최초생성
 * @ 2014.01.15     오지은         CSR-2014-0111 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GlSlipValidator {

	private GlSlipValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(GlSlipVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(GlSlipVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSlipNo(vo, errors);
		checkSlipDt(vo, errors);
		checkSlipTypeCd(vo, errors);
		checkAcctUnitCd(vo, errors);
		checkDeptCd(vo, errors);
		checkSlipNm(vo, errors);
		checkDebitAmt(vo, errors);
		checkCreditAmt(vo, errors);
		checkCurrCd(vo, errors);
		checkExchRate(vo, errors);
		checkRevSlipYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 전표번호 (SLIP_NO) */
	private static void checkSlipNo(GlSlipVO vo, List<String> errors) {
		String value = vo.getSlipNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("전표번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("전표번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 전표일자 (SLIP_DT) */
	private static void checkSlipDt(GlSlipVO vo, List<String> errors) {
		String value = vo.getSlipDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("전표일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("전표일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 전표유형 (SLIP_TYPE_CD) */
	private static void checkSlipTypeCd(GlSlipVO vo, List<String> errors) {
		String value = vo.getSlipTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("전표유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 회계단위 (ACCT_UNIT_CD) */
	private static void checkAcctUnitCd(GlSlipVO vo, List<String> errors) {
		String value = vo.getAcctUnitCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("회계단위 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 발의부서 (DEPT_CD) */
	private static void checkDeptCd(GlSlipVO vo, List<String> errors) {
		String value = vo.getDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("발의부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 전표제목 (SLIP_NM) */
	private static void checkSlipNm(GlSlipVO vo, List<String> errors) {
		String value = vo.getSlipNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("전표제목은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("전표제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 차변금액 (DEBIT_AMT) */
	private static void checkDebitAmt(GlSlipVO vo, List<String> errors) {
		String value = vo.getDebitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("차변금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("차변금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("차변금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 대변금액 (CREDIT_AMT) */
	private static void checkCreditAmt(GlSlipVO vo, List<String> errors) {
		String value = vo.getCreditAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대변금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대변금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("대변금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 통화코드 (CURR_CD) */
	private static void checkCurrCd(GlSlipVO vo, List<String> errors) {
		String value = vo.getCurrCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("통화코드 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 환율 (EXCH_RATE) */
	private static void checkExchRate(GlSlipVO vo, List<String> errors) {
		String value = vo.getExchRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("환율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("환율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("환율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 역분개여부 (REV_SLIP_YN) */
	private static void checkRevSlipYn(GlSlipVO vo, List<String> errors) {
		String value = vo.getRevSlipYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("역분개여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(GlSlipVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(GlSlipVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(GlSlipVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(GlSlipVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getDebitAmt()).compareTo(AmtUtil.toDec(vo.getCreditAmt())) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (차변금액 = 대변금액)");
		}
	}
}
