package kr.co.nurilife.dws.ft.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FtFactClaimValidator.java
 * @Description : 보험금팩트 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     최동욱         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class FtFactClaimValidator {

	private FtFactClaimValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(FtFactClaimVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(FtFactClaimVO vo) {
		List<String> errors = new ArrayList<String>();
		checkFactClaimNo(vo, errors);
		checkBaseDt(vo, errors);
		checkClaimNo(vo, errors);
		checkProdKey(vo, errors);
		checkClaimNm(vo, errors);
		checkClaimCnt(vo, errors);
		checkClaimAmt(vo, errors);
		checkPayAmt(vo, errors);
		checkRejectAmt(vo, errors);
		checkProcDays(vo, errors);
		checkSurveyYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 팩트번호 (FACT_CLAIM_NO) */
	private static void checkFactClaimNo(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getFactClaimNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("팩트번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("팩트번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 청구번호 (CLAIM_NO) */
	private static void checkClaimNo(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getClaimNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("청구번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 상품키 (PROD_KEY) */
	private static void checkProdKey(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getProdKey();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("상품키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 청구명 (CLAIM_NM) */
	private static void checkClaimNm(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getClaimNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("청구명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("청구명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 청구건수 (CLAIM_CNT) */
	private static void checkClaimCnt(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getClaimCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("청구건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("청구건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("청구건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 청구금액 (CLAIM_AMT) */
	private static void checkClaimAmt(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getClaimAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("청구금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("청구금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("청구금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 지급금액 (PAY_AMT) */
	private static void checkPayAmt(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getPayAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("지급금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 부지급금액 (REJECT_AMT) */
	private static void checkRejectAmt(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getRejectAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("부지급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("부지급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("부지급금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 처리일수 (PROC_DAYS) */
	private static void checkProcDays(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getProcDays();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("처리일수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("처리일수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("처리일수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 조사여부 (SURVEY_YN) */
	private static void checkSurveyYn(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getSurveyYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("조사여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(FtFactClaimVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(FtFactClaimVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getRejectAmt()).compareTo(AmtUtil.toDec(vo.getClaimAmt()).subtract(AmtUtil.toDec(vo.getPayAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (부지급금액 = 청구금액 - 지급금액)");
		}
		if (AmtUtil.toDec(vo.getPayAmt()).compareTo(AmtUtil.toDec(vo.getClaimAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (지급금액 ≤ 청구금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(FtFactClaimVO vo) {
		// 부지급금액 = 청구금액 - 지급금액
		vo.setRejectAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getClaimAmt()).subtract(AmtUtil.toDec(vo.getPayAmt()))));
	}
}
