package kr.co.nurilife.ccs.ws.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : WsSkillGroupValidator.java
 * @Description : 스킬그룹 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     황보람         최초생성
 * @ 2014.01.12     박지영         CSR-2014-0801 화면 항목 변경
 * @ 2021.08.28     김성훈         CSR-2021-0765 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class WsSkillGroupValidator {

	private WsSkillGroupValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(WsSkillGroupVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(WsSkillGroupVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSkillNo(vo, errors);
		checkSkillNm(vo, errors);
		checkSkillTypeCd(vo, errors);
		checkPriorityNo(vo, errors);
		checkAgentCnt(vo, errors);
		checkSlaSec(vo, errors);
		checkTargetRate(vo, errors);
		checkOverflowSkillNo(vo, errors);
		checkApplyDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 스킬번호 (SKILL_NO) */
	private static void checkSkillNo(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getSkillNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("스킬번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("스킬번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 스킬명 (SKILL_NM) */
	private static void checkSkillNm(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getSkillNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("스킬명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("스킬명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 스킬유형 (SKILL_TYPE_CD) */
	private static void checkSkillTypeCd(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getSkillTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("스킬유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 우선순위 (PRIORITY_NO) */
	private static void checkPriorityNo(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getPriorityNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("우선순위 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("우선순위 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("우선순위 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 상담원수 (AGENT_CNT) */
	private static void checkAgentCnt(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getAgentCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("상담원수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("상담원수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("상담원수 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 목표응답초 (SLA_SEC) */
	private static void checkSlaSec(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getSlaSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("목표응답초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("목표응답초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("목표응답초 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 목표응대율 (TARGET_RATE) */
	private static void checkTargetRate(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getTargetRate();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("목표응대율 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("목표응대율 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().compareTo(new BigDecimal("999999")) > 0) {
			errors.add("목표응대율 값이 허용 범위를 넘습니다.");
		}
	}

	/** 초과전환스킬 (OVERFLOW_SKILL_NO) */
	private static void checkOverflowSkillNo(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getOverflowSkillNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("초과전환스킬 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 적용일자 (APPLY_DT) */
	private static void checkApplyDt(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(WsSkillGroupVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
