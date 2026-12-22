package kr.co.nurilife.cpt.bd.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : BdFaqValidator.java
 * @Description : 자주묻는질문 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     이정민         최초생성
 * @ 2019.03.07     오지은         CSR-2019-0492 성능 개선(인덱스 힌트 추가)
 * @ 2019.09.13     최동욱         CSR-2019-0851 컬럼 추가에 따른 수정
 * @ 2020.02.07     강민호         CSR-2020-0351 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class BdFaqValidator {

	private BdFaqValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(BdFaqVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(BdFaqVO vo) {
		List<String> errors = new ArrayList<String>();
		checkFaqNo(vo, errors);
		checkFaqNm(vo, errors);
		checkAnswerCn(vo, errors);
		checkCategoryCd(vo, errors);
		checkSortOrdr(vo, errors);
		checkViewCnt(vo, errors);
		checkHelpfulCnt(vo, errors);
		checkApplyDt(vo, errors);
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

	/** FAQ번호 (FAQ_NO) */
	private static void checkFaqNo(BdFaqVO vo, List<String> errors) {
		String value = vo.getFaqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("FAQ번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("FAQ번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 질문 (FAQ_NM) */
	private static void checkFaqNm(BdFaqVO vo, List<String> errors) {
		String value = vo.getFaqNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("질문은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("질문 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 답변 (ANSWER_CN) */
	private static void checkAnswerCn(BdFaqVO vo, List<String> errors) {
		String value = vo.getAnswerCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4000) {
			errors.add("답변 값이 너무 깁니다. (최대 4000바이트)");
		}
	}

	/** 분류 (CATEGORY_CD) */
	private static void checkCategoryCd(BdFaqVO vo, List<String> errors) {
		String value = vo.getCategoryCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("분류 코드는 숫자 2자리입니다.");
		}
	}

	/** 정렬순서 (SORT_ORDR) */
	private static void checkSortOrdr(BdFaqVO vo, List<String> errors) {
		String value = vo.getSortOrdr();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("정렬순서 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("정렬순서 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 4) {
			errors.add("정렬순서 값은 4자리를 넘을 수 없습니다.");
		}
	}

	/** 조회수 (VIEW_CNT) */
	private static void checkViewCnt(BdFaqVO vo, List<String> errors) {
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

	/** 도움됨수 (HELPFUL_CNT) */
	private static void checkHelpfulCnt(BdFaqVO vo, List<String> errors) {
		String value = vo.getHelpfulCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("도움됨수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("도움됨수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("도움됨수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 게시일자 (APPLY_DT) */
	private static void checkApplyDt(BdFaqVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("게시일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("게시일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 공개여부 (OPEN_YN) */
	private static void checkOpenYn(BdFaqVO vo, List<String> errors) {
		String value = vo.getOpenYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("공개여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(BdFaqVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(BdFaqVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(BdFaqVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(BdFaqVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getHelpfulCnt()).compareTo(AmtUtil.toDec(vo.getViewCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (도움됨수 ≤ 조회수)");
		}
	}
}
