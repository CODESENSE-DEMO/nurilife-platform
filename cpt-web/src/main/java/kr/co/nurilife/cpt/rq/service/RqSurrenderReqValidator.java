package kr.co.nurilife.cpt.rq.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RqSurrenderReqValidator.java
 * @Description : 해약신청 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     박지영         최초생성
 * @ 2022.02.03     정수진         CSR-2022-0511 페이징 오류 수정
 * @ 2022.03.25     최동욱         CSR-2022-0814 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RqSurrenderReqValidator {

	private RqSurrenderReqValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RqSurrenderReqVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RqSurrenderReqVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSurrReqNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNm(vo, errors);
		checkReqDt(vo, errors);
		checkSurrTypeCd(vo, errors);
		checkReasonCd(vo, errors);
		checkSurrenderAmt(vo, errors);
		checkTaxAmt(vo, errors);
		checkPayDueDt(vo, errors);
		checkRetentionYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 해약신청번호 (SURR_REQ_NO) */
	private static void checkSurrReqNo(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getSurrReqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("해약신청번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("해약신청번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 신청일자 (REQ_DT) */
	private static void checkReqDt(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 해약구분 (SURR_TYPE_CD) */
	private static void checkSurrTypeCd(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getSurrTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("해약구분 코드는 숫자 2자리입니다.");
		}
	}

	/** 해약사유 (REASON_CD) */
	private static void checkReasonCd(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getReasonCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("해약사유 코드는 숫자 2자리입니다.");
		}
	}

	/** 환급금액 (SURRENDER_AMT) */
	private static void checkSurrenderAmt(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getSurrenderAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("환급금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("환급금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("환급금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 원천세금액 (TAX_AMT) */
	private static void checkTaxAmt(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getTaxAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("원천세금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("원천세금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("원천세금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 지급예정일자 (PAY_DUE_DT) */
	private static void checkPayDueDt(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getPayDueDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("지급예정일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 유지권유동의여부 (RETENTION_YN) */
	private static void checkRetentionYn(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getRetentionYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("유지권유동의여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RqSurrenderReqVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RqSurrenderReqVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getTaxAmt()).compareTo(AmtUtil.toDec(vo.getSurrenderAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (원천세금액 ≤ 환급금액)");
		}
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getPayDueDt()) && vo.getReqDt().compareTo(vo.getPayDueDt()) > 0) {
			errors.add("신청일자은(는) 지급예정일자보다 늦을 수 없습니다.");
		}
	}
}
