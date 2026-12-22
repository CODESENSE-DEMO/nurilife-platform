package kr.co.nurilife.sfa.cm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CmPromotionValidator.java
 * @Description : 시책 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     황보람         최초생성
 * @ 2018.05.05     최동욱         CSR-2018-0842 컬럼 추가에 따른 수정
 * @ 2019.07.23     최동욱         CSR-2019-0691 예외처리 보완
 * @ 2023.09.01     조은비         CSR-2023-0078 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CmPromotionValidator {

	private CmPromotionValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CmPromotionVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CmPromotionVO vo) {
		List<String> errors = new ArrayList<String>();
		checkPromoNo(vo, errors);
		checkPromoNm(vo, errors);
		checkApplyStartDt(vo, errors);
		checkApplyEndDt(vo, errors);
		checkProdCatCd(vo, errors);
		checkMinContCnt(vo, errors);
		checkMinPremAmt(vo, errors);
		checkRewardAmt(vo, errors);
		checkRewardLimitAmt(vo, errors);
		checkDupYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 시책번호 (PROMO_NO) */
	private static void checkPromoNo(CmPromotionVO vo, List<String> errors) {
		String value = vo.getPromoNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시책번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("시책번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 시책명 (PROMO_NM) */
	private static void checkPromoNm(CmPromotionVO vo, List<String> errors) {
		String value = vo.getPromoNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시책명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("시책명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 적용시작일자 (APPLY_START_DT) */
	private static void checkApplyStartDt(CmPromotionVO vo, List<String> errors) {
		String value = vo.getApplyStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 적용종료일자 (APPLY_END_DT) */
	private static void checkApplyEndDt(CmPromotionVO vo, List<String> errors) {
		String value = vo.getApplyEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 대상상품분류 (PROD_CAT_CD) */
	private static void checkProdCatCd(CmPromotionVO vo, List<String> errors) {
		String value = vo.getProdCatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("대상상품분류 코드는 숫자 2자리입니다.");
		}
	}

	/** 최소계약건수 (MIN_CONT_CNT) */
	private static void checkMinContCnt(CmPromotionVO vo, List<String> errors) {
		String value = vo.getMinContCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("최소계약건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("최소계약건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("최소계약건수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 최소보험료금액 (MIN_PREM_AMT) */
	private static void checkMinPremAmt(CmPromotionVO vo, List<String> errors) {
		String value = vo.getMinPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("최소보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("최소보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("최소보험료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 시상금액 (REWARD_AMT) */
	private static void checkRewardAmt(CmPromotionVO vo, List<String> errors) {
		String value = vo.getRewardAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("시상금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("시상금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("시상금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 시상한도금액 (REWARD_LIMIT_AMT) */
	private static void checkRewardLimitAmt(CmPromotionVO vo, List<String> errors) {
		String value = vo.getRewardLimitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("시상한도금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("시상한도금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("시상한도금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 중복시상여부 (DUP_YN) */
	private static void checkDupYn(CmPromotionVO vo, List<String> errors) {
		String value = vo.getDupYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("중복시상여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CmPromotionVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CmPromotionVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CmPromotionVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CmPromotionVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getApplyStartDt()) && !ValidUtil.isEmpty(vo.getApplyEndDt()) && vo.getApplyStartDt().compareTo(vo.getApplyEndDt()) > 0) {
			errors.add("적용시작일자은(는) 적용종료일자보다 늦을 수 없습니다.");
		}
		if (AmtUtil.toDec(vo.getRewardAmt()).compareTo(AmtUtil.toDec(vo.getRewardLimitAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (시상금액 ≤ 시상한도금액)");
		}
	}
}
