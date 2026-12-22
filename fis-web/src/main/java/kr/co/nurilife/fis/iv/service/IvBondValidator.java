package kr.co.nurilife.fis.iv.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : IvBondValidator.java
 * @Description : 채권투자 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     황보람         최초생성
 * @ 2018.09.07     권혁진         CSR-2018-0446 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class IvBondValidator {

	private IvBondValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(IvBondVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(IvBondVO vo) {
		List<String> errors = new ArrayList<String>();
		checkBondNo(vo, errors);
		checkBondNm(vo, errors);
		checkIssuerNm(vo, errors);
		checkIssueDt(vo, errors);
		checkMaturityDt(vo, errors);
		checkFaceAmt(vo, errors);
		checkBuyAmt(vo, errors);
		checkCouponRate(vo, errors);
		checkYieldRate(vo, errors);
		checkCreditGradeCd(vo, errors);
		checkIntCycleMm(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 종목번호 (BOND_NO) */
	private static void checkBondNo(IvBondVO vo, List<String> errors) {
		String value = vo.getBondNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("종목번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("종목번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 종목명 (BOND_NM) */
	private static void checkBondNm(IvBondVO vo, List<String> errors) {
		String value = vo.getBondNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("종목명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("종목명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 발행기관명 (ISSUER_NM) */
	private static void checkIssuerNm(IvBondVO vo, List<String> errors) {
		String value = vo.getIssuerNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("발행기관명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 발행일자 (ISSUE_DT) */
	private static void checkIssueDt(IvBondVO vo, List<String> errors) {
		String value = vo.getIssueDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발행일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발행일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 만기일자 (MATURITY_DT) */
	private static void checkMaturityDt(IvBondVO vo, List<String> errors) {
		String value = vo.getMaturityDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("만기일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 액면금액 (FACE_AMT) */
	private static void checkFaceAmt(IvBondVO vo, List<String> errors) {
		String value = vo.getFaceAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("액면금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("액면금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("액면금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매입금액 (BUY_AMT) */
	private static void checkBuyAmt(IvBondVO vo, List<String> errors) {
		String value = vo.getBuyAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매입금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매입금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매입금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 표면이율 (COUPON_RATE) */
	private static void checkCouponRate(IvBondVO vo, List<String> errors) {
		String value = vo.getCouponRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("표면이율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("표면이율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("표면이율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 수익률 (YIELD_RATE) */
	private static void checkYieldRate(IvBondVO vo, List<String> errors) {
		String value = vo.getYieldRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("수익률 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("수익률 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("수익률 값이 허용 범위를 넘습니다.");
		}
	}

	/** 신용등급 (CREDIT_GRADE_CD) */
	private static void checkCreditGradeCd(IvBondVO vo, List<String> errors) {
		String value = vo.getCreditGradeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("신용등급 코드는 숫자 2자리입니다.");
		}
	}

	/** 이자주기개월 (INT_CYCLE_MM) */
	private static void checkIntCycleMm(IvBondVO vo, List<String> errors) {
		String value = vo.getIntCycleMm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이자주기개월 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이자주기개월 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 2) {
			errors.add("이자주기개월 값은 2자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(IvBondVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(IvBondVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(IvBondVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(IvBondVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getIssueDt()) && !ValidUtil.isEmpty(vo.getMaturityDt()) && vo.getIssueDt().compareTo(vo.getMaturityDt()) > 0) {
			errors.add("발행일자은(는) 만기일자보다 늦을 수 없습니다.");
		}
	}
}
