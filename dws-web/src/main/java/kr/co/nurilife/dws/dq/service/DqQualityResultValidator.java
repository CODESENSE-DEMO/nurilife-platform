package kr.co.nurilife.dws.dq.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : DqQualityResultValidator.java
 * @Description : 품질점검결과 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     한승우         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class DqQualityResultValidator {

	private DqQualityResultValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(DqQualityResultVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(DqQualityResultVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDqResultNo(vo, errors);
		checkDqRuleNo(vo, errors);
		checkCheckNm(vo, errors);
		checkCheckDt(vo, errors);
		checkTotalCnt(vo, errors);
		checkErrorCnt(vo, errors);
		checkErrorRate(vo, errors);
		checkElapsedSec(vo, errors);
		checkPassYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 점검번호 (DQ_RESULT_NO) */
	private static void checkDqResultNo(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getDqResultNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("점검번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("점검번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 규칙번호 (DQ_RULE_NO) */
	private static void checkDqRuleNo(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getDqRuleNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("규칙번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 점검명 (CHECK_NM) */
	private static void checkCheckNm(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getCheckNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("점검명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("점검명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 점검일자 (CHECK_DT) */
	private static void checkCheckDt(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getCheckDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("점검일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("점검일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 전체건수 (TOTAL_CNT) */
	private static void checkTotalCnt(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getTotalCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("전체건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("전체건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("전체건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 오류건수 (ERROR_CNT) */
	private static void checkErrorCnt(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getErrorCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("오류건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("오류건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("오류건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 오류율 (ERROR_RATE) */
	private static void checkErrorRate(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getErrorRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("오류율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("오류율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("오류율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 소요초 (ELAPSED_SEC) */
	private static void checkElapsedSec(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getElapsedSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("소요초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("소요초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("소요초 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 통과여부 (PASS_YN) */
	private static void checkPassYn(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getPassYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("통과여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(DqQualityResultVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(DqQualityResultVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getErrorCnt()).compareTo(AmtUtil.toDec(vo.getTotalCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (오류건수 ≤ 전체건수)");
		}
		if (AmtUtil.toDec(vo.getErrorRate()).compareTo(AmtUtil.divide(AmtUtil.toDec(vo.getErrorCnt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getTotalCnt()), 3)) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (오류율 = 오류건수 * 100 / 전체건수)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(DqQualityResultVO vo) {
		// 오류율 = 오류건수 * 100 / 전체건수
		vo.setErrorRate(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getErrorCnt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getTotalCnt()), 3)));
	}
}
