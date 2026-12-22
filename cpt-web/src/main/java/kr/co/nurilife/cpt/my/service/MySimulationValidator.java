package kr.co.nurilife.cpt.my.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MySimulationValidator.java
 * @Description : 해약환급금조회 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     한승우         최초생성
 * @ 2020.01.11     이정민         CSR-2020-0561 차세대 전환 대응
 * @ 2020.10.10     황보람         CSR-2020-0051 상품 개정 반영
 * @ 2022.06.01     권혁진         CSR-2022-0329 예외처리 보완
 * @ 2024.08.07     임재현         CSR-2024-0254 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class MySimulationValidator {

	private MySimulationValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(MySimulationVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(MySimulationVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSimulNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNm(vo, errors);
		checkBaseDt(vo, errors);
		checkPaidPremAmt(vo, errors);
		checkReserveAmt(vo, errors);
		checkSurrenderAmt(vo, errors);
		checkLoanAmt(vo, errors);
		checkNetAmt(vo, errors);
		checkReturnRate(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 조회번호 (SIMUL_NO) */
	private static void checkSimulNo(MySimulationVO vo, List<String> errors) {
		String value = vo.getSimulNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("조회번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("조회번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(MySimulationVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(MySimulationVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(MySimulationVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 기납입보험료금액 (PAID_PREM_AMT) */
	private static void checkPaidPremAmt(MySimulationVO vo, List<String> errors) {
		String value = vo.getPaidPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("기납입보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("기납입보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("기납입보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 적립금액 (RESERVE_AMT) */
	private static void checkReserveAmt(MySimulationVO vo, List<String> errors) {
		String value = vo.getReserveAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("적립금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("적립금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("적립금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 해약환급금액 (SURRENDER_AMT) */
	private static void checkSurrenderAmt(MySimulationVO vo, List<String> errors) {
		String value = vo.getSurrenderAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("해약환급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("해약환급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("해약환급금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 대출원리금액 (LOAN_AMT) */
	private static void checkLoanAmt(MySimulationVO vo, List<String> errors) {
		String value = vo.getLoanAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대출원리금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대출원리금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("대출원리금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 실수령금액 (NET_AMT) */
	private static void checkNetAmt(MySimulationVO vo, List<String> errors) {
		String value = vo.getNetAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("실수령금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("실수령금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 환급률 (RETURN_RATE) */
	private static void checkReturnRate(MySimulationVO vo, List<String> errors) {
		String value = vo.getReturnRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("환급률 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("환급률 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("환급률 값이 허용 범위를 넘습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(MySimulationVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(MySimulationVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(MySimulationVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(MySimulationVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getNetAmt()).compareTo(AmtUtil.toDec(vo.getSurrenderAmt()).subtract(AmtUtil.toDec(vo.getLoanAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (실수령금액 = 해약환급금액 - 대출원리금액)");
		}
		if (AmtUtil.toDec(vo.getSurrenderAmt()).compareTo(AmtUtil.toDec(vo.getReserveAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (해약환급금액 ≤ 적립금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(MySimulationVO vo) {
		// 실수령금액 = 해약환급금액 - 대출원리금액
		vo.setNetAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSurrenderAmt()).subtract(AmtUtil.toDec(vo.getLoanAmt()))));
	}
}
