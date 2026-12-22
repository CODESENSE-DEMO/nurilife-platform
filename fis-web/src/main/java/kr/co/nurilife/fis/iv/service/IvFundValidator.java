package kr.co.nurilife.fis.iv.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : IvFundValidator.java
 * @Description : 수익증권 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     신미경         최초생성
 * @ 2021.03.12     이정민         CSR-2021-0006 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class IvFundValidator {

	private IvFundValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(IvFundVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(IvFundVO vo) {
		List<String> errors = new ArrayList<String>();
		checkFundNo(vo, errors);
		checkFundNm(vo, errors);
		checkMgmtCompNm(vo, errors);
		checkBuyDt(vo, errors);
		checkBuyQty(vo, errors);
		checkBuyAmt(vo, errors);
		checkBasePrice(vo, errors);
		checkEvalAmt(vo, errors);
		checkFundTypeCd(vo, errors);
		checkHedgeYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 펀드번호 (FUND_NO) */
	private static void checkFundNo(IvFundVO vo, List<String> errors) {
		String value = vo.getFundNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("펀드번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("펀드번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 펀드명 (FUND_NM) */
	private static void checkFundNm(IvFundVO vo, List<String> errors) {
		String value = vo.getFundNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("펀드명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("펀드명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 운용사명 (MGMT_COMP_NM) */
	private static void checkMgmtCompNm(IvFundVO vo, List<String> errors) {
		String value = vo.getMgmtCompNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("운용사명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 매입일자 (BUY_DT) */
	private static void checkBuyDt(IvFundVO vo, List<String> errors) {
		String value = vo.getBuyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("매입일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("매입일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 매입좌수 (BUY_QTY) */
	private static void checkBuyQty(IvFundVO vo, List<String> errors) {
		String value = vo.getBuyQty();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매입좌수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매입좌수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매입좌수 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매입금액 (BUY_AMT) */
	private static void checkBuyAmt(IvFundVO vo, List<String> errors) {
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

	/** 기준가격 (BASE_PRICE) */
	private static void checkBasePrice(IvFundVO vo, List<String> errors) {
		String value = vo.getBasePrice();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("기준가격 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("기준가격 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("기준가격 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 평가금액 (EVAL_AMT) */
	private static void checkEvalAmt(IvFundVO vo, List<String> errors) {
		String value = vo.getEvalAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("평가금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("평가금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("평가금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 펀드유형 (FUND_TYPE_CD) */
	private static void checkFundTypeCd(IvFundVO vo, List<String> errors) {
		String value = vo.getFundTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("펀드유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 환헤지여부 (HEDGE_YN) */
	private static void checkHedgeYn(IvFundVO vo, List<String> errors) {
		String value = vo.getHedgeYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("환헤지여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(IvFundVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(IvFundVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(IvFundVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(IvFundVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getEvalAmt()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getBuyQty()).multiply(AmtUtil.toDec(vo.getBasePrice())), new BigDecimal("1000"), 0)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (평가금액 = 매입좌수 * 기준가격 / 1000)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(IvFundVO vo) {
		// 평가금액 = 매입좌수 * 기준가격 / 1000
		vo.setEvalAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getBuyQty()).multiply(AmtUtil.toDec(vo.getBasePrice())), new BigDecimal("1000"), 0)));
	}
}
