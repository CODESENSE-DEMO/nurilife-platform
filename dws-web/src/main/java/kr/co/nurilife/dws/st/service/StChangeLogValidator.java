package kr.co.nurilife.dws.st.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : StChangeLogValidator.java
 * @Description : 변경분수집 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     권혁진         최초생성
 * @ 2020.03.14     서준호         CSR-2020-0537 조회조건 추가
 * @ 2020.03.19     김성훈         CSR-2020-0258 성능 개선(인덱스 힌트 추가)
 * @ 2020.07.26     최동욱         CSR-2020-0210 운영 오류 수정
 * @ 2023.07.15     한승우         CSR-2023-0727 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class StChangeLogValidator {

	private StChangeLogValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(StChangeLogVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(StChangeLogVO vo) {
		List<String> errors = new ArrayList<String>();
		checkChangeLogNo(vo, errors);
		checkSrcTableNm(vo, errors);
		checkCaptureDt(vo, errors);
		checkInsertCnt(vo, errors);
		checkUpdateCnt(vo, errors);
		checkDeleteCnt(vo, errors);
		checkLastScnNo(vo, errors);
		checkDelaySec(vo, errors);
		checkFullLoadYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 수집번호 (CHANGE_LOG_NO) */
	private static void checkChangeLogNo(StChangeLogVO vo, List<String> errors) {
		String value = vo.getChangeLogNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("수집번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("수집번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 원천테이블명 (SRC_TABLE_NM) */
	private static void checkSrcTableNm(StChangeLogVO vo, List<String> errors) {
		String value = vo.getSrcTableNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("원천테이블명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("원천테이블명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 수집일자 (CAPTURE_DT) */
	private static void checkCaptureDt(StChangeLogVO vo, List<String> errors) {
		String value = vo.getCaptureDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("수집일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("수집일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 등록건수 (INSERT_CNT) */
	private static void checkInsertCnt(StChangeLogVO vo, List<String> errors) {
		String value = vo.getInsertCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("등록건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("등록건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("등록건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 수정건수 (UPDATE_CNT) */
	private static void checkUpdateCnt(StChangeLogVO vo, List<String> errors) {
		String value = vo.getUpdateCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("수정건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("수정건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("수정건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 삭제건수 (DELETE_CNT) */
	private static void checkDeleteCnt(StChangeLogVO vo, List<String> errors) {
		String value = vo.getDeleteCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("삭제건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("삭제건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("삭제건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 최종변경번호 (LAST_SCN_NO) */
	private static void checkLastScnNo(StChangeLogVO vo, List<String> errors) {
		String value = vo.getLastScnNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("최종변경번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 지연초 (DELAY_SEC) */
	private static void checkDelaySec(StChangeLogVO vo, List<String> errors) {
		String value = vo.getDelaySec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("지연초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("지연초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("지연초 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 전체적재여부 (FULL_LOAD_YN) */
	private static void checkFullLoadYn(StChangeLogVO vo, List<String> errors) {
		String value = vo.getFullLoadYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("전체적재여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(StChangeLogVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(StChangeLogVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(StChangeLogVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
