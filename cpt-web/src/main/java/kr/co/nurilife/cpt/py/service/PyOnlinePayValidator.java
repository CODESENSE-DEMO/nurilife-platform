package kr.co.nurilife.cpt.py.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PyOnlinePayValidator.java
 * @Description : 온라인납입 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     김성훈         최초생성
 * @ 2019.02.26     오지은         CSR-2019-0207 검색조건 기본값 변경
 * @ 2020.01.07     강민호         CSR-2020-0733 신규 상품 대응
 * @ 2021.09.01     장혜린         CSR-2021-0614 예외처리 보완
 * @ 2024.02.22     박지영         CSR-2024-0508 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PyOnlinePayValidator {

	private PyOnlinePayValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PyOnlinePayVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PyOnlinePayVO vo) {
		List<String> errors = new ArrayList<String>();
		checkOnlinePayNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNm(vo, errors);
		checkPayDt(vo, errors);
		checkPayMethodCd(vo, errors);
		checkPayTimes(vo, errors);
		checkPremAmt(vo, errors);
		checkDiscAmt(vo, errors);
		checkPayAmt(vo, errors);
		checkPgTranNo(vo, errors);
		checkCancelYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 납입번호 (ONLINE_PAY_NO) */
	private static void checkOnlinePayNo(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getOnlinePayNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("납입번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("납입번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 납입일자 (PAY_DT) */
	private static void checkPayDt(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getPayDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("납입일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("납입일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 납입수단 (PAY_METHOD_CD) */
	private static void checkPayMethodCd(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getPayMethodCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("납입수단 코드는 숫자 2자리입니다.");
		}
	}

	/** 납입회차 (PAY_TIMES) */
	private static void checkPayTimes(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getPayTimes();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("납입회차 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("납입회차 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("납입회차 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 보험료금액 (PREM_AMT) */
	private static void checkPremAmt(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("보험료금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 할인금액 (DISC_AMT) */
	private static void checkDiscAmt(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getDiscAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("할인금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("할인금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("할인금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 결제금액 (PAY_AMT) */
	private static void checkPayAmt(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getPayAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("결제금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("결제금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("결제금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** PG거래번호 (PG_TRAN_NO) */
	private static void checkPgTranNo(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getPgTranNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 40) {
			errors.add("PG거래번호 값이 너무 깁니다. (최대 40바이트)");
		}
	}

	/** 취소여부 (CANCEL_YN) */
	private static void checkCancelYn(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getCancelYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("취소여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PyOnlinePayVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(PyOnlinePayVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getPayAmt()).compareTo(AmtUtil.toDec(vo.getPremAmt()).subtract(AmtUtil.toDec(vo.getDiscAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (결제금액 = 보험료금액 - 할인금액)");
		}
		if (AmtUtil.toDec(vo.getDiscAmt()).compareTo(AmtUtil.toDec(vo.getPremAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (할인금액 ≤ 보험료금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(PyOnlinePayVO vo) {
		// 결제금액 = 보험료금액 - 할인금액
		vo.setPayAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPremAmt()).subtract(AmtUtil.toDec(vo.getDiscAmt()))));
	}
}
