package kr.co.nurilife.dws.rp.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : RpSubscriptionValidator.java
 * @Description : 보고서구독 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     박지영         최초생성
 * @ 2018.08.08     강민호         CSR-2018-0797 금감원 지적사항 반영
 * @ 2020.02.04     정수진         CSR-2020-0185 불필요 로그 정리
 * @ 2021.03.22     최동욱         CSR-2021-0838 화면 항목 변경
 * @ 2022.09.05     박지영         CSR-2022-0130 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RpSubscriptionValidator {

	private RpSubscriptionValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(RpSubscriptionVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(RpSubscriptionVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSubscNo(vo, errors);
		checkReportNo(vo, errors);
		checkUserId(vo, errors);
		checkUserNm(vo, errors);
		checkChannelCd(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkSendTm(vo, errors);
		checkFormatCd(vo, errors);
		checkSendCnt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 구독번호 (SUBSC_NO) */
	private static void checkSubscNo(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getSubscNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("구독번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("구독번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 보고서번호 (REPORT_NO) */
	private static void checkReportNo(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getReportNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("보고서번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 구독자ID (USER_ID) */
	private static void checkUserId(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("구독자ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 구독자명 (USER_NM) */
	private static void checkUserNm(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getUserNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("구독자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("구독자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 수신채널 (CHANNEL_CD) */
	private static void checkChannelCd(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getChannelCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("수신채널 코드는 숫자 2자리입니다.");
		}
	}

	/** 시작일자 (START_DT) */
	private static void checkStartDt(RpSubscriptionVO vo, List<String> errors) {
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
	private static void checkEndDt(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 발송시각 (SEND_TM) */
	private static void checkSendTm(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getSendTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 4) {
			errors.add("발송시각 값이 너무 깁니다. (최대 4바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("발송시각 시각이 올바르지 않습니다.");
		}
	}

	/** 파일형식 (FORMAT_CD) */
	private static void checkFormatCd(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getFormatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("파일형식 코드는 숫자 2자리입니다.");
		}
	}

	/** 발송횟수 (SEND_CNT) */
	private static void checkSendCnt(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getSendCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("발송횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("발송횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("발송횟수 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(RpSubscriptionVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(RpSubscriptionVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("시작일자은(는) 종료일자보다 늦을 수 없습니다.");
		}
	}
}
