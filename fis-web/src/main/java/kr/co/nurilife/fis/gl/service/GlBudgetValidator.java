package kr.co.nurilife.fis.gl.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : GlBudgetValidator.java
 * @Description : 예산 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     오지은         최초생성
 * @ 2019.10.17     김성훈         CSR-2019-0671 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GlBudgetValidator {

	private GlBudgetValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(GlBudgetVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(GlBudgetVO vo) {
		List<String> errors = new ArrayList<String>();
		checkBudgetNo(vo, errors);
		checkBudgetYy(vo, errors);
		checkDeptCd(vo, errors);
		checkAcctCd(vo, errors);
		checkBudgetNm(vo, errors);
		checkOrgBudgetAmt(vo, errors);
		checkAddBudgetAmt(vo, errors);
		checkUsedAmt(vo, errors);
		checkCtrlTypeCd(vo, errors);
		checkApplyDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 예산번호 (BUDGET_NO) */
	private static void checkBudgetNo(GlBudgetVO vo, List<String> errors) {
		String value = vo.getBudgetNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예산번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("예산번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 예산연도 (BUDGET_YY) */
	private static void checkBudgetYy(GlBudgetVO vo, List<String> errors) {
		String value = vo.getBudgetYy();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("예산연도 값이 너무 깁니다. (최대 4바이트)");
		}
	}

	/** 부서코드 (DEPT_CD) */
	private static void checkDeptCd(GlBudgetVO vo, List<String> errors) {
		String value = vo.getDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("부서코드 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 계정코드 (ACCT_CD) */
	private static void checkAcctCd(GlBudgetVO vo, List<String> errors) {
		String value = vo.getAcctCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("계정코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 예산명 (BUDGET_NM) */
	private static void checkBudgetNm(GlBudgetVO vo, List<String> errors) {
		String value = vo.getBudgetNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예산명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("예산명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 최초예산액 (ORG_BUDGET_AMT) */
	private static void checkOrgBudgetAmt(GlBudgetVO vo, List<String> errors) {
		String value = vo.getOrgBudgetAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("최초예산액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("최초예산액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("최초예산액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 추경예산액 (ADD_BUDGET_AMT) */
	private static void checkAddBudgetAmt(GlBudgetVO vo, List<String> errors) {
		String value = vo.getAddBudgetAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("추경예산액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("추경예산액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("추경예산액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 집행금액 (USED_AMT) */
	private static void checkUsedAmt(GlBudgetVO vo, List<String> errors) {
		String value = vo.getUsedAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("집행금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("집행금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("집행금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 통제방식 (CTRL_TYPE_CD) */
	private static void checkCtrlTypeCd(GlBudgetVO vo, List<String> errors) {
		String value = vo.getCtrlTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("통제방식 코드는 숫자 2자리입니다.");
		}
	}

	/** 적용일자 (APPLY_DT) */
	private static void checkApplyDt(GlBudgetVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(GlBudgetVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(GlBudgetVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(GlBudgetVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(GlBudgetVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getUsedAmt()).compareTo(AmtUtil.toDec(vo.getOrgBudgetAmt()).add(AmtUtil.toDec(vo.getAddBudgetAmt()))) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (집행금액 ≤ 최초예산액 + 추경예산액)");
		}
	}
}
