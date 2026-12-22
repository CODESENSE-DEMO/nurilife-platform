package kr.co.nurilife.fis.fa.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FaAssetValidator.java
 * @Description : 고정자산 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     임재현         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class FaAssetValidator {

	private FaAssetValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(FaAssetVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(FaAssetVO vo) {
		List<String> errors = new ArrayList<String>();
		checkAssetNo(vo, errors);
		checkAssetNm(vo, errors);
		checkAssetTypeCd(vo, errors);
		checkAcquireDt(vo, errors);
		checkAcquireAmt(vo, errors);
		checkResidualAmt(vo, errors);
		checkUsefulYy(vo, errors);
		checkDeprMethodCd(vo, errors);
		checkDeprAccumAmt(vo, errors);
		checkLocationNm(vo, errors);
		checkInsureYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 자산번호 (ASSET_NO) */
	private static void checkAssetNo(FaAssetVO vo, List<String> errors) {
		String value = vo.getAssetNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("자산번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("자산번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 자산명 (ASSET_NM) */
	private static void checkAssetNm(FaAssetVO vo, List<String> errors) {
		String value = vo.getAssetNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("자산명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("자산명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 자산유형 (ASSET_TYPE_CD) */
	private static void checkAssetTypeCd(FaAssetVO vo, List<String> errors) {
		String value = vo.getAssetTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("자산유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 취득일자 (ACQUIRE_DT) */
	private static void checkAcquireDt(FaAssetVO vo, List<String> errors) {
		String value = vo.getAcquireDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("취득일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("취득일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 취득금액 (ACQUIRE_AMT) */
	private static void checkAcquireAmt(FaAssetVO vo, List<String> errors) {
		String value = vo.getAcquireAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("취득금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("취득금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("취득금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 잔존금액 (RESIDUAL_AMT) */
	private static void checkResidualAmt(FaAssetVO vo, List<String> errors) {
		String value = vo.getResidualAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("잔존금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("잔존금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("잔존금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 내용연수 (USEFUL_YY) */
	private static void checkUsefulYy(FaAssetVO vo, List<String> errors) {
		String value = vo.getUsefulYy();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("내용연수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("내용연수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("내용연수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 상각방법 (DEPR_METHOD_CD) */
	private static void checkDeprMethodCd(FaAssetVO vo, List<String> errors) {
		String value = vo.getDeprMethodCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상각방법 코드는 숫자 2자리입니다.");
		}
	}

	/** 상각누계금액 (DEPR_ACCUM_AMT) */
	private static void checkDeprAccumAmt(FaAssetVO vo, List<String> errors) {
		String value = vo.getDeprAccumAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("상각누계금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("상각누계금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("상각누계금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 설치장소 (LOCATION_NM) */
	private static void checkLocationNm(FaAssetVO vo, List<String> errors) {
		String value = vo.getLocationNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("설치장소 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 보험가입여부 (INSURE_YN) */
	private static void checkInsureYn(FaAssetVO vo, List<String> errors) {
		String value = vo.getInsureYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("보험가입여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(FaAssetVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(FaAssetVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(FaAssetVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(FaAssetVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getResidualAmt()).compareTo(AmtUtil.toDec(vo.getAcquireAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (잔존금액 ≤ 취득금액)");
		}
		if (AmtUtil.toDec(vo.getDeprAccumAmt()).compareTo(AmtUtil.toDec(vo.getAcquireAmt()).subtract(AmtUtil.toDec(vo.getResidualAmt()))) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (상각누계금액 ≤ 취득금액 - 잔존금액)");
		}
	}
}
