package kr.co.nurilife.cpt.rq.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RqReservationValidator.java
 * @Description : 상담예약 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     박지영         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RqReservationValidator {

	private RqReservationValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RqReservationVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RqReservationVO vo) {
		List<String> errors = new ArrayList<String>();
		checkReserveNo(vo, errors);
		checkMemberNo(vo, errors);
		checkMemberNm(vo, errors);
		checkBranchCd(vo, errors);
		checkReserveDt(vo, errors);
		checkReserveTm(vo, errors);
		checkConsultTypeCd(vo, errors);
		checkTelNo(vo, errors);
		checkVisitYn(vo, errors);
		checkNoShowCnt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 예약번호 (RESERVE_NO) */
	private static void checkReserveNo(RqReservationVO vo, List<String> errors) {
		String value = vo.getReserveNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예약번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("예약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(RqReservationVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(RqReservationVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 지점코드 (BRANCH_CD) */
	private static void checkBranchCd(RqReservationVO vo, List<String> errors) {
		String value = vo.getBranchCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("지점코드 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 예약일자 (RESERVE_DT) */
	private static void checkReserveDt(RqReservationVO vo, List<String> errors) {
		String value = vo.getReserveDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("예약일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("예약일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 예약시각 (RESERVE_TM) */
	private static void checkReserveTm(RqReservationVO vo, List<String> errors) {
		String value = vo.getReserveTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("예약시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("예약시각 시각이 올바르지 않습니다.");
		}
	}

	/** 상담유형 (CONSULT_TYPE_CD) */
	private static void checkConsultTypeCd(RqReservationVO vo, List<String> errors) {
		String value = vo.getConsultTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상담유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 연락처 (TEL_NO) */
	private static void checkTelNo(RqReservationVO vo, List<String> errors) {
		String value = vo.getTelNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("연락처 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("연락처 형식이 올바르지 않습니다.");
		}
	}

	/** 방문여부 (VISIT_YN) */
	private static void checkVisitYn(RqReservationVO vo, List<String> errors) {
		String value = vo.getVisitYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("방문여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 미방문횟수 (NO_SHOW_CNT) */
	private static void checkNoShowCnt(RqReservationVO vo, List<String> errors) {
		String value = vo.getNoShowCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("미방문횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("미방문횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("미방문횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RqReservationVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RqReservationVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RqReservationVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
