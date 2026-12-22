package kr.co.nurilife.ccs.cb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CbCallbackValidator.java
 * @Description : 콜백 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     한승우         최초생성
 * @ 2014.03.10     한승우         CSR-2014-0696 불필요 로그 정리
 * @ 2016.03.10     임재현         CSR-2016-0695 금감원 지적사항 반영
 * @ 2019.06.21     한승우         CSR-2019-0541 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CbCallbackValidator {

	private CbCallbackValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CbCallbackVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CbCallbackVO vo) {
		List<String> errors = new ArrayList<String>();
		checkCallbackNo(vo, errors);
		checkReqDt(vo, errors);
		checkReqTm(vo, errors);
		checkCustNm(vo, errors);
		checkTelNo(vo, errors);
		checkHopeDt(vo, errors);
		checkHopeTm(vo, errors);
		checkReasonCd(vo, errors);
		checkTryCnt(vo, errors);
		checkAgentId(vo, errors);
		checkPriorityCd(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 콜백번호 (CALLBACK_NO) */
	private static void checkCallbackNo(CbCallbackVO vo, List<String> errors) {
		String value = vo.getCallbackNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("콜백번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("콜백번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 요청일자 (REQ_DT) */
	private static void checkReqDt(CbCallbackVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("요청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("요청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 요청시각 (REQ_TM) */
	private static void checkReqTm(CbCallbackVO vo, List<String> errors) {
		String value = vo.getReqTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("요청시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("요청시각 시각이 올바르지 않습니다.");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(CbCallbackVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 전화번호 (TEL_NO) */
	private static void checkTelNo(CbCallbackVO vo, List<String> errors) {
		String value = vo.getTelNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("전화번호 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("전화번호 형식이 올바르지 않습니다.");
		}
	}

	/** 희망일자 (HOPE_DT) */
	private static void checkHopeDt(CbCallbackVO vo, List<String> errors) {
		String value = vo.getHopeDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("희망일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 희망시각 (HOPE_TM) */
	private static void checkHopeTm(CbCallbackVO vo, List<String> errors) {
		String value = vo.getHopeTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("희망시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("희망시각 시각이 올바르지 않습니다.");
		}
	}

	/** 콜백사유 (REASON_CD) */
	private static void checkReasonCd(CbCallbackVO vo, List<String> errors) {
		String value = vo.getReasonCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("콜백사유 코드는 숫자 2자리입니다.");
		}
	}

	/** 시도횟수 (TRY_CNT) */
	private static void checkTryCnt(CbCallbackVO vo, List<String> errors) {
		String value = vo.getTryCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("시도횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("시도횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("시도횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 상담원ID (AGENT_ID) */
	private static void checkAgentId(CbCallbackVO vo, List<String> errors) {
		String value = vo.getAgentId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("상담원ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 우선순위 (PRIORITY_CD) */
	private static void checkPriorityCd(CbCallbackVO vo, List<String> errors) {
		String value = vo.getPriorityCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 1) {
			errors.add("우선순위 코드는 숫자 1자리입니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CbCallbackVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CbCallbackVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CbCallbackVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CbCallbackVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getHopeDt()) && vo.getReqDt().compareTo(vo.getHopeDt()) > 0) {
			errors.add("요청일자은(는) 희망일자보다 늦을 수 없습니다.");
		}
	}
}
