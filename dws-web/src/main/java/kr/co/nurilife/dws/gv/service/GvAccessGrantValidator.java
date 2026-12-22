package kr.co.nurilife.dws.gv.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : GvAccessGrantValidator.java
 * @Description : 데이터권한 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     권혁진         최초생성
 * @ 2018.09.02     장혜린         CSR-2018-0394 권한 체크 추가
 * @ 2024.08.02     김성훈         CSR-2024-0885 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GvAccessGrantValidator {

	private GvAccessGrantValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(GvAccessGrantVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(GvAccessGrantVO vo) {
		List<String> errors = new ArrayList<String>();
		checkGrantNo(vo, errors);
		checkUserId(vo, errors);
		checkUserNm(vo, errors);
		checkTableNm(vo, errors);
		checkGrantTypeCd(vo, errors);
		checkReqDt(vo, errors);
		checkGrantStartDt(vo, errors);
		checkGrantEndDt(vo, errors);
		checkPurposeCn(vo, errors);
		checkRowLimitCnt(vo, errors);
		checkMaskYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 권한번호 (GRANT_NO) */
	private static void checkGrantNo(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getGrantNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("권한번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("권한번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 사용자ID (USER_ID) */
	private static void checkUserId(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("사용자ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 사용자명 (USER_NM) */
	private static void checkUserNm(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getUserNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("사용자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("사용자명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 테이블명 (TABLE_NM) */
	private static void checkTableNm(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getTableNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("테이블명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 권한유형 (GRANT_TYPE_CD) */
	private static void checkGrantTypeCd(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getGrantTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("권한유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 신청일자 (REQ_DT) */
	private static void checkReqDt(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getReqDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("신청일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("신청일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 권한시작일자 (GRANT_START_DT) */
	private static void checkGrantStartDt(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getGrantStartDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("권한시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 권한종료일자 (GRANT_END_DT) */
	private static void checkGrantEndDt(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getGrantEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("권한종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 사용목적 (PURPOSE_CN) */
	private static void checkPurposeCn(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getPurposeCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 500) {
			errors.add("사용목적 값이 너무 깁니다. (최대 500바이트)");
		}
	}

	/** 조회제한건수 (ROW_LIMIT_CNT) */
	private static void checkRowLimitCnt(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getRowLimitCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("조회제한건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("조회제한건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("조회제한건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 마스킹여부 (MASK_YN) */
	private static void checkMaskYn(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getMaskYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("마스킹여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(GvAccessGrantVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(GvAccessGrantVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getGrantStartDt()) && !ValidUtil.isEmpty(vo.getGrantEndDt()) && vo.getGrantStartDt().compareTo(vo.getGrantEndDt()) > 0) {
			errors.add("권한시작일자은(는) 권한종료일자보다 늦을 수 없습니다.");
		}
		if (!ValidUtil.isEmpty(vo.getReqDt()) && !ValidUtil.isEmpty(vo.getGrantStartDt()) && vo.getReqDt().compareTo(vo.getGrantStartDt()) > 0) {
			errors.add("신청일자은(는) 권한시작일자보다 늦을 수 없습니다.");
		}
	}
}
