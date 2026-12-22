package kr.co.nurilife.fis.ap.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ApTransferFileValidator.java
 * @Description : 이체파일 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     서준호         최초생성
 * @ 2015.02.26     조은비         CSR-2015-0374 상품 개정 반영
 * @ 2016.10.04     황보람         CSR-2016-0708 조회조건 추가
 * @ 2020.05.26     이정민         CSR-2020-0846 검색조건 기본값 변경
 * @ 2020.06.28     한승우         CSR-2020-0277 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ApTransferFileValidator {

	private ApTransferFileValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ApTransferFileVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ApTransferFileVO vo) {
		List<String> errors = new ArrayList<String>();
		checkTransferNo(vo, errors);
		checkTransferDt(vo, errors);
		checkBankCd(vo, errors);
		checkFileNm(vo, errors);
		checkTotCnt(vo, errors);
		checkTotAmt(vo, errors);
		checkNormCnt(vo, errors);
		checkNormAmt(vo, errors);
		checkErrCnt(vo, errors);
		checkSendYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 이체번호 (TRANSFER_NO) */
	private static void checkTransferNo(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getTransferNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이체번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("이체번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 이체일자 (TRANSFER_DT) */
	private static void checkTransferDt(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getTransferDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("이체일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("이체일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 은행코드 (BANK_CD) */
	private static void checkBankCd(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getBankCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 3) {
			errors.add("은행코드 값이 너무 깁니다. (최대 3바이트)");
		}
	}

	/** 파일명 (FILE_NM) */
	private static void checkFileNm(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getFileNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("파일명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("파일명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 총건수 (TOT_CNT) */
	private static void checkTotCnt(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getTotCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("총건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("총건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("총건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 총금액 (TOT_AMT) */
	private static void checkTotAmt(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getTotAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("총금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("총금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("총금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 정상건수 (NORM_CNT) */
	private static void checkNormCnt(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getNormCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("정상건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("정상건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("정상건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 정상금액 (NORM_AMT) */
	private static void checkNormAmt(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getNormAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("정상금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("정상금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("정상금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 불능건수 (ERR_CNT) */
	private static void checkErrCnt(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getErrCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("불능건수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("불능건수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("불능건수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 전송여부 (SEND_YN) */
	private static void checkSendYn(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getSendYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("전송여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ApTransferFileVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(ApTransferFileVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getTotCnt()).compareTo(AmtUtil.toDec(vo.getNormCnt()).add(AmtUtil.toDec(vo.getErrCnt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (총건수 = 정상건수 + 불능건수)");
		}
		if (AmtUtil.toDec(vo.getNormAmt()).compareTo(AmtUtil.toDec(vo.getTotAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (정상금액 ≤ 총금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(ApTransferFileVO vo) {
		// 총건수 = 정상건수 + 불능건수
		vo.setTotCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getNormCnt()).add(AmtUtil.toDec(vo.getErrCnt()))));
	}
}
