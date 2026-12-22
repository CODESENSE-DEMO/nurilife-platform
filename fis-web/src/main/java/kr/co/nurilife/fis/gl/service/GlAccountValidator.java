package kr.co.nurilife.fis.gl.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : GlAccountValidator.java
 * @Description : 계정과목 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     최동욱         최초생성
 * @ 2015.11.08     강민호         CSR-2015-0443 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GlAccountValidator {

	private GlAccountValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(GlAccountVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(GlAccountVO vo) {
		List<String> errors = new ArrayList<String>();
		checkAcctCd(vo, errors);
		checkAcctNm(vo, errors);
		checkUpperAcctCd(vo, errors);
		checkAcctTypeCd(vo, errors);
		checkDrCrCd(vo, errors);
		checkMgmtItemYn(vo, errors);
		checkBudgetCtrlYn(vo, errors);
		checkUseStartDt(vo, errors);
		checkUseEndDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 계정코드 (ACCT_CD) */
	private static void checkAcctCd(GlAccountVO vo, List<String> errors) {
		String value = vo.getAcctCd();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계정코드은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("계정코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 계정명 (ACCT_NM) */
	private static void checkAcctNm(GlAccountVO vo, List<String> errors) {
		String value = vo.getAcctNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계정명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("계정명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 상위계정 (UPPER_ACCT_CD) */
	private static void checkUpperAcctCd(GlAccountVO vo, List<String> errors) {
		String value = vo.getUpperAcctCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("상위계정 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 계정유형 (ACCT_TYPE_CD) */
	private static void checkAcctTypeCd(GlAccountVO vo, List<String> errors) {
		String value = vo.getAcctTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("계정유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 차대구분 (DR_CR_CD) */
	private static void checkDrCrCd(GlAccountVO vo, List<String> errors) {
		String value = vo.getDrCrCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("차대구분 코드는 숫자 1자리입니다.");
		}
	}

	/** 관리항목필수여부 (MGMT_ITEM_YN) */
	private static void checkMgmtItemYn(GlAccountVO vo, List<String> errors) {
		String value = vo.getMgmtItemYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("관리항목필수여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 예산통제여부 (BUDGET_CTRL_YN) */
	private static void checkBudgetCtrlYn(GlAccountVO vo, List<String> errors) {
		String value = vo.getBudgetCtrlYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("예산통제여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 사용시작일 (USE_START_DT) */
	private static void checkUseStartDt(GlAccountVO vo, List<String> errors) {
		String value = vo.getUseStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("사용시작일은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("사용시작일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 사용종료일 (USE_END_DT) */
	private static void checkUseEndDt(GlAccountVO vo, List<String> errors) {
		String value = vo.getUseEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("사용종료일 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(GlAccountVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(GlAccountVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(GlAccountVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(GlAccountVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getUseStartDt()) && !ValidUtil.isEmpty(vo.getUseEndDt()) && vo.getUseStartDt().compareTo(vo.getUseEndDt()) > 0) {
			errors.add("사용시작일은(는) 사용종료일보다 늦을 수 없습니다.");
		}
	}
}
