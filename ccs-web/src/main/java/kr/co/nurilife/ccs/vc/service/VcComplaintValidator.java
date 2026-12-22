package kr.co.nurilife.ccs.vc.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : VcComplaintValidator.java
 * @Description : 민원 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     황보람         최초생성
 * @ 2024.04.24     김성훈         CSR-2024-0156 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class VcComplaintValidator {

	private VcComplaintValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(VcComplaintVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(VcComplaintVO vo) {
		List<String> errors = new ArrayList<String>();
		checkComplaintNo(vo, errors);
		checkReceiveDt(vo, errors);
		checkComplainerNm(vo, errors);
		checkTelNo(vo, errors);
		checkComplaintTypeCd(vo, errors);
		checkChannelCd(vo, errors);
		checkContNo(vo, errors);
		checkDueDt(vo, errors);
		checkClaimAmt(vo, errors);
		checkComplaintNm(vo, errors);
		checkFssYn(vo, errors);
		checkRepeatYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 민원번호 (COMPLAINT_NO) */
	private static void checkComplaintNo(VcComplaintVO vo, List<String> errors) {
		String value = vo.getComplaintNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("민원번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("민원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 접수일자 (RECEIVE_DT) */
	private static void checkReceiveDt(VcComplaintVO vo, List<String> errors) {
		String value = vo.getReceiveDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("접수일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("접수일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 민원인명 (COMPLAINER_NM) */
	private static void checkComplainerNm(VcComplaintVO vo, List<String> errors) {
		String value = vo.getComplainerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("민원인명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("민원인명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 전화번호 (TEL_NO) */
	private static void checkTelNo(VcComplaintVO vo, List<String> errors) {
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

	/** 민원유형 (COMPLAINT_TYPE_CD) */
	private static void checkComplaintTypeCd(VcComplaintVO vo, List<String> errors) {
		String value = vo.getComplaintTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("민원유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 접수경로 (CHANNEL_CD) */
	private static void checkChannelCd(VcComplaintVO vo, List<String> errors) {
		String value = vo.getChannelCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("접수경로 코드는 숫자 2자리입니다.");
		}
	}

	/** 관련계약번호 (CONT_NO) */
	private static void checkContNo(VcComplaintVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("관련계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 처리기한일자 (DUE_DT) */
	private static void checkDueDt(VcComplaintVO vo, List<String> errors) {
		String value = vo.getDueDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("처리기한일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 요구금액 (CLAIM_AMT) */
	private static void checkClaimAmt(VcComplaintVO vo, List<String> errors) {
		String value = vo.getClaimAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("요구금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("요구금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 13) {
			errors.add("요구금액 값은 13자리를 넘을 수 없습니다.");
		}
	}

	/** 민원제목 (COMPLAINT_NM) */
	private static void checkComplaintNm(VcComplaintVO vo, List<String> errors) {
		String value = vo.getComplaintNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("민원제목 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 금감원접수여부 (FSS_YN) */
	private static void checkFssYn(VcComplaintVO vo, List<String> errors) {
		String value = vo.getFssYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("금감원접수여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 반복민원여부 (REPEAT_YN) */
	private static void checkRepeatYn(VcComplaintVO vo, List<String> errors) {
		String value = vo.getRepeatYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("반복민원여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(VcComplaintVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(VcComplaintVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(VcComplaintVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(VcComplaintVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getReceiveDt()) && !ValidUtil.isEmpty(vo.getDueDt()) && vo.getReceiveDt().compareTo(vo.getDueDt()) > 0) {
			errors.add("접수일자은(는) 처리기한일자보다 늦을 수 없습니다.");
		}
	}
}
