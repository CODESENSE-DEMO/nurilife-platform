package kr.co.nurilife.dws.st.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : StSourceFileValidator.java
 * @Description : 원천파일 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     이정민         최초생성
 * @ 2021.09.21     신미경         CSR-2021-0494 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class StSourceFileValidator {

	private StSourceFileValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(StSourceFileVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(StSourceFileVO vo) {
		List<String> errors = new ArrayList<String>();
		checkSrcFileNo(vo, errors);
		checkFileNm(vo, errors);
		checkSrcSysCd(vo, errors);
		checkReceiveDt(vo, errors);
		checkLineCnt(vo, errors);
		checkFileSize(vo, errors);
		checkChecksumVal(vo, errors);
		checkEncodingCd(vo, errors);
		checkLayoutVer(vo, errors);
		checkCompressYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 원천파일번호 (SRC_FILE_NO) */
	private static void checkSrcFileNo(StSourceFileVO vo, List<String> errors) {
		String value = vo.getSrcFileNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("원천파일번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("원천파일번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 파일명 (FILE_NM) */
	private static void checkFileNm(StSourceFileVO vo, List<String> errors) {
		String value = vo.getFileNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("파일명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("파일명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 원천시스템 (SRC_SYS_CD) */
	private static void checkSrcSysCd(StSourceFileVO vo, List<String> errors) {
		String value = vo.getSrcSysCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("원천시스템 값이 너무 깁니다. (최대 6바이트)");
		}
	}

	/** 수신일자 (RECEIVE_DT) */
	private static void checkReceiveDt(StSourceFileVO vo, List<String> errors) {
		String value = vo.getReceiveDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("수신일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("수신일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 라인수 (LINE_CNT) */
	private static void checkLineCnt(StSourceFileVO vo, List<String> errors) {
		String value = vo.getLineCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("라인수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("라인수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("라인수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 파일크기 (FILE_SIZE) */
	private static void checkFileSize(StSourceFileVO vo, List<String> errors) {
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
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("파일크기 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 체크섬 (CHECKSUM_VAL) */
	private static void checkChecksumVal(StSourceFileVO vo, List<String> errors) {
		String value = vo.getChecksumVal();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 64) {
			errors.add("체크섬 값이 너무 깁니다. (최대 64바이트)");
		}
	}

	/** 인코딩 (ENCODING_CD) */
	private static void checkEncodingCd(StSourceFileVO vo, List<String> errors) {
		String value = vo.getEncodingCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("인코딩 코드는 숫자 2자리입니다.");
		}
	}

	/** 레이아웃버전 (LAYOUT_VER) */
	private static void checkLayoutVer(StSourceFileVO vo, List<String> errors) {
		String value = vo.getLayoutVer();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("레이아웃버전 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 압축여부 (COMPRESS_YN) */
	private static void checkCompressYn(StSourceFileVO vo, List<String> errors) {
		String value = vo.getCompressYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("압축여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(StSourceFileVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(StSourceFileVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(StSourceFileVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
