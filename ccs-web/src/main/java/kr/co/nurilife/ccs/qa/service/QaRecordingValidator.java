package kr.co.nurilife.ccs.qa.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : QaRecordingValidator.java
 * @Description : 녹취 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     장혜린         최초생성
 * @ 2018.01.23     오지은         CSR-2018-0250 상품 개정 반영
 * @ 2019.06.09     오지은         CSR-2019-0629 화면 항목 변경
 * @ 2021.06.20     장혜린         CSR-2021-0776 권한 체크 추가
 * @ 2023.07.12     김성훈         CSR-2023-0599 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class QaRecordingValidator {

	private QaRecordingValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(QaRecordingVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(QaRecordingVO vo) {
		List<String> errors = new ArrayList<String>();
		checkRecordNo(vo, errors);
		checkCallNo(vo, errors);
		checkRecordDt(vo, errors);
		checkAgentNm(vo, errors);
		checkFilePathNm(vo, errors);
		checkPlaySec(vo, errors);
		checkFileSize(vo, errors);
		checkRetentionDt(vo, errors);
		checkEncryptYn(vo, errors);
		checkSttYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 녹취번호 (RECORD_NO) */
	private static void checkRecordNo(QaRecordingVO vo, List<String> errors) {
		String value = vo.getRecordNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("녹취번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("녹취번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 콜번호 (CALL_NO) */
	private static void checkCallNo(QaRecordingVO vo, List<String> errors) {
		String value = vo.getCallNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("콜번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 녹취일자 (RECORD_DT) */
	private static void checkRecordDt(QaRecordingVO vo, List<String> errors) {
		String value = vo.getRecordDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("녹취일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("녹취일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 상담원명 (AGENT_NM) */
	private static void checkAgentNm(QaRecordingVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("상담원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("상담원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 파일경로명 (FILE_PATH_NM) */
	private static void checkFilePathNm(QaRecordingVO vo, List<String> errors) {
		String value = vo.getFilePathNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("파일경로명 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 재생초 (PLAY_SEC) */
	private static void checkPlaySec(QaRecordingVO vo, List<String> errors) {
		String value = vo.getPlaySec();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("재생초 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("재생초 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 6) {
			errors.add("재생초 값은 6자리를 넘을 수 없습니다.");
		}
	}

	/** 파일크기 (FILE_SIZE) */
	private static void checkFileSize(QaRecordingVO vo, List<String> errors) {
		String value = vo.getFileSize();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("파일크기 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("파일크기 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("파일크기 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 보존기한일자 (RETENTION_DT) */
	private static void checkRetentionDt(QaRecordingVO vo, List<String> errors) {
		String value = vo.getRetentionDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("보존기한일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 암호화여부 (ENCRYPT_YN) */
	private static void checkEncryptYn(QaRecordingVO vo, List<String> errors) {
		String value = vo.getEncryptYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("암호화여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 문자변환여부 (STT_YN) */
	private static void checkSttYn(QaRecordingVO vo, List<String> errors) {
		String value = vo.getSttYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("문자변환여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(QaRecordingVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(QaRecordingVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(QaRecordingVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(QaRecordingVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getRecordDt()) && !ValidUtil.isEmpty(vo.getRetentionDt()) && vo.getRecordDt().compareTo(vo.getRetentionDt()) > 0) {
			errors.add("녹취일자은(는) 보존기한일자보다 늦을 수 없습니다.");
		}
	}
}
