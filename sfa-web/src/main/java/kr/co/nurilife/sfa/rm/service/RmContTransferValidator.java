package kr.co.nurilife.sfa.rm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RmContTransferValidator.java
 * @Description : 계약이관 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     오지은         최초생성
 * @ 2020.08.22     황보람         CSR-2020-0060 페이징 오류 수정
 * @ 2024.02.10     서준호         CSR-2024-0888 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RmContTransferValidator {

	private RmContTransferValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RmContTransferVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RmContTransferVO vo) {
		List<String> errors = new ArrayList<String>();
		checkContTransferNo(vo, errors);
		checkFromAgentCd(vo, errors);
		checkToAgentCd(vo, errors);
		checkTransferDt(vo, errors);
		checkReasonCd(vo, errors);
		checkContCnt(vo, errors);
		checkPremAmt(vo, errors);
		checkCustAgreeYn(vo, errors);
		checkNoticeDt(vo, errors);
		checkTransferNm(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 이관번호 (CONT_TRANSFER_NO) */
	private static void checkContTransferNo(RmContTransferVO vo, List<String> errors) {
		String value = vo.getContTransferNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이관번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("이관번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 이전설계사 (FROM_AGENT_CD) */
	private static void checkFromAgentCd(RmContTransferVO vo, List<String> errors) {
		String value = vo.getFromAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("이전설계사 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 인수설계사 (TO_AGENT_CD) */
	private static void checkToAgentCd(RmContTransferVO vo, List<String> errors) {
		String value = vo.getToAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("인수설계사 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 이관일자 (TRANSFER_DT) */
	private static void checkTransferDt(RmContTransferVO vo, List<String> errors) {
		String value = vo.getTransferDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이관일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("이관일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 이관사유 (REASON_CD) */
	private static void checkReasonCd(RmContTransferVO vo, List<String> errors) {
		String value = vo.getReasonCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("이관사유 코드는 숫자 2자리입니다.");
		}
	}

	/** 이관계약건수 (CONT_CNT) */
	private static void checkContCnt(RmContTransferVO vo, List<String> errors) {
		String value = vo.getContCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이관계약건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이관계약건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("이관계약건수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 이관보험료금액 (PREM_AMT) */
	private static void checkPremAmt(RmContTransferVO vo, List<String> errors) {
		String value = vo.getPremAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("이관보험료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("이관보험료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("이관보험료금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 고객동의여부 (CUST_AGREE_YN) */
	private static void checkCustAgreeYn(RmContTransferVO vo, List<String> errors) {
		String value = vo.getCustAgreeYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("고객동의여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 안내일자 (NOTICE_DT) */
	private static void checkNoticeDt(RmContTransferVO vo, List<String> errors) {
		String value = vo.getNoticeDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("안내일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 이관명 (TRANSFER_NM) */
	private static void checkTransferNm(RmContTransferVO vo, List<String> errors) {
		String value = vo.getTransferNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이관명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("이관명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RmContTransferVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RmContTransferVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RmContTransferVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RmContTransferVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getNoticeDt()) && !ValidUtil.isEmpty(vo.getTransferDt()) && vo.getNoticeDt().compareTo(vo.getTransferDt()) > 0) {
			errors.add("안내일자은(는) 이관일자보다 늦을 수 없습니다.");
		}
	}
}
