package kr.co.nurilife.sfa.pf.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PfAwardValidator.java
 * @Description : 시상 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     황보람         최초생성
 * @ 2023.07.27     조은비         CSR-2023-0858 조회조건 추가
 * @ 2024.07.03     오지은         CSR-2024-0006 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PfAwardValidator {

	private PfAwardValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PfAwardVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PfAwardVO vo) {
		List<String> errors = new ArrayList<String>();
		checkAwardNo(vo, errors);
		checkAwardNm(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkPromoNo(vo, errors);
		checkAwardDt(vo, errors);
		checkAwardTypeCd(vo, errors);
		checkAwardAmt(vo, errors);
		checkTaxAmt(vo, errors);
		checkReceiveYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 시상번호 (AWARD_NO) */
	private static void checkAwardNo(PfAwardVO vo, List<String> errors) {
		String value = vo.getAwardNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시상번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("시상번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 시상명 (AWARD_NM) */
	private static void checkAwardNm(PfAwardVO vo, List<String> errors) {
		String value = vo.getAwardNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시상명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("시상명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(PfAwardVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(PfAwardVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 시책번호 (PROMO_NO) */
	private static void checkPromoNo(PfAwardVO vo, List<String> errors) {
		String value = vo.getPromoNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("시책번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 시상일자 (AWARD_DT) */
	private static void checkAwardDt(PfAwardVO vo, List<String> errors) {
		String value = vo.getAwardDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시상일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("시상일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 시상유형 (AWARD_TYPE_CD) */
	private static void checkAwardTypeCd(PfAwardVO vo, List<String> errors) {
		String value = vo.getAwardTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("시상유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 시상금액 (AWARD_AMT) */
	private static void checkAwardAmt(PfAwardVO vo, List<String> errors) {
		String value = vo.getAwardAmt();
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

	/** 원천세액금액 (TAX_AMT) */
	private static void checkTaxAmt(PfAwardVO vo, List<String> errors) {
		String value = vo.getTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("원천세액금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("원천세액금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("원천세액금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 수령여부 (RECEIVE_YN) */
	private static void checkReceiveYn(PfAwardVO vo, List<String> errors) {
		String value = vo.getReceiveYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("수령여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PfAwardVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PfAwardVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PfAwardVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(PfAwardVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getTaxAmt()).compareTo(AmtUtil.toDec(vo.getAwardAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (원천세액금액 ≤ 시상금액)");
		}
	}
}
