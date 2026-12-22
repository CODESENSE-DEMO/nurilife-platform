package kr.co.nurilife.dws.ft.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FtFactContractValidator.java
 * @Description : 계약팩트 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     황보람         최초생성
 * @ 2024.01.05     신미경         CSR-2024-0550 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class FtFactContractValidator {

	private FtFactContractValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(FtFactContractVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(FtFactContractVO vo) {
		List<String> errors = new ArrayList<String>();
		checkFactContNo(vo, errors);
		checkBaseDt(vo, errors);
		checkContNo(vo, errors);
		checkProdKey(vo, errors);
		checkOrgKey(vo, errors);
		checkContCnt(vo, errors);
		checkPremAmt(vo, errors);
		checkSumAssuredAmt(vo, errors);
		checkPersistMm(vo, errors);
		checkLapseYn(vo, errors);
		checkContNm(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 팩트번호 (FACT_CONT_NO) */
	private static void checkFactContNo(FtFactContractVO vo, List<String> errors) {
		String value = vo.getFactContNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("팩트번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("팩트번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(FtFactContractVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(FtFactContractVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 상품키 (PROD_KEY) */
	private static void checkProdKey(FtFactContractVO vo, List<String> errors) {
		String value = vo.getProdKey();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("상품키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 조직키 (ORG_KEY) */
	private static void checkOrgKey(FtFactContractVO vo, List<String> errors) {
		String value = vo.getOrgKey();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("조직키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약건수 (CONT_CNT) */
	private static void checkContCnt(FtFactContractVO vo, List<String> errors) {
		String value = vo.getContCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("계약건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("계약건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("계약건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 월초보험료금액 (PREM_AMT) */
	private static void checkPremAmt(FtFactContractVO vo, List<String> errors) {
		String value = vo.getPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("월초보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("월초보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("월초보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 가입금액 (SUM_ASSURED_AMT) */
	private static void checkSumAssuredAmt(FtFactContractVO vo, List<String> errors) {
		String value = vo.getSumAssuredAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("가입금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("가입금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("가입금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 유지개월 (PERSIST_MM) */
	private static void checkPersistMm(FtFactContractVO vo, List<String> errors) {
		String value = vo.getPersistMm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유지개월 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유지개월 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("유지개월 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 실효해약여부 (LAPSE_YN) */
	private static void checkLapseYn(FtFactContractVO vo, List<String> errors) {
		String value = vo.getLapseYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("실효해약여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 계약명 (CONT_NM) */
	private static void checkContNm(FtFactContractVO vo, List<String> errors) {
		String value = vo.getContNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계약명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("계약명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(FtFactContractVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(FtFactContractVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(FtFactContractVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(FtFactContractVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getPremAmt()).compareTo(AmtUtil.toDec(vo.getSumAssuredAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (월초보험료금액 ≤ 가입금액)");
		}
	}
}
