package kr.co.nurilife.sfa.ed.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : EdLicenseValidator.java
 * @Description : 판매자격 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     조은비         최초생성
 * @ 2017.11.08     정수진         CSR-2017-0839 화면 항목 변경
 * @ 2019.05.03     김성훈         CSR-2019-0727 금감원 지적사항 반영
 * @ 2024.05.17     강민호         CSR-2024-0384 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class EdLicenseValidator {

	private EdLicenseValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(EdLicenseVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(EdLicenseVO vo) {
		List<String> errors = new ArrayList<String>();
		checkLicenseNo(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkLicenseTypeCd(vo, errors);
		checkAcquireDt(vo, errors);
		checkExpireDt(vo, errors);
		checkIssueOrgNm(vo, errors);
		checkRenewCnt(vo, errors);
		checkVariableYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 자격번호 (LICENSE_NO) */
	private static void checkLicenseNo(EdLicenseVO vo, List<String> errors) {
		String value = vo.getLicenseNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("자격번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("자격번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(EdLicenseVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(EdLicenseVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 자격유형 (LICENSE_TYPE_CD) */
	private static void checkLicenseTypeCd(EdLicenseVO vo, List<String> errors) {
		String value = vo.getLicenseTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("자격유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 취득일자 (ACQUIRE_DT) */
	private static void checkAcquireDt(EdLicenseVO vo, List<String> errors) {
		String value = vo.getAcquireDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("취득일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("취득일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 만료일자 (EXPIRE_DT) */
	private static void checkExpireDt(EdLicenseVO vo, List<String> errors) {
		String value = vo.getExpireDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("만료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 발급기관명 (ISSUE_ORG_NM) */
	private static void checkIssueOrgNm(EdLicenseVO vo, List<String> errors) {
		String value = vo.getIssueOrgNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("발급기관명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 갱신횟수 (RENEW_CNT) */
	private static void checkRenewCnt(EdLicenseVO vo, List<String> errors) {
		String value = vo.getRenewCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("갱신횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("갱신횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("갱신횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 변액판매가능여부 (VARIABLE_YN) */
	private static void checkVariableYn(EdLicenseVO vo, List<String> errors) {
		String value = vo.getVariableYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("변액판매가능여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(EdLicenseVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(EdLicenseVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(EdLicenseVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(EdLicenseVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getAcquireDt()) && !ValidUtil.isEmpty(vo.getExpireDt()) && vo.getAcquireDt().compareTo(vo.getExpireDt()) > 0) {
			errors.add("취득일자은(는) 만료일자보다 늦을 수 없습니다.");
		}
	}
}
