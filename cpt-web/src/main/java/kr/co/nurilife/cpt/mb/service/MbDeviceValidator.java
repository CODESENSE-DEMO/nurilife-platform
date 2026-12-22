package kr.co.nurilife.cpt.mb.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MbDeviceValidator.java
 * @Description : 등록기기 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     정수진         최초생성
 * @ 2022.02.15     최동욱         CSR-2022-0598 페이징 오류 수정
 * @ 2023.04.07     이정민         CSR-2023-0758 조회조건 추가
 * @ 2024.10.12     강민호         CSR-2024-0442 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class MbDeviceValidator {

	private MbDeviceValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(MbDeviceVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(MbDeviceVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDeviceNo(vo, errors);
		checkMemberNo(vo, errors);
		checkDeviceNm(vo, errors);
		checkOsTypeCd(vo, errors);
		checkAppVer(vo, errors);
		checkRegistDt(vo, errors);
		checkLastUseDt(vo, errors);
		checkPushYn(vo, errors);
		checkBioYn(vo, errors);
		checkFailCnt(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 기기번호 (DEVICE_NO) */
	private static void checkDeviceNo(MbDeviceVO vo, List<String> errors) {
		String value = vo.getDeviceNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기기번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("기기번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(MbDeviceVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 기기명 (DEVICE_NM) */
	private static void checkDeviceNm(MbDeviceVO vo, List<String> errors) {
		String value = vo.getDeviceNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기기명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("기기명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 운영체제 (OS_TYPE_CD) */
	private static void checkOsTypeCd(MbDeviceVO vo, List<String> errors) {
		String value = vo.getOsTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("운영체제 코드는 숫자 2자리입니다.");
		}
	}

	/** 앱버전 (APP_VER) */
	private static void checkAppVer(MbDeviceVO vo, List<String> errors) {
		String value = vo.getAppVer();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 10) {
			errors.add("앱버전 값이 너무 깁니다. (최대 10바이트)");
		}
	}

	/** 등록일자 (REGIST_DT) */
	private static void checkRegistDt(MbDeviceVO vo, List<String> errors) {
		String value = vo.getRegistDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("등록일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("등록일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 최종사용일자 (LAST_USE_DT) */
	private static void checkLastUseDt(MbDeviceVO vo, List<String> errors) {
		String value = vo.getLastUseDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("최종사용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 푸시수신여부 (PUSH_YN) */
	private static void checkPushYn(MbDeviceVO vo, List<String> errors) {
		String value = vo.getPushYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("푸시수신여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 생체인증여부 (BIO_YN) */
	private static void checkBioYn(MbDeviceVO vo, List<String> errors) {
		String value = vo.getBioYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("생체인증여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 인증실패횟수 (FAIL_CNT) */
	private static void checkFailCnt(MbDeviceVO vo, List<String> errors) {
		String value = vo.getFailCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("인증실패횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("인증실패횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("인증실패횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(MbDeviceVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(MbDeviceVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(MbDeviceVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(MbDeviceVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getRegistDt()) && !ValidUtil.isEmpty(vo.getLastUseDt()) && vo.getRegistDt().compareTo(vo.getLastUseDt()) > 0) {
			errors.add("등록일자은(는) 최종사용일자보다 늦을 수 없습니다.");
		}
	}
}
