package kr.co.nurilife.ccs.ws.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : WsForecastValidator.java
 * @Description : 콜예측 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     신미경         최초생성
 * @ 2015.08.03     장혜린         CSR-2015-0660 운영 오류 수정
 * @ 2016.02.10     정수진         CSR-2016-0227 권한 체크 추가
 * @ 2024.08.10     신미경         CSR-2024-0881 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class WsForecastValidator {

	private WsForecastValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(WsForecastVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(WsForecastVO vo) {
		List<String> errors = new ArrayList<String>();
		checkForecastNo(vo, errors);
		checkBaseDt(vo, errors);
		checkTimeSlotCd(vo, errors);
		checkForecastNm(vo, errors);
		checkExpectCnt(vo, errors);
		checkActualCnt(vo, errors);
		checkAhtSec(vo, errors);
		checkNeedAgentCnt(vo, errors);
		checkErrorRate(vo, errors);
		checkHolidayYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 예측번호 (FORECAST_NO) */
	private static void checkForecastNo(WsForecastVO vo, List<String> errors) {
		String value = vo.getForecastNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예측번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("예측번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 예측일자 (BASE_DT) */
	private static void checkBaseDt(WsForecastVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예측일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("예측일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 시간대 (TIME_SLOT_CD) */
	private static void checkTimeSlotCd(WsForecastVO vo, List<String> errors) {
		String value = vo.getTimeSlotCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("시간대 코드는 숫자 2자리입니다.");
		}
	}

	/** 예측명 (FORECAST_NM) */
	private static void checkForecastNm(WsForecastVO vo, List<String> errors) {
		String value = vo.getForecastNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예측명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("예측명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 예상콜수 (EXPECT_CNT) */
	private static void checkExpectCnt(WsForecastVO vo, List<String> errors) {
		String value = vo.getExpectCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("예상콜수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("예상콜수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("예상콜수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 실제콜수 (ACTUAL_CNT) */
	private static void checkActualCnt(WsForecastVO vo, List<String> errors) {
		String value = vo.getActualCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("실제콜수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("실제콜수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("실제콜수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 평균처리초 (AHT_SEC) */
	private static void checkAhtSec(WsForecastVO vo, List<String> errors) {
		String value = vo.getAhtSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("평균처리초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("평균처리초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("평균처리초 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 필요상담원수 (NEED_AGENT_CNT) */
	private static void checkNeedAgentCnt(WsForecastVO vo, List<String> errors) {
		String value = vo.getNeedAgentCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("필요상담원수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("필요상담원수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("필요상담원수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 오차율 (ERROR_RATE) */
	private static void checkErrorRate(WsForecastVO vo, List<String> errors) {
		String value = vo.getErrorRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("오차율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("오차율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("오차율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 휴일여부 (HOLIDAY_YN) */
	private static void checkHolidayYn(WsForecastVO vo, List<String> errors) {
		String value = vo.getHolidayYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("휴일여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(WsForecastVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(WsForecastVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(WsForecastVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
