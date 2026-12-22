package kr.co.nurilife.ccs.ct.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CtJobRequestValidator.java
 * @Description : 업무의뢰 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     조은비         최초생성
 * @ 2019.11.20     최동욱         CSR-2019-0637 신규 상품 대응
 * @ 2020.04.20     서준호         CSR-2020-0441 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CtJobRequestValidator {

	private CtJobRequestValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CtJobRequestVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CtJobRequestVO vo) {
		List<String> errors = new ArrayList<String>();
		checkJobReqNo(vo, errors);
		checkReqDt(vo, errors);
		checkReqDeptCd(vo, errors);
		checkProcDeptCd(vo, errors);
		checkJobReqNm(vo, errors);
		checkJobTypeCd(vo, errors);
		checkDueDt(vo, errors);
		checkFinishDt(vo, errors);
		checkUrgentYn(vo, errors);
		checkDelayDays(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 의뢰번호 (JOB_REQ_NO) */
	private static void checkJobReqNo(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getJobReqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("의뢰번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("의뢰번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 의뢰일자 (REQ_DT) */
	private static void checkReqDt(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("의뢰일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("의뢰일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 의뢰부서 (REQ_DEPT_CD) */
	private static void checkReqDeptCd(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getReqDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("의뢰부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 처리부서 (PROC_DEPT_CD) */
	private static void checkProcDeptCd(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getProcDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("처리부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 의뢰제목 (JOB_REQ_NM) */
	private static void checkJobReqNm(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getJobReqNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("의뢰제목은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("의뢰제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 업무유형 (JOB_TYPE_CD) */
	private static void checkJobTypeCd(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getJobTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("업무유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리기한일자 (DUE_DT) */
	private static void checkDueDt(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getDueDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("처리기한일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 완료일자 (FINISH_DT) */
	private static void checkFinishDt(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getFinishDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("완료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 긴급여부 (URGENT_YN) */
	private static void checkUrgentYn(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getUrgentYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("긴급여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 지연일수 (DELAY_DAYS) */
	private static void checkDelayDays(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getDelayDays();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지연일수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지연일수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("지연일수 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CtJobRequestVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CtJobRequestVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getDueDt()) && vo.getReqDt().compareTo(vo.getDueDt()) > 0) {
			errors.add("의뢰일자은(는) 처리기한일자보다 늦을 수 없습니다.");
		}
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getFinishDt()) && vo.getReqDt().compareTo(vo.getFinishDt()) > 0) {
			errors.add("의뢰일자은(는) 완료일자보다 늦을 수 없습니다.");
		}
	}
}
