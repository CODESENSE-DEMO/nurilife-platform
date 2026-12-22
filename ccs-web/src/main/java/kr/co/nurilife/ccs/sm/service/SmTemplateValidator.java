package kr.co.nurilife.ccs.sm.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : SmTemplateValidator.java
 * @Description : 메시지템플릿 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     오지은         최초생성
 * @ 2016.01.04     오지은         CSR-2016-0195 조회조건 추가
 * @ 2022.05.28     임재현         CSR-2022-0452 조회조건 추가
 * @ 2023.04.02     박지영         CSR-2023-0802 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class SmTemplateValidator {

	private SmTemplateValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(SmTemplateVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(SmTemplateVO vo) {
		List<String> errors = new ArrayList<String>();
		checkTemplateNo(vo, errors);
		checkTemplateNm(vo, errors);
		checkChannelCd(vo, errors);
		checkTemplateCn(vo, errors);
		checkVarCnt(vo, errors);
		checkApplyDt(vo, errors);
		checkKakaoKey(vo, errors);
		checkReplaceYn(vo, errors);
		checkMaxByte(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 템플릿번호 (TEMPLATE_NO) */
	private static void checkTemplateNo(SmTemplateVO vo, List<String> errors) {
		String value = vo.getTemplateNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("템플릿번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("템플릿번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 템플릿명 (TEMPLATE_NM) */
	private static void checkTemplateNm(SmTemplateVO vo, List<String> errors) {
		String value = vo.getTemplateNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("템플릿명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("템플릿명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 발송채널 (CHANNEL_CD) */
	private static void checkChannelCd(SmTemplateVO vo, List<String> errors) {
		String value = vo.getChannelCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("발송채널 코드는 숫자 2자리입니다.");
		}
	}

	/** 템플릿내용 (TEMPLATE_CN) */
	private static void checkTemplateCn(SmTemplateVO vo, List<String> errors) {
		String value = vo.getTemplateCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 2000) {
			errors.add("템플릿내용 값이 너무 깁니다. (최대 2000바이트)");
		}
	}

	/** 변수개수 (VAR_CNT) */
	private static void checkVarCnt(SmTemplateVO vo, List<String> errors) {
		String value = vo.getVarCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("변수개수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("변수개수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 3) {
			errors.add("변수개수 값은 3자리를 넘을 수 없습니다.");
		}
	}

	/** 적용일자 (APPLY_DT) */
	private static void checkApplyDt(SmTemplateVO vo, List<String> errors) {
		String value = vo.getApplyDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("적용일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("적용일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 알림톡키 (KAKAO_KEY) */
	private static void checkKakaoKey(SmTemplateVO vo, List<String> errors) {
		String value = vo.getKakaoKey();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 40) {
			errors.add("알림톡키 값이 너무 깁니다. (최대 40바이트)");
		}
	}

	/** 대체발송여부 (REPLACE_YN) */
	private static void checkReplaceYn(SmTemplateVO vo, List<String> errors) {
		String value = vo.getReplaceYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("대체발송여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 최대바이트 (MAX_BYTE) */
	private static void checkMaxByte(SmTemplateVO vo, List<String> errors) {
		String value = vo.getMaxByte();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("최대바이트 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("최대바이트 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 5) {
			errors.add("최대바이트 값은 5자리를 넘을 수 없습니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(SmTemplateVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(SmTemplateVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(SmTemplateVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
