package kr.co.nurilife.sfa.ld.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : LdDbPurchaseValidator.java
 * @Description : DB구매 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     한승우         최초생성
 * @ 2018.05.22     김성훈         CSR-2018-0502 개인정보 마스킹 적용
 * @ 2019.08.22     서준호         CSR-2019-0333 금감원 지적사항 반영
 * @ 2019.10.08     한승우         CSR-2019-0398 정렬순서 변경
 * @ 2024.03.15     박지영         CSR-2024-0239 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class LdDbPurchaseValidator {

	private LdDbPurchaseValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(LdDbPurchaseVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(LdDbPurchaseVO vo) {
		List<String> errors = new ArrayList<String>();
		checkPurchaseNo(vo, errors);
		checkSupplierNm(vo, errors);
		checkPurchaseDt(vo, errors);
		checkDbTypeCd(vo, errors);
		checkPurchaseCnt(vo, errors);
		checkValidCnt(vo, errors);
		checkUnitPrice(vo, errors);
		checkPurchaseAmt(vo, errors);
		checkExpireDt(vo, errors);
		checkReturnYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 구매번호 (PURCHASE_NO) */
	private static void checkPurchaseNo(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getPurchaseNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("구매번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("구매번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 공급업체명 (SUPPLIER_NM) */
	private static void checkSupplierNm(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getSupplierNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("공급업체명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("공급업체명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 구매일자 (PURCHASE_DT) */
	private static void checkPurchaseDt(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getPurchaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("구매일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("구매일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** DB유형 (DB_TYPE_CD) */
	private static void checkDbTypeCd(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getDbTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("DB유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 구매건수 (PURCHASE_CNT) */
	private static void checkPurchaseCnt(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getPurchaseCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("구매건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("구매건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("구매건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 유효건수 (VALID_CNT) */
	private static void checkValidCnt(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getValidCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유효건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유효건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("유효건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 건당단가 (UNIT_PRICE) */
	private static void checkUnitPrice(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getUnitPrice();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("건당단가 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("건당단가 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("건당단가 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 구매금액 (PURCHASE_AMT) */
	private static void checkPurchaseAmt(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getPurchaseAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("구매금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("구매금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("구매금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 사용만료일자 (EXPIRE_DT) */
	private static void checkExpireDt(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("사용만료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 반품여부 (RETURN_YN) */
	private static void checkReturnYn(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getReturnYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("반품여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(LdDbPurchaseVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(LdDbPurchaseVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getValidCnt()).compareTo(AmtUtil.toDec(vo.getPurchaseCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (유효건수 ≤ 구매건수)");
		}
		if (AmtUtil.toDec(vo.getPurchaseAmt()).compareTo(AmtUtil.toDec(vo.getPurchaseCnt()).multiply(AmtUtil.toDec(vo.getUnitPrice()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (구매금액 = 구매건수 * 건당단가)");
		}
		if (!ValidUtil.isEmpty(vo.getPurchaseDt()) && !ValidUtil.isEmpty(vo.getExpireDt()) && vo.getPurchaseDt().compareTo(vo.getExpireDt()) > 0) {
			errors.add("구매일자은(는) 사용만료일자보다 늦을 수 없습니다.");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(LdDbPurchaseVO vo) {
		// 구매금액 = 구매건수 * 건당단가
		vo.setPurchaseAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPurchaseCnt()).multiply(AmtUtil.toDec(vo.getUnitPrice()))));
	}
}
