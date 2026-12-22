package kr.co.nurilife.ccs.ct.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CtKnowledgeValidator.java
 * @Description : 지식정보 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     오지은         최초생성
 * @ 2018.02.13     오지은         CSR-2018-0018 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CtKnowledgeValidator {

	private CtKnowledgeValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CtKnowledgeVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CtKnowledgeVO vo) {
		List<String> errors = new ArrayList<String>();
		checkKnowNo(vo, errors);
		checkKnowNm(vo, errors);
		checkCategoryCd(vo, errors);
		checkKnowCn(vo, errors);
		checkWriterId(vo, errors);
		checkWriteDt(vo, errors);
		checkExpireDt(vo, errors);
		checkViewCnt(vo, errors);
		checkRecommendCnt(vo, errors);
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

	/** 지식번호 (KNOW_NO) */
	private static void checkKnowNo(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getKnowNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("지식번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("지식번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 지식제목 (KNOW_NM) */
	private static void checkKnowNm(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getKnowNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("지식제목은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("지식제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 분류 (CATEGORY_CD) */
	private static void checkCategoryCd(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getCategoryCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("분류 코드는 숫자 2자리입니다.");
		}
	}

	/** 지식내용 (KNOW_CN) */
	private static void checkKnowCn(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getKnowCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4000) {
			errors.add("지식내용 값이 너무 깁니다. (최대 4000바이트)");
		}
	}

	/** 작성자ID (WRITER_ID) */
	private static void checkWriterId(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getWriterId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("작성자ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 작성일자 (WRITE_DT) */
	private static void checkWriteDt(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getWriteDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("작성일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("작성일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 만료일자 (EXPIRE_DT) */
	private static void checkExpireDt(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("만료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 조회수 (VIEW_CNT) */
	private static void checkViewCnt(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getViewCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("조회수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("조회수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("조회수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 추천수 (RECOMMEND_CNT) */
	private static void checkRecommendCnt(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getRecommendCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("추천수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("추천수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("추천수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 공개여부 (OPEN_YN) */
	private static void checkOpenYn(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getOpenYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("공개여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CtKnowledgeVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CtKnowledgeVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getWriteDt()) && !ValidUtil.isEmpty(vo.getExpireDt()) && vo.getWriteDt().compareTo(vo.getExpireDt()) > 0) {
			errors.add("작성일자은(는) 만료일자보다 늦을 수 없습니다.");
		}
		if (AmtUtil.toDec(vo.getRecommendCnt()).compareTo(AmtUtil.toDec(vo.getViewCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (추천수 ≤ 조회수)");
		}
	}
}
