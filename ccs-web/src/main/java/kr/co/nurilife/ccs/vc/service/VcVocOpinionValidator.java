package kr.co.nurilife.ccs.vc.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : VcVocOpinionValidator.java
 * @Description : 고객의소리 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class VcVocOpinionValidator {

	private VcVocOpinionValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(VcVocOpinionVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(VcVocOpinionVO vo) {
		List<String> errors = new ArrayList<String>();
		checkVocNo(vo, errors);
		checkReceiveDt(vo, errors);
		checkCustNm(vo, errors);
		checkVocTypeCd(vo, errors);
		checkVocNm(vo, errors);
		checkVocCn(vo, errors);
		checkSatisfyScore(vo, errors);
		checkDeptCd(vo, errors);
		checkReplyDt(vo, errors);
		checkOpenYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 의견번호 (VOC_NO) */
	private static void checkVocNo(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getVocNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("의견번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("의견번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 접수일자 (RECEIVE_DT) */
	private static void checkReceiveDt(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getReceiveDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("접수일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("접수일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 의견유형 (VOC_TYPE_CD) */
	private static void checkVocTypeCd(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getVocTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("의견유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 의견제목 (VOC_NM) */
	private static void checkVocNm(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getVocNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("의견제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 의견내용 (VOC_CN) */
	private static void checkVocCn(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getVocCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 2000) {
			errors.add("의견내용 값이 너무 깁니다. (최대 2000바이트)");
		}
	}

	/** 만족도점수 (SATISFY_SCORE) */
	private static void checkSatisfyScore(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getSatisfyScore();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("만족도점수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("만족도점수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("만족도점수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 담당부서 (DEPT_CD) */
	private static void checkDeptCd(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getDeptCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("담당부서 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 답변일자 (REPLY_DT) */
	private static void checkReplyDt(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getReplyDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("답변일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 공개여부 (OPEN_YN) */
	private static void checkOpenYn(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getOpenYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("공개여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(VcVocOpinionVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(VcVocOpinionVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getReceiveDt()) && !ValidUtil.isEmpty(vo.getReplyDt()) && vo.getReceiveDt().compareTo(vo.getReplyDt()) > 0) {
			errors.add("접수일자은(는) 답변일자보다 늦을 수 없습니다.");
		}
	}
}
