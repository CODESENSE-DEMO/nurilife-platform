package kr.co.nurilife.dws.dm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : DmDimOrgValidator.java
 * @Description : 조직차원 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     한승우         최초생성
 * @ 2019.10.09     박지영         CSR-2019-0135 금감원 지적사항 반영
 * @ 2020.11.27     윤태식         CSR-2020-0653 상품 개정 반영
 * @ 2021.06.28     임재현         CSR-2021-0767 조회조건 추가
 * @ 2021.11.27     이정민         CSR-2021-0179 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class DmDimOrgValidator {

	private DmDimOrgValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(DmDimOrgVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(DmDimOrgVO vo) {
		List<String> errors = new ArrayList<String>();
		checkOrgKey(vo, errors);
		checkOrgCd(vo, errors);
		checkOrgNm(vo, errors);
		checkUpperOrgCd(vo, errors);
		checkOrgLevel(vo, errors);
		checkOrgTypeCd(vo, errors);
		checkValidStartDt(vo, errors);
		checkValidEndDt(vo, errors);
		checkHeadCnt(vo, errors);
		checkCloseYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 조직키 (ORG_KEY) */
	private static void checkOrgKey(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getOrgKey();
		if (ValidUtil.isEmpty(value)) {
			errors.add("조직키은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("조직키 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 조직코드 (ORG_CD) */
	private static void checkOrgCd(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getOrgCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("조직코드 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 조직명 (ORG_NM) */
	private static void checkOrgNm(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getOrgNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("조직명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("조직명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 상위조직 (UPPER_ORG_CD) */
	private static void checkUpperOrgCd(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getUpperOrgCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("상위조직 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 조직레벨 (ORG_LEVEL) */
	private static void checkOrgLevel(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getOrgLevel();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("조직레벨 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("조직레벨 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 2) {
			errors.add("조직레벨 값은 2자리를 넘을 수 없습니다.");
		}
	}

	/** 조직유형 (ORG_TYPE_CD) */
	private static void checkOrgTypeCd(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getOrgTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("조직유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 유효시작일자 (VALID_START_DT) */
	private static void checkValidStartDt(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getValidStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("유효시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("유효시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 유효종료일자 (VALID_END_DT) */
	private static void checkValidEndDt(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getValidEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("유효종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 인원수 (HEAD_CNT) */
	private static void checkHeadCnt(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getHeadCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("인원수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("인원수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 6) {
			errors.add("인원수 값은 6자리를 넘을 수 없습니다.");
		}
	}

	/** 폐쇄여부 (CLOSE_YN) */
	private static void checkCloseYn(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getCloseYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("폐쇄여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(DmDimOrgVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(DmDimOrgVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getValidStartDt()) && !ValidUtil.isEmpty(vo.getValidEndDt()) && vo.getValidStartDt().compareTo(vo.getValidEndDt()) > 0) {
			errors.add("유효시작일자은(는) 유효종료일자보다 늦을 수 없습니다.");
		}
	}
}
