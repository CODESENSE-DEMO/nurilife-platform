package kr.co.nurilife.cpt.rq.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RqInquiryValidator.java
 * @Description : 온라인문의 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     장혜린         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RqInquiryValidator {

	private RqInquiryValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RqInquiryVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RqInquiryVO vo) {
		List<String> errors = new ArrayList<String>();
		checkInquiryNo(vo, errors);
		checkMemberNo(vo, errors);
		checkMemberNm(vo, errors);
		checkInquiryTypeCd(vo, errors);
		checkInquiryNm(vo, errors);
		checkInquiryCn(vo, errors);
		checkInquiryDt(vo, errors);
		checkAnswerDt(vo, errors);
		checkAnswerCn(vo, errors);
		checkSatisfyScore(vo, errors);
		checkSecretYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 문의번호 (INQUIRY_NO) */
	private static void checkInquiryNo(RqInquiryVO vo, List<String> errors) {
		String value = vo.getInquiryNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("문의번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("문의번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(RqInquiryVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(RqInquiryVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 문의유형 (INQUIRY_TYPE_CD) */
	private static void checkInquiryTypeCd(RqInquiryVO vo, List<String> errors) {
		String value = vo.getInquiryTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("문의유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 문의제목 (INQUIRY_NM) */
	private static void checkInquiryNm(RqInquiryVO vo, List<String> errors) {
		String value = vo.getInquiryNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("문의제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 문의내용 (INQUIRY_CN) */
	private static void checkInquiryCn(RqInquiryVO vo, List<String> errors) {
		String value = vo.getInquiryCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4000) {
			errors.add("문의내용 값이 너무 깁니다. (최대 4000바이트)");
		}
	}

	/** 문의일자 (INQUIRY_DT) */
	private static void checkInquiryDt(RqInquiryVO vo, List<String> errors) {
		String value = vo.getInquiryDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("문의일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("문의일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 답변일자 (ANSWER_DT) */
	private static void checkAnswerDt(RqInquiryVO vo, List<String> errors) {
		String value = vo.getAnswerDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("답변일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 답변내용 (ANSWER_CN) */
	private static void checkAnswerCn(RqInquiryVO vo, List<String> errors) {
		String value = vo.getAnswerCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4000) {
			errors.add("답변내용 값이 너무 깁니다. (최대 4000바이트)");
		}
	}

	/** 만족도점수 (SATISFY_SCORE) */
	private static void checkSatisfyScore(RqInquiryVO vo, List<String> errors) {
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

	/** 비밀글여부 (SECRET_YN) */
	private static void checkSecretYn(RqInquiryVO vo, List<String> errors) {
		String value = vo.getSecretYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("비밀글여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RqInquiryVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RqInquiryVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RqInquiryVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RqInquiryVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getInquiryDt()) && !ValidUtil.isEmpty(vo.getAnswerDt()) && vo.getInquiryDt().compareTo(vo.getAnswerDt()) > 0) {
			errors.add("문의일자은(는) 답변일자보다 늦을 수 없습니다.");
		}
	}
}
