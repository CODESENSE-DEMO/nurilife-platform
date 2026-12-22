package kr.co.nurilife.sfa.ac.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : AcCustNoteValidator.java
 * @Description : 고객메모 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     최동욱         최초생성
 * @ 2016.01.13     윤태식         CSR-2016-0665 화면 항목 변경
 * @ 2017.04.24     이정민         CSR-2017-0841 개인정보 마스킹 적용
 * @ 2023.05.24     박지영         CSR-2023-0491 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class AcCustNoteValidator {

	private AcCustNoteValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(AcCustNoteVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(AcCustNoteVO vo) {
		List<String> errors = new ArrayList<String>();
		checkNoteNo(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkAgentCd(vo, errors);
		checkNoteDt(vo, errors);
		checkNoteTypeCd(vo, errors);
		checkNoteCn(vo, errors);
		checkImportantYn(vo, errors);
		checkFollowUpDt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 메모번호 (NOTE_NO) */
	private static void checkNoteNo(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getNoteNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("메모번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("메모번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 작성설계사 (AGENT_CD) */
	private static void checkAgentCd(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("작성설계사 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 작성일자 (NOTE_DT) */
	private static void checkNoteDt(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getNoteDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("작성일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("작성일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 메모유형 (NOTE_TYPE_CD) */
	private static void checkNoteTypeCd(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getNoteTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("메모유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 메모내용 (NOTE_CN) */
	private static void checkNoteCn(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getNoteCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 2000) {
			errors.add("메모내용 값이 너무 깁니다. (최대 2000바이트)");
		}
	}

	/** 중요여부 (IMPORTANT_YN) */
	private static void checkImportantYn(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getImportantYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("중요여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 후속조치일자 (FOLLOW_UP_DT) */
	private static void checkFollowUpDt(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getFollowUpDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("후속조치일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(AcCustNoteVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(AcCustNoteVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getNoteDt()) && !ValidUtil.isEmpty(vo.getFollowUpDt()) && vo.getNoteDt().compareTo(vo.getFollowUpDt()) > 0) {
			errors.add("작성일자은(는) 후속조치일자보다 늦을 수 없습니다.");
		}
	}
}
