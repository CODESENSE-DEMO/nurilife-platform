package kr.co.nurilife.cpt.py.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PyRefundValidator.java
 * @Description : 환급금지급 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     최동욱         최초생성
 * @ 2022.06.09     조은비         CSR-2022-0821 예외처리 보완
 * @ 2024.04.07     박지영         CSR-2024-0819 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PyRefundValidator {

	private PyRefundValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PyRefundVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PyRefundVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRefundNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNm(vo, errors);
		checkRefundTypeCd(vo, errors);
		checkOccurDt(vo, errors);
		checkPayDt(vo, errors);
		checkRefundAmt(vo, errors);
		checkInterestAmt(vo, errors);
		checkTaxAmt(vo, errors);
		checkBankCd(vo, errors);
		checkAcctNo(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 환급번호 (REFUND_NO) */
	private static void checkRefundNo(PyRefundVO vo, List<String> errors) {
		String value = vo.getRefundNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("환급번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("환급번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(PyRefundVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(PyRefundVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 환급유형 (REFUND_TYPE_CD) */
	private static void checkRefundTypeCd(PyRefundVO vo, List<String> errors) {
		String value = vo.getRefundTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("환급유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 발생일자 (OCCUR_DT) */
	private static void checkOccurDt(PyRefundVO vo, List<String> errors) {
		String value = vo.getOccurDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발생일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발생일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 지급일자 (PAY_DT) */
	private static void checkPayDt(PyRefundVO vo, List<String> errors) {
		String value = vo.getPayDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("지급일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 환급금액 (REFUND_AMT) */
	private static void checkRefundAmt(PyRefundVO vo, List<String> errors) {
		String value = vo.getRefundAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("환급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("환급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("환급금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 이자금액 (INTEREST_AMT) */
	private static void checkInterestAmt(PyRefundVO vo, List<String> errors) {
		String value = vo.getInterestAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이자금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이자금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("이자금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 세금금액 (TAX_AMT) */
	private static void checkTaxAmt(PyRefundVO vo, List<String> errors) {
		String value = vo.getTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("세금금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("세금금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("세금금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 은행코드 (BANK_CD) */
	private static void checkBankCd(PyRefundVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("은행코드 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 계좌번호 (ACCT_NO) */
	private static void checkAcctNo(PyRefundVO vo, List<String> errors) {
		String value = vo.getAcctNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("계좌번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PyRefundVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PyRefundVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PyRefundVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(PyRefundVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getTaxAmt()).compareTo(AmtUtil.toDec(vo.getRefundAmt()).add(AmtUtil.toDec(vo.getInterestAmt()))) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (세금금액 ≤ 환급금액 + 이자금액)");
		}
		if (!ValidUtil.isEmpty(vo.getOccurDt()) && !ValidUtil.isEmpty(vo.getPayDt()) && vo.getOccurDt().compareTo(vo.getPayDt()) > 0) {
			errors.add("발생일자은(는) 지급일자보다 늦을 수 없습니다.");
		}
	}
}
