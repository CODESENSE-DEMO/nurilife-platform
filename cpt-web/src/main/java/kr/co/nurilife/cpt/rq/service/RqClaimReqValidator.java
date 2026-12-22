package kr.co.nurilife.cpt.rq.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RqClaimReqValidator.java
 * @Description : 보험금청구 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     강민호         최초생성
 * @ 2019.03.06     황보람         CSR-2019-0335 화면 항목 변경
 * @ 2023.03.27     임재현         CSR-2023-0256 페이징 오류 수정
 * @ 2024.10.27     임재현         CSR-2024-0167 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RqClaimReqValidator {

	private RqClaimReqValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RqClaimReqVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RqClaimReqVO vo) {
		List<String> errors = new ArrayList<String>();
		checkClaimReqNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNo(vo, errors);
		checkInsuredNm(vo, errors);
		checkAccidentDt(vo, errors);
		checkClaimTypeCd(vo, errors);
		checkHospitalNm(vo, errors);
		checkDiseaseCd(vo, errors);
		checkClaimAmt(vo, errors);
		checkReceiveDt(vo, errors);
		checkBankCd(vo, errors);
		checkAcctNo(vo, errors);
		checkSimpleYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 청구번호 (CLAIM_REQ_NO) */
	private static void checkClaimReqNo(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getClaimReqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("청구번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("청구번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 피보험자명 (INSURED_NM) */
	private static void checkInsuredNm(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getInsuredNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("피보험자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("피보험자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 사고일자 (ACCIDENT_DT) */
	private static void checkAccidentDt(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getAccidentDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("사고일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("사고일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 청구유형 (CLAIM_TYPE_CD) */
	private static void checkClaimTypeCd(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getClaimTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("청구유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 의료기관명 (HOSPITAL_NM) */
	private static void checkHospitalNm(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getHospitalNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("의료기관명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 질병코드 (DISEASE_CD) */
	private static void checkDiseaseCd(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getDiseaseCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("질병코드 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 청구금액 (CLAIM_AMT) */
	private static void checkClaimAmt(RqClaimReqVO vo, List<String> errors) {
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

	/** 접수일자 (RECEIVE_DT) */
	private static void checkReceiveDt(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getReceiveDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("접수일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 지급은행 (BANK_CD) */
	private static void checkBankCd(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("지급은행 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 지급계좌번호 (ACCT_NO) */
	private static void checkAcctNo(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getAcctNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("지급계좌번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 간편청구여부 (SIMPLE_YN) */
	private static void checkSimpleYn(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getSimpleYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("간편청구여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RqClaimReqVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RqClaimReqVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getAccidentDt()) && !ValidUtil.isEmpty(vo.getReceiveDt()) && vo.getAccidentDt().compareTo(vo.getReceiveDt()) > 0) {
			errors.add("사고일자은(는) 접수일자보다 늦을 수 없습니다.");
		}
	}
}
