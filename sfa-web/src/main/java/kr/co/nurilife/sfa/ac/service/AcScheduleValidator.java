package kr.co.nurilife.sfa.ac.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : AcScheduleValidator.java
 * @Description : 영업일정 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     김성훈         최초생성
 * @ 2022.11.10     박지영         CSR-2022-0222 성능 개선(인덱스 힌트 추가)
 * @ 2024.10.06     신미경         CSR-2024-0471 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class AcScheduleValidator {

	private AcScheduleValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(AcScheduleVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(AcScheduleVO vo) {
		List<String> errors = new ArrayList<String>();
		checkScheduleNo(vo, errors);
		checkAgentCd(vo, errors);
		checkScheduleNm(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkScheduleTypeCd(vo, errors);
		checkRepeatCd(vo, errors);
		checkAlarmMi(vo, errors);
		checkShareYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 일정번호 (SCHEDULE_NO) */
	private static void checkScheduleNo(AcScheduleVO vo, List<String> errors) {
		String value = vo.getScheduleNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("일정번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("일정번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(AcScheduleVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 일정명 (SCHEDULE_NM) */
	private static void checkScheduleNm(AcScheduleVO vo, List<String> errors) {
		String value = vo.getScheduleNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("일정명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("일정명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 시작일자 (START_DT) */
	private static void checkStartDt(AcScheduleVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 종료일자 (END_DT) */
	private static void checkEndDt(AcScheduleVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 일정유형 (SCHEDULE_TYPE_CD) */
	private static void checkScheduleTypeCd(AcScheduleVO vo, List<String> errors) {
		String value = vo.getScheduleTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("일정유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 반복구분 (REPEAT_CD) */
	private static void checkRepeatCd(AcScheduleVO vo, List<String> errors) {
		String value = vo.getRepeatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("반복구분 코드는 숫자 2자리입니다.");
		}
	}

	/** 알림분 (ALARM_MI) */
	private static void checkAlarmMi(AcScheduleVO vo, List<String> errors) {
		String value = vo.getAlarmMi();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("알림분 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("알림분 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("알림분 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 공유여부 (SHARE_YN) */
	private static void checkShareYn(AcScheduleVO vo, List<String> errors) {
		String value = vo.getShareYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("공유여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(AcScheduleVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(AcScheduleVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(AcScheduleVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(AcScheduleVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("시작일자은(는) 종료일자보다 늦을 수 없습니다.");
		}
	}
}
