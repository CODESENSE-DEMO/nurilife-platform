package kr.co.nurilife.fis.rs.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RsReserveValidator.java
 * @Description : 책임준비금 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     최동욱         최초생성
 * @ 2016.06.11     조은비         CSR-2016-0498 성능 개선(인덱스 힌트 추가)
 * @ 2018.01.11     권혁진         CSR-2018-0713 예외처리 보완
 * @ 2018.05.12     서준호         CSR-2018-0083 불필요 로그 정리
 * @ 2020.08.15     황보람         CSR-2020-0629 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RsReserveValidator {

	private RsReserveValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RsReserveVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RsReserveVO vo) {
		List<String> errors = new ArrayList<String>();
		checkReserveNo(vo, errors);
		checkBaseDt(vo, errors);
		checkProdCatCd(vo, errors);
		checkReserveTypeCd(vo, errors);
		checkContCnt(vo, errors);
		checkNetPremAmt(vo, errors);
		checkReserveAmt(vo, errors);
		checkBefReserveAmt(vo, errors);
		checkIntRate(vo, errors);
		checkVerifyYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 산출번호 (RESERVE_NO) */
	private static void checkReserveNo(RsReserveVO vo, List<String> errors) {
		String value = vo.getReserveNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("산출번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("산출번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(RsReserveVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상품분류 (PROD_CAT_CD) */
	private static void checkProdCatCd(RsReserveVO vo, List<String> errors) {
		String value = vo.getProdCatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상품분류 코드는 숫자 2자리입니다.");
		}
	}

	/** 준비금유형 (RESERVE_TYPE_CD) */
	private static void checkReserveTypeCd(RsReserveVO vo, List<String> errors) {
		String value = vo.getReserveTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("준비금유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 계약건수 (CONT_CNT) */
	private static void checkContCnt(RsReserveVO vo, List<String> errors) {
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

	/** 순보험료금액 (NET_PREM_AMT) */
	private static void checkNetPremAmt(RsReserveVO vo, List<String> errors) {
		String value = vo.getNetPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("순보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("순보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("순보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 적립금액 (RESERVE_AMT) */
	private static void checkReserveAmt(RsReserveVO vo, List<String> errors) {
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

	/** 전기적립금액 (BEF_RESERVE_AMT) */
	private static void checkBefReserveAmt(RsReserveVO vo, List<String> errors) {
		String value = vo.getBefReserveAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("전기적립금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("전기적립금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("전기적립금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 적용이율 (INT_RATE) */
	private static void checkIntRate(RsReserveVO vo, List<String> errors) {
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

	/** 검증여부 (VERIFY_YN) */
	private static void checkVerifyYn(RsReserveVO vo, List<String> errors) {
		String value = vo.getVerifyYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("검증여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RsReserveVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RsReserveVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RsReserveVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
