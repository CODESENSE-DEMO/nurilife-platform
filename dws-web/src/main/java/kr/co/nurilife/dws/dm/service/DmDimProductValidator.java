package kr.co.nurilife.dws.dm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : DmDimProductValidator.java
 * @Description : 상품차원 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     박지영         최초생성
 * @ 2020.01.10     박지영         CSR-2020-0248 화면 항목 변경
 * @ 2020.09.02     김성훈         CSR-2020-0609 정렬순서 변경
 * @ 2022.09.15     한승우         CSR-2022-0128 예외처리 보완
 * @ 2023.12.08     서준호         CSR-2023-0130 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class DmDimProductValidator {

	private DmDimProductValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(DmDimProductVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(DmDimProductVO vo) {
		List<String> errors = new ArrayList<String>();
		checkProdKey(vo, errors);
		checkProdCd(vo, errors);
		checkProdNm(vo, errors);
		checkProdCatCd(vo, errors);
		checkCoverTypeCd(vo, errors);
		checkSaleStartDt(vo, errors);
		checkSaleEndDt(vo, errors);
		checkBasePremAmt(vo, errors);
		checkVersionNo(vo, errors);
		checkSaleYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 상품키 (PROD_KEY) */
	private static void checkProdKey(DmDimProductVO vo, List<String> errors) {
		String value = vo.getProdKey();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상품키은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("상품키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 상품코드 (PROD_CD) */
	private static void checkProdCd(DmDimProductVO vo, List<String> errors) {
		String value = vo.getProdCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 5) {
			errors.add("상품코드 값이 너무 깁니다. (최대 5바이트)");
		}
	}

	/** 상품명 (PROD_NM) */
	private static void checkProdNm(DmDimProductVO vo, List<String> errors) {
		String value = vo.getProdNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상품명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("상품명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 상품분류 (PROD_CAT_CD) */
	private static void checkProdCatCd(DmDimProductVO vo, List<String> errors) {
		String value = vo.getProdCatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상품분류 코드는 숫자 2자리입니다.");
		}
	}

	/** 담보유형 (COVER_TYPE_CD) */
	private static void checkCoverTypeCd(DmDimProductVO vo, List<String> errors) {
		String value = vo.getCoverTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("담보유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 판매시작일자 (SALE_START_DT) */
	private static void checkSaleStartDt(DmDimProductVO vo, List<String> errors) {
		String value = vo.getSaleStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("판매시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("판매시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 판매종료일자 (SALE_END_DT) */
	private static void checkSaleEndDt(DmDimProductVO vo, List<String> errors) {
		String value = vo.getSaleEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("판매종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 기준보험료금액 (BASE_PREM_AMT) */
	private static void checkBasePremAmt(DmDimProductVO vo, List<String> errors) {
		String value = vo.getBasePremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("기준보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("기준보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("기준보험료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 버전 (VERSION_NO) */
	private static void checkVersionNo(DmDimProductVO vo, List<String> errors) {
		String value = vo.getVersionNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("버전 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("버전 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("버전 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 판매여부 (SALE_YN) */
	private static void checkSaleYn(DmDimProductVO vo, List<String> errors) {
		String value = vo.getSaleYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("판매여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(DmDimProductVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(DmDimProductVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(DmDimProductVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(DmDimProductVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getSaleStartDt()) && !ValidUtil.isEmpty(vo.getSaleEndDt()) && vo.getSaleStartDt().compareTo(vo.getSaleEndDt()) > 0) {
			errors.add("판매시작일자은(는) 판매종료일자보다 늦을 수 없습니다.");
		}
	}
}
