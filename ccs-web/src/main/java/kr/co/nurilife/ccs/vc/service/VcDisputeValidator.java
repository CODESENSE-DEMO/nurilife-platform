package kr.co.nurilife.ccs.vc.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : VcDisputeValidator.java
 * @Description : 분쟁조정 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     장혜린         최초생성
 * @ 2019.02.26     한승우         CSR-2019-0361 조회조건 추가
 * @ 2019.12.05     정수진         CSR-2019-0185 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class VcDisputeValidator {

	private VcDisputeValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(VcDisputeVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(VcDisputeVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDisputeNo(vo, errors);
		checkComplaintNo(vo, errors);
		checkApplyDt(vo, errors);
		checkApplicantNm(vo, errors);
		checkDisputeTypeCd(vo, errors);
		checkClaimAmt(vo, errors);
		checkMediateAmt(vo, errors);
		checkMediateDt(vo, errors);
		checkAcceptYn(vo, errors);
		checkLawsuitYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 분쟁번호 (DISPUTE_NO) */
	private static void checkDisputeNo(VcDisputeVO vo, List<String> errors) {
		String value = vo.getDisputeNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("분쟁번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("분쟁번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 민원번호 (COMPLAINT_NO) */
	private static void checkComplaintNo(VcDisputeVO vo, List<String> errors) {
		String value = vo.getComplaintNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("민원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 신청일자 (APPLY_DT) */
	private static void checkApplyDt(VcDisputeVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 신청인명 (APPLICANT_NM) */
	private static void checkApplicantNm(VcDisputeVO vo, List<String> errors) {
		String value = vo.getApplicantNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청인명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("신청인명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 분쟁유형 (DISPUTE_TYPE_CD) */
	private static void checkDisputeTypeCd(VcDisputeVO vo, List<String> errors) {
		String value = vo.getDisputeTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("분쟁유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 청구금액 (CLAIM_AMT) */
	private static void checkClaimAmt(VcDisputeVO vo, List<String> errors) {
		String value = vo.getClaimAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("청구금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("청구금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("청구금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 조정금액 (MEDIATE_AMT) */
	private static void checkMediateAmt(VcDisputeVO vo, List<String> errors) {
		String value = vo.getMediateAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("조정금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("조정금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("조정금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 조정일자 (MEDIATE_DT) */
	private static void checkMediateDt(VcDisputeVO vo, List<String> errors) {
		String value = vo.getMediateDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("조정일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 수락여부 (ACCEPT_YN) */
	private static void checkAcceptYn(VcDisputeVO vo, List<String> errors) {
		String value = vo.getAcceptYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("수락여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 소송진행여부 (LAWSUIT_YN) */
	private static void checkLawsuitYn(VcDisputeVO vo, List<String> errors) {
		String value = vo.getLawsuitYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("소송진행여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(VcDisputeVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(VcDisputeVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(VcDisputeVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(VcDisputeVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getMediateAmt()).compareTo(AmtUtil.toDec(vo.getClaimAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (조정금액 ≤ 청구금액)");
		}
		if (!ValidUtil.isEmpty(vo.getApplyDt()) && !ValidUtil.isEmpty(vo.getMediateDt()) && vo.getApplyDt().compareTo(vo.getMediateDt()) > 0) {
			errors.add("신청일자은(는) 조정일자보다 늦을 수 없습니다.");
		}
	}
}
