package kr.co.nurilife.ccs.cb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CbIvrFlowValidator.java
 * @Description : ARS시나리오 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     윤태식         최초생성
 * @ 2023.08.09     정수진         CSR-2023-0369 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CbIvrFlowValidator {

	private CbIvrFlowValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CbIvrFlowVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CbIvrFlowVO vo) {
		List<String> errors = new ArrayList<String>();
		checkIvrFlowNo(vo, errors);
		checkIvrFlowNm(vo, errors);
		checkVersionNo(vo, errors);
		checkApplyStartDt(vo, errors);
		checkApplyEndDt(vo, errors);
		checkNodeCnt(vo, errors);
		checkTimeoutSec(vo, errors);
		checkMaxRetryCnt(vo, errors);
		checkHolidayYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 시나리오번호 (IVR_FLOW_NO) */
	private static void checkIvrFlowNo(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getIvrFlowNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시나리오번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("시나리오번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 시나리오명 (IVR_FLOW_NM) */
	private static void checkIvrFlowNm(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getIvrFlowNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시나리오명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("시나리오명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 버전 (VERSION_NO) */
	private static void checkVersionNo(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getVersionNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("버전 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 적용시작일자 (APPLY_START_DT) */
	private static void checkApplyStartDt(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getApplyStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 적용종료일자 (APPLY_END_DT) */
	private static void checkApplyEndDt(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getApplyEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 노드수 (NODE_CNT) */
	private static void checkNodeCnt(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getNodeCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("노드수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("노드수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("노드수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 제한시간초 (TIMEOUT_SEC) */
	private static void checkTimeoutSec(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getTimeoutSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("제한시간초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("제한시간초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("제한시간초 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 최대재시도횟수 (MAX_RETRY_CNT) */
	private static void checkMaxRetryCnt(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getMaxRetryCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("최대재시도횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("최대재시도횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 2) {
			errors.add("최대재시도횟수 값은 2자리를 넘을 수 없습니다.");
		}
	}

	/** 휴일적용여부 (HOLIDAY_YN) */
	private static void checkHolidayYn(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getHolidayYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("휴일적용여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CbIvrFlowVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CbIvrFlowVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getApplyStartDt()) && !ValidUtil.isEmpty(vo.getApplyEndDt()) && vo.getApplyStartDt().compareTo(vo.getApplyEndDt()) > 0) {
			errors.add("적용시작일자은(는) 적용종료일자보다 늦을 수 없습니다.");
		}
	}
}
