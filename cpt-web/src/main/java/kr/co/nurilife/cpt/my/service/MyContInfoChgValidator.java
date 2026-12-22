package kr.co.nurilife.cpt.my.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MyContInfoChgValidator.java
 * @Description : 계약정보변경 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     이정민         최초생성
 * @ 2020.11.24     황보람         CSR-2020-0823 화면 항목 변경
 * @ 2022.09.09     임재현         CSR-2022-0231 불필요 로그 정리
 * @ 2024.11.10     박지영         CSR-2024-0900 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class MyContInfoChgValidator {

	private MyContInfoChgValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(MyContInfoChgVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(MyContInfoChgVO vo) {
		List<String> errors = new ArrayList<String>();
		checkChgReqNo(vo, errors);
		checkContNo(vo, errors);
		checkMemberNo(vo, errors);
		checkContractorNm(vo, errors);
		checkChgItemCd(vo, errors);
		checkBefValueCn(vo, errors);
		checkAftValueCn(vo, errors);
		checkReqDt(vo, errors);
		checkApplyDt(vo, errors);
		checkDocNeedYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 변경신청번호 (CHG_REQ_NO) */
	private static void checkChgReqNo(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getChgReqNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("변경신청번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("변경신청번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 계약자명 (CONTRACTOR_NM) */
	private static void checkContractorNm(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getContractorNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("계약자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("계약자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 변경항목 (CHG_ITEM_CD) */
	private static void checkChgItemCd(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getChgItemCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("변경항목 코드는 숫자 2자리입니다.");
		}
	}

	/** 변경전값 (BEF_VALUE_CN) */
	private static void checkBefValueCn(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getBefValueCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 500) {
			errors.add("변경전값 값이 너무 깁니다. (최대 500바이트)");
		}
	}

	/** 변경후값 (AFT_VALUE_CN) */
	private static void checkAftValueCn(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getAftValueCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 500) {
			errors.add("변경후값 값이 너무 깁니다. (최대 500바이트)");
		}
	}

	/** 신청일자 (REQ_DT) */
	private static void checkReqDt(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 적용일자 (APPLY_DT) */
	private static void checkApplyDt(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 서류필요여부 (DOC_NEED_YN) */
	private static void checkDocNeedYn(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getDocNeedYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("서류필요여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(MyContInfoChgVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(MyContInfoChgVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getApplyDt()) && vo.getReqDt().compareTo(vo.getApplyDt()) > 0) {
			errors.add("신청일자은(는) 적용일자보다 늦을 수 없습니다.");
		}
	}
}
