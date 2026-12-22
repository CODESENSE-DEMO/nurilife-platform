package kr.co.nurilife.sfa.pf.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : PfClawbackValidator.java
 * @Description : 환수 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     정수진         최초생성
 * @ 2020.04.25     조은비         CSR-2020-0800 불필요 로그 정리
 * @ 2022.07.03     김성훈         CSR-2022-0875 운영 오류 수정
 * @ 2023.03.26     서준호         CSR-2023-0686 조회조건 추가
 * @ 2024.09.25     한승우         CSR-2024-0522 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class PfClawbackValidator {

	private PfClawbackValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(PfClawbackVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(PfClawbackVO vo) {
		List<String> errors = new ArrayList<String>();
		checkClawbackNo(vo, errors);
		checkAgentCd(vo, errors);
		checkAgentNm(vo, errors);
		checkContNo(vo, errors);
		checkOccurDt(vo, errors);
		checkReasonCd(vo, errors);
		checkPaidCommAmt(vo, errors);
		checkClawbackAmt(vo, errors);
		checkCollectAmt(vo, errors);
		checkInstallCnt(vo, errors);
		checkGuaranteeUseYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 환수번호 (CLAWBACK_NO) */
	private static void checkClawbackNo(PfClawbackVO vo, List<String> errors) {
		String value = vo.getClawbackNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("환수번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("환수번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 설계사코드 (AGENT_CD) */
	private static void checkAgentCd(PfClawbackVO vo, List<String> errors) {
		String value = vo.getAgentCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 8) {
			errors.add("설계사코드 값이 너무 깁니다. (최대 8바이트)");
		}
	}

	/** 설계사명 (AGENT_NM) */
	private static void checkAgentNm(PfClawbackVO vo, List<String> errors) {
		String value = vo.getAgentNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("설계사명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 50) {
			errors.add("설계사명 값이 너무 깁니다. (최대 50바이트)");
		}
	}

	/** 계약번호 (CONT_NO) */
	private static void checkContNo(PfClawbackVO vo, List<String> errors) {
		String value = vo.getContNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("계약번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 발생일자 (OCCUR_DT) */
	private static void checkOccurDt(PfClawbackVO vo, List<String> errors) {
		String value = vo.getOccurDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("발생일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("발생일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 환수사유 (REASON_CD) */
	private static void checkReasonCd(PfClawbackVO vo, List<String> errors) {
		String value = vo.getReasonCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("환수사유 코드는 숫자 2자리입니다.");
		}
	}

	/** 기지급수수료금액 (PAID_COMM_AMT) */
	private static void checkPaidCommAmt(PfClawbackVO vo, List<String> errors) {
		String value = vo.getPaidCommAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("기지급수수료금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("기지급수수료금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("기지급수수료금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 환수금액 (CLAWBACK_AMT) */
	private static void checkClawbackAmt(PfClawbackVO vo, List<String> errors) {
		String value = vo.getClawbackAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("환수금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("환수금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("환수금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 회수금액 (COLLECT_AMT) */
	private static void checkCollectAmt(PfClawbackVO vo, List<String> errors) {
		String value = vo.getCollectAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("회수금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("회수금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("회수금액 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 분할횟수 (INSTALL_CNT) */
	private static void checkInstallCnt(PfClawbackVO vo, List<String> errors) {
		String value = vo.getInstallCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("분할횟수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("분할횟수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("분할횟수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 보증보험청구여부 (GUARANTEE_USE_YN) */
	private static void checkGuaranteeUseYn(PfClawbackVO vo, List<String> errors) {
		String value = vo.getGuaranteeUseYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("보증보험청구여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(PfClawbackVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(PfClawbackVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(PfClawbackVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(PfClawbackVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getClawbackAmt()).compareTo(AmtUtil.toDec(vo.getPaidCommAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (환수금액 ≤ 기지급수수료금액)");
		}
		if (AmtUtil.toDec(vo.getCollectAmt()).compareTo(AmtUtil.toDec(vo.getClawbackAmt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (회수금액 ≤ 환수금액)");
		}
	}
}
