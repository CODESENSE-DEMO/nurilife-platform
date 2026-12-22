package kr.co.nurilife.cpt.rq.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RqLoanReqValidator.java
 * @Description : 보험계약대출신청 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     권혁진         최초생성
 * @ 2019.11.01     조은비         CSR-2019-0275 신규 상품 대응
 * @ 2024.03.07     정수진         CSR-2024-0449 화면 항목 변경
 * @ 2024.08.11     이정민         CSR-2024-0340 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RqLoanReqValidator {

	private RqLoanReqValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RqLoanReqVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RqLoanReqVO vo) {
		List<String> errors = new ArrayList<String>();
		checkLoanReqNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNm(vo, errors);
		checkReqDt(vo, errors);
		checkLimitAmt(vo, errors);
		checkReqAmt(vo, errors);
		checkIntRate(vo, errors);
		checkBankCd(vo, errors);
		checkAcctNo(vo, errors);
		checkExpectPayDt(vo, errors);
		checkRevolvingYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 대출신청번호 (LOAN_REQ_NO) */
	private static void checkLoanReqNo(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getLoanReqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("대출신청번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("대출신청번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 신청일자 (REQ_DT) */
	private static void checkReqDt(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 대출가능금액 (LIMIT_AMT) */
	private static void checkLimitAmt(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getLimitAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대출가능금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대출가능금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("대출가능금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 신청금액 (REQ_AMT) */
	private static void checkReqAmt(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getReqAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("신청금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("신청금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("신청금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 적용이율 (INT_RATE) */
	private static void checkIntRate(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getIntRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("적용이율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("적용이율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("적용이율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 입금은행 (BANK_CD) */
	private static void checkBankCd(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("입금은행 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 입금계좌번호 (ACCT_NO) */
	private static void checkAcctNo(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getAcctNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("입금계좌번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 지급예정일자 (EXPECT_PAY_DT) */
	private static void checkExpectPayDt(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getExpectPayDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("지급예정일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 자동연장여부 (REVOLVING_YN) */
	private static void checkRevolvingYn(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getRevolvingYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("자동연장여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RqLoanReqVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RqLoanReqVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getReqAmt()).compareTo(AmtUtil.toDec(vo.getLimitAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (신청금액 ≤ 대출가능금액)");
		}
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getExpectPayDt()) && vo.getReqDt().compareTo(vo.getExpectPayDt()) > 0) {
			errors.add("신청일자은(는) 지급예정일자보다 늦을 수 없습니다.");
		}
	}
}
