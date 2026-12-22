package kr.co.nurilife.dws.kp.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : KpPersistencyValidator.java
 * @Description : 유지율지표 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     정수진         최초생성
 * @ 2018.06.28     정수진         CSR-2018-0493 예외처리 보완
 * @ 2019.06.02     오지은         CSR-2019-0628 예외처리 보완
 * @ 2020.03.23     황보람         CSR-2020-0244 권한 체크 추가
 * @ 2021.12.12     신미경         CSR-2021-0530 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class KpPersistencyValidator {

	private KpPersistencyValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(KpPersistencyVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(KpPersistencyVO vo) {
		List<String> errors = new ArrayList<String>();
		checkPersistNo(vo, errors);
		checkPersistNm(vo, errors);
		checkBaseYm(vo, errors);
		checkBaseDt(vo, errors);
		checkTermMm(vo, errors);
		checkStartCnt(vo, errors);
		checkKeepCnt(vo, errors);
		checkStartAmt(vo, errors);
		checkKeepAmt(vo, errors);
		checkPersistRate(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 산출번호 (PERSIST_NO) */
	private static void checkPersistNo(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getPersistNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("산출번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("산출번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 산출명 (PERSIST_NM) */
	private static void checkPersistNm(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getPersistNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("산출명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("산출명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 기준년월 (BASE_YM) */
	private static void checkBaseYm(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getBaseYm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("기준년월 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isYm(value)) {
			errors.add("기준년월 년월이 올바르지 않습니다. (YYYYMM)");
		}
	}

	/** 산출일자 (BASE_DT) */
	private static void checkBaseDt(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("산출일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("산출일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 회차개월 (TERM_MM) */
	private static void checkTermMm(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getTermMm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("회차개월 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("회차개월 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("회차개월 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 대상건수 (START_CNT) */
	private static void checkStartCnt(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getStartCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대상건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대상건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("대상건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 유지건수 (KEEP_CNT) */
	private static void checkKeepCnt(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getKeepCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유지건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유지건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("유지건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 대상보험료금액 (START_AMT) */
	private static void checkStartAmt(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getStartAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("대상보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("대상보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("대상보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 유지보험료금액 (KEEP_AMT) */
	private static void checkKeepAmt(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getKeepAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유지보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유지보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("유지보험료금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 유지율 (PERSIST_RATE) */
	private static void checkPersistRate(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getPersistRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("유지율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("유지율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("유지율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(KpPersistencyVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(KpPersistencyVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getKeepCnt()).compareTo(AmtUtil.toDec(vo.getStartCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (유지건수 ≤ 대상건수)");
		}
		if (AmtUtil.toDec(vo.getKeepAmt()).compareTo(AmtUtil.toDec(vo.getStartAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (유지보험료금액 ≤ 대상보험료금액)");
		}
		if (AmtUtil.toDec(vo.getPersistRate()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getKeepAmt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getStartAmt()), 3)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (유지율 = 유지보험료금액 * 100 / 대상보험료금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(KpPersistencyVO vo) {
		// 유지율 = 유지보험료금액 * 100 / 대상보험료금액
		vo.setPersistRate(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getKeepAmt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getStartAmt()), 3)));
	}
}
