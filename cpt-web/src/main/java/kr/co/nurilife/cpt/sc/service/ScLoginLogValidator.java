package kr.co.nurilife.cpt.sc.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : ScLoginLogValidator.java
 * @Description : 로그인기록 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     강민호         최초생성
 * @ 2020.06.03     한승우         CSR-2020-0643 예외처리 보완
 * @ 2022.08.27     임재현         CSR-2022-0662 페이징 오류 수정
 * @ 2023.05.05     오지은         CSR-2023-0168 신규 상품 대응
 * @ 2023.09.10     정수진         CSR-2023-0434 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class ScLoginLogValidator {

	private ScLoginLogValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(ScLoginLogVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(ScLoginLogVO vo) {
		List<String> errors = new ArrayList<String>();
		checkLoginLogNo(vo, errors);
		checkMemberNo(vo, errors);
		checkLoginId(vo, errors);
		checkMemberNm(vo, errors);
		checkLoginDt(vo, errors);
		checkLoginTm(vo, errors);
		checkLoginIp(vo, errors);
		checkAuthTypeCd(vo, errors);
		checkFailCnt(vo, errors);
		checkSuccessYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 기록번호 (LOGIN_LOG_NO) */
	private static void checkLoginLogNo(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getLoginLogNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("기록번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("기록번호 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 회원번호 (MEMBER_NO) */
	private static void checkMemberNo(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getMemberNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("회원번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 로그인ID (LOGIN_ID) */
	private static void checkLoginId(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getLoginId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("로그인ID 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 회원명 (MEMBER_NM) */
	private static void checkMemberNm(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getMemberNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("회원명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("회원명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 로그인일자 (LOGIN_DT) */
	private static void checkLoginDt(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getLoginDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("로그인일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("로그인일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 로그인시각 (LOGIN_TM) */
	private static void checkLoginTm(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getLoginTm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 6) {
			errors.add("로그인시각 값이 너무 깁니다. (최대 6바이트)");
		}
		if (!DtUtil.isTime(value)) {
			errors.add("로그인시각 시각이 올바르지 않습니다.");
		}
	}

	/** 접속IP (LOGIN_IP) */
	private static void checkLoginIp(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getLoginIp();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 40) {
			errors.add("접속IP 값이 너무 깁니다. (최대 40바이트)");
		}
	}

	/** 인증수단 (AUTH_TYPE_CD) */
	private static void checkAuthTypeCd(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getAuthTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("인증수단 코드는 숫자 2자리입니다.");
		}
	}

	/** 연속실패횟수 (FAIL_CNT) */
	private static void checkFailCnt(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getFailCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("연속실패횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("연속실패횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("연속실패횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 성공여부 (SUCCESS_YN) */
	private static void checkSuccessYn(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getSuccessYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("성공여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(ScLoginLogVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
