package kr.co.nurilife.ccs.ws.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : WsWorkPlanValidator.java
 * @Description : 근무계획 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     최동욱         최초생성
 * @ 2017.09.18     박지영         CSR-2017-0041 불필요 로그 정리
 * @ 2017.10.24     강민호         CSR-2017-0748 예외처리 보완
 * @ 2024.03.20     강민호         CSR-2024-0884 화면 항목 변경
 * @ 2024.07.07     강민호         CSR-2024-0271 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class WsWorkPlanValidator {

	private WsWorkPlanValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(WsWorkPlanVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(WsWorkPlanVO vo) {
		List<String> errors = new ArrayList<String>();
		checkWorkPlanNo(vo, errors);
		checkWorkDt(vo, errors);
		checkAgentId(vo, errors);
		checkAgentNm(vo, errors);
		checkTeamCd(vo, errors);
		checkShiftCd(vo, errors);
		checkStartTm(vo, errors);
		checkEndTm(vo, errors);
		checkBreakMi(vo, errors);
		checkOvertimeYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 근무계획번호 (WORK_PLAN_NO) */
	private static void checkWorkPlanNo(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getWorkPlanNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("근무계획번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("근무계획번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 근무일자 (WORK_DT) */
	private static void checkWorkDt(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getWorkDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("근무일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("근무일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상담원ID (AGENT_ID) */
	private static void checkAgentId(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getAgentId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("상담원ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 상담원명 (AGENT_NM) */
	private static void checkAgentNm(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상담원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("상담원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 상담팀 (TEAM_CD) */
	private static void checkTeamCd(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getTeamCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("상담팀 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 근무조 (SHIFT_CD) */
	private static void checkShiftCd(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getShiftCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("근무조 코드는 숫자 2자리입니다.");
		}
	}

	/** 시작시각 (START_TM) */
	private static void checkStartTm(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getStartTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("시작시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("시작시각 시각이 올바르지 않습니다.");
		}
	}

	/** 종료시각 (END_TM) */
	private static void checkEndTm(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getEndTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("종료시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("종료시각 시각이 올바르지 않습니다.");
		}
	}

	/** 휴게시간분 (BREAK_MI) */
	private static void checkBreakMi(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getBreakMi();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("휴게시간분 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("휴게시간분 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("휴게시간분 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 연장근무여부 (OVERTIME_YN) */
	private static void checkOvertimeYn(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getOvertimeYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("연장근무여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(WsWorkPlanVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
