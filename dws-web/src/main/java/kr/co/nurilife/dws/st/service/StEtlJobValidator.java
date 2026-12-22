package kr.co.nurilife.dws.st.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : StEtlJobValidator.java
 * @Description : 적재작업 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     장혜린         최초생성
 * @ 2018.11.20     조은비         CSR-2018-0874 조회조건 추가
 * @ 2021.12.22     신미경         CSR-2021-0167 예외처리 보완
 * @ 2023.10.02     권혁진         CSR-2023-0157 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class StEtlJobValidator {

	private StEtlJobValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(StEtlJobVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(StEtlJobVO vo) {
		List<String> errors = new ArrayList<String>();
		checkEtlJobNo(vo, errors);
		checkEtlJobNm(vo, errors);
		checkSrcSysCd(vo, errors);
		checkSrcTableNm(vo, errors);
		checkTgtTableNm(vo, errors);
		checkCycleCd(vo, errors);
		checkBaseDt(vo, errors);
		checkReadCnt(vo, errors);
		checkWriteCnt(vo, errors);
		checkElapsedSec(vo, errors);
		checkParallelYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 작업번호 (ETL_JOB_NO) */
	private static void checkEtlJobNo(StEtlJobVO vo, List<String> errors) {
		String value = vo.getEtlJobNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("작업번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("작업번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 작업명 (ETL_JOB_NM) */
	private static void checkEtlJobNm(StEtlJobVO vo, List<String> errors) {
		String value = vo.getEtlJobNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("작업명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("작업명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 원천시스템 (SRC_SYS_CD) */
	private static void checkSrcSysCd(StEtlJobVO vo, List<String> errors) {
		String value = vo.getSrcSysCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("원천시스템 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 원천테이블명 (SRC_TABLE_NM) */
	private static void checkSrcTableNm(StEtlJobVO vo, List<String> errors) {
		String value = vo.getSrcTableNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("원천테이블명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 대상테이블명 (TGT_TABLE_NM) */
	private static void checkTgtTableNm(StEtlJobVO vo, List<String> errors) {
		String value = vo.getTgtTableNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("대상테이블명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 실행주기 (CYCLE_CD) */
	private static void checkCycleCd(StEtlJobVO vo, List<String> errors) {
		String value = vo.getCycleCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("실행주기 코드는 숫자 2자리입니다.");
		}
	}

	/** 기준일자 (BASE_DT) */
	private static void checkBaseDt(StEtlJobVO vo, List<String> errors) {
		String value = vo.getBaseDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기준일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("기준일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 추출건수 (READ_CNT) */
	private static void checkReadCnt(StEtlJobVO vo, List<String> errors) {
		String value = vo.getReadCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("추출건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("추출건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("추출건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 적재건수 (WRITE_CNT) */
	private static void checkWriteCnt(StEtlJobVO vo, List<String> errors) {
		String value = vo.getWriteCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("적재건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("적재건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("적재건수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 소요초 (ELAPSED_SEC) */
	private static void checkElapsedSec(StEtlJobVO vo, List<String> errors) {
		String value = vo.getElapsedSec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("소요초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("소요초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 7) {
			errors.add("소요초 값은 7자리를 넘을 수 없습니다.");
		}
	}

	/** 병렬여부 (PARALLEL_YN) */
	private static void checkParallelYn(StEtlJobVO vo, List<String> errors) {
		String value = vo.getParallelYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("병렬여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(StEtlJobVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(StEtlJobVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(StEtlJobVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(StEtlJobVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getWriteCnt()).compareTo(AmtUtil.toDec(vo.getReadCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (적재건수 ≤ 추출건수)");
		}
	}
}
