package kr.co.nurilife.sfa.cm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CmEventValidator.java
 * @Description : 고객이벤트 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     오지은         최초생성
 * @ 2023.02.10     권혁진         CSR-2023-0281 상품 개정 반영
 * @ 2023.03.08     강민호         CSR-2023-0185 검색조건 기본값 변경
 * @ 2024.07.27     윤태식         CSR-2024-0006 권한 체크 추가
 * @ 2024.08.21     서준호         CSR-2024-0498 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CmEventValidator {

	private CmEventValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CmEventVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CmEventVO vo) {
		List<String> errors = new ArrayList<String>();
		checkEventNo(vo, errors);
		checkEventNm(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkWinnerCnt(vo, errors);
		checkGiftNm(vo, errors);
		checkGiftAmt(vo, errors);
		checkApplyCnt(vo, errors);
		checkAnnounceDt(vo, errors);
		checkTaxYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 이벤트번호 (EVENT_NO) */
	private static void checkEventNo(CmEventVO vo, List<String> errors) {
		String value = vo.getEventNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이벤트번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("이벤트번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 이벤트명 (EVENT_NM) */
	private static void checkEventNm(CmEventVO vo, List<String> errors) {
		String value = vo.getEventNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이벤트명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("이벤트명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 시작일자 (START_DT) */
	private static void checkStartDt(CmEventVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 종료일자 (END_DT) */
	private static void checkEndDt(CmEventVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 당첨자수 (WINNER_CNT) */
	private static void checkWinnerCnt(CmEventVO vo, List<String> errors) {
		String value = vo.getWinnerCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("당첨자수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("당첨자수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("당첨자수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 경품명 (GIFT_NM) */
	private static void checkGiftNm(CmEventVO vo, List<String> errors) {
		String value = vo.getGiftNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("경품명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 경품금액 (GIFT_AMT) */
	private static void checkGiftAmt(CmEventVO vo, List<String> errors) {
		String value = vo.getGiftAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("경품금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("경품금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 10) {
			errors.add("경품금액 값은 10자리를 넘을 수 없습니다.");
		}
	}

	/** 응모자수 (APPLY_CNT) */
	private static void checkApplyCnt(CmEventVO vo, List<String> errors) {
		String value = vo.getApplyCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("응모자수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("응모자수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("응모자수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 발표일자 (ANNOUNCE_DT) */
	private static void checkAnnounceDt(CmEventVO vo, List<String> errors) {
		String value = vo.getAnnounceDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발표일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 제세공과금대상여부 (TAX_YN) */
	private static void checkTaxYn(CmEventVO vo, List<String> errors) {
		String value = vo.getTaxYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("제세공과금대상여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CmEventVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CmEventVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CmEventVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CmEventVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("시작일자은(는) 종료일자보다 늦을 수 없습니다.");
		}
		if (!ValidUtil.isEmpty(vo.getEndDt()) && !ValidUtil.isEmpty(vo.getAnnounceDt()) && vo.getEndDt().compareTo(vo.getAnnounceDt()) > 0) {
			errors.add("종료일자은(는) 발표일자보다 늦을 수 없습니다.");
		}
		if (AmtUtil.toDec(vo.getWinnerCnt()).compareTo(AmtUtil.toDec(vo.getApplyCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (당첨자수 ≤ 응모자수)");
		}
	}
}
