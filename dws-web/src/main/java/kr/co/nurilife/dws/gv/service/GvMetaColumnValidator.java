package kr.co.nurilife.dws.gv.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : GvMetaColumnValidator.java
 * @Description : 컬럼메타 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     김성훈         최초생성
 * @ 2018.10.27     김성훈         CSR-2018-0673 차세대 전환 대응
 * @ 2019.12.27     신미경         CSR-2019-0202 성능 개선(인덱스 힌트 추가)
 * @ 2023.09.27     한승우         CSR-2023-0488 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GvMetaColumnValidator {

	private GvMetaColumnValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(GvMetaColumnVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(GvMetaColumnVO vo) {
		List<String> errors = new ArrayList<String>();
		checkMetaNo(vo, errors);
		checkTableNm(vo, errors);
		checkColumnNm(vo, errors);
		checkColumnKorNm(vo, errors);
		checkDataTypeCd(vo, errors);
		checkDataLen(vo, errors);
		checkRegistDt(vo, errors);
		checkPersonalYn(vo, errors);
		checkEncryptYn(vo, errors);
		checkDomainNm(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		return errors;
	}

	/** 메타번호 (META_NO) */
	private static void checkMetaNo(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getMetaNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("메타번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("메타번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 테이블명 (TABLE_NM) */
	private static void checkTableNm(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getTableNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("테이블명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("테이블명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 컬럼명 (COLUMN_NM) */
	private static void checkColumnNm(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getColumnNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("컬럼명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 컬럼한글명 (COLUMN_KOR_NM) */
	private static void checkColumnKorNm(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getColumnKorNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("컬럼한글명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 데이터유형 (DATA_TYPE_CD) */
	private static void checkDataTypeCd(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getDataTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("데이터유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 데이터길이 (DATA_LEN) */
	private static void checkDataLen(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getDataLen();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("데이터길이 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("데이터길이 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 6) {
			errors.add("데이터길이 값은 6자리를 넘을 수 없습니다.");
		}
	}

	/** 등록일자 (REGIST_DT) */
	private static void checkRegistDt(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getRegistDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("등록일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("등록일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 개인정보여부 (PERSONAL_YN) */
	private static void checkPersonalYn(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getPersonalYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("개인정보여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 암호화여부 (ENCRYPT_YN) */
	private static void checkEncryptYn(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getEncryptYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("암호화여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 도메인명 (DOMAIN_NM) */
	private static void checkDomainNm(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getDomainNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 60) {
			errors.add("도메인명 값이 너무 깁니다. (최대 60바이트)");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(GvMetaColumnVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}
}
