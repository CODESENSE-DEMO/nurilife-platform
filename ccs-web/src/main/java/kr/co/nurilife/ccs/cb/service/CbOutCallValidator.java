package kr.co.nurilife.ccs.cb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : CbOutCallValidator.java
 * @Description : 아웃바운드콜 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     권혁진         최초생성
 * @ 2015.07.16     서준호         CSR-2015-0047 상품 개정 반영
 * @ 2017.07.23     이정민         CSR-2017-0453 조회조건 추가
 * @ 2023.10.12     서준호         CSR-2023-0819 상품 개정 반영
 * @ 2024.09.04     김성훈         CSR-2024-0665 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class CbOutCallValidator {

	private CbOutCallValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(CbOutCallVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(CbOutCallVO vo) {
		List<String> errors = new ArrayList<String>();
		checkOutCallNo(vo, errors);
		checkCallDt(vo, errors);
		checkCampNo(vo, errors);
		checkCustNo(vo, errors);
		checkCustNm(vo, errors);
		checkTelNo(vo, errors);
		checkTryCnt(vo, errors);
		checkTalkSec(vo, errors);
		checkResultCd(vo, errors);
		checkNextCallDt(vo, errors);
		checkDncYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 발신번호 (OUT_CALL_NO) */
	private static void checkOutCallNo(CbOutCallVO vo, List<String> errors) {
		String value = vo.getOutCallNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발신번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("발신번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 발신일자 (CALL_DT) */
	private static void checkCallDt(CbOutCallVO vo, List<String> errors) {
		String value = vo.getCallDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발신일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발신일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 캠페인번호 (CAMP_NO) */
	private static void checkCampNo(CbOutCallVO vo, List<String> errors) {
		String value = vo.getCampNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("캠페인번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 고객번호 (CUST_NO) */
	private static void checkCustNo(CbOutCallVO vo, List<String> errors) {
		String value = vo.getCustNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("고객번호 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 고객명 (CUST_NM) */
	private static void checkCustNm(CbOutCallVO vo, List<String> errors) {
		String value = vo.getCustNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("고객명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("고객명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 전화번호 (TEL_NO) */
	private static void checkTelNo(CbOutCallVO vo, List<String> errors) {
		String value = vo.getTelNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("전화번호 값이 너무 깁니다. (최대 20바이트)");
		}
		if (!ValidUtil.isTelNo(value)) {
			errors.add("전화번호 형식이 올바르지 않습니다.");
		}
	}

	/** 시도횟수 (TRY_CNT) */
	private static void checkTryCnt(CbOutCallVO vo, List<String> errors) {
		String value = vo.getTryCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("시도횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("시도횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("시도횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 통화초 (TALK_SEC) */
	private static void checkTalkSec(CbOutCallVO vo, List<String> errors) {
		String value = vo.getTalkSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("통화초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("통화초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("통화초 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 통화결과 (RESULT_CD) */
	private static void checkResultCd(CbOutCallVO vo, List<String> errors) {
		String value = vo.getResultCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("통화결과 코드는 숫자 2자리입니다.");
		}
	}

	/** 재통화예정일자 (NEXT_CALL_DT) */
	private static void checkNextCallDt(CbOutCallVO vo, List<String> errors) {
		String value = vo.getNextCallDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("재통화예정일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 발신금지여부 (DNC_YN) */
	private static void checkDncYn(CbOutCallVO vo, List<String> errors) {
		String value = vo.getDncYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("발신금지여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(CbOutCallVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(CbOutCallVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(CbOutCallVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(CbOutCallVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getCallDt()) && !ValidUtil.isEmpty(vo.getNextCallDt()) && vo.getCallDt().compareTo(vo.getNextCallDt()) > 0) {
			errors.add("발신일자은(는) 재통화예정일자보다 늦을 수 없습니다.");
		}
	}
}
