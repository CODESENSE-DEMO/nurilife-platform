package kr.co.nurilife.cpt.bd.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : BdNoticeValidator.java
 * @Description : 공지사항 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     김성훈         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class BdNoticeValidator {

	private BdNoticeValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(BdNoticeVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(BdNoticeVO vo) {
		List<String> errors = new ArrayList<String>();
		checkNoticeNo(vo, errors);
		checkNoticeNm(vo, errors);
		checkNoticeCn(vo, errors);
		checkNoticeTypeCd(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkViewCnt(vo, errors);
		checkTopYn(vo, errors);
		checkPopupYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 공지번호 (NOTICE_NO) */
	private static void checkNoticeNo(BdNoticeVO vo, List<String> errors) {
		String value = vo.getNoticeNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("공지번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("공지번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 공지제목 (NOTICE_NM) */
	private static void checkNoticeNm(BdNoticeVO vo, List<String> errors) {
		String value = vo.getNoticeNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("공지제목은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("공지제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 공지내용 (NOTICE_CN) */
	private static void checkNoticeCn(BdNoticeVO vo, List<String> errors) {
		String value = vo.getNoticeCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4000) {
			errors.add("공지내용 값이 너무 깁니다. (최대 4000바이트)");
		}
	}

	/** 공지유형 (NOTICE_TYPE_CD) */
	private static void checkNoticeTypeCd(BdNoticeVO vo, List<String> errors) {
		String value = vo.getNoticeTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("공지유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 게시시작일자 (START_DT) */
	private static void checkStartDt(BdNoticeVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("게시시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("게시시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 게시종료일자 (END_DT) */
	private static void checkEndDt(BdNoticeVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("게시종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 조회수 (VIEW_CNT) */
	private static void checkViewCnt(BdNoticeVO vo, List<String> errors) {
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

	/** 상단고정여부 (TOP_YN) */
	private static void checkTopYn(BdNoticeVO vo, List<String> errors) {
		String value = vo.getTopYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("상단고정여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 팝업여부 (POPUP_YN) */
	private static void checkPopupYn(BdNoticeVO vo, List<String> errors) {
		String value = vo.getPopupYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("팝업여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(BdNoticeVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(BdNoticeVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(BdNoticeVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(BdNoticeVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("게시시작일자은(는) 게시종료일자보다 늦을 수 없습니다.");
		}
	}
}
