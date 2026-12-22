package kr.co.nurilife.cpt.bd.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : BdBannerValidator.java
 * @Description : 배너 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class BdBannerValidator {

	private BdBannerValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(BdBannerVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(BdBannerVO vo) {
		List<String> errors = new ArrayList<String>();
		checkBannerNo(vo, errors);
		checkBannerNm(vo, errors);
		checkPositionCd(vo, errors);
		checkImgFileNm(vo, errors);
		checkLinkUrl(vo, errors);
		checkStartDt(vo, errors);
		checkEndDt(vo, errors);
		checkClickCnt(vo, errors);
		checkExposeCnt(vo, errors);
		checkNewWindowYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 배너번호 (BANNER_NO) */
	private static void checkBannerNo(BdBannerVO vo, List<String> errors) {
		String value = vo.getBannerNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("배너번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("배너번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 배너명 (BANNER_NM) */
	private static void checkBannerNm(BdBannerVO vo, List<String> errors) {
		String value = vo.getBannerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("배너명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("배너명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 게시위치 (POSITION_CD) */
	private static void checkPositionCd(BdBannerVO vo, List<String> errors) {
		String value = vo.getPositionCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("게시위치 코드는 숫자 2자리입니다.");
		}
	}

	/** 이미지파일명 (IMG_FILE_NM) */
	private static void checkImgFileNm(BdBannerVO vo, List<String> errors) {
		String value = vo.getImgFileNm();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("이미지파일명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 연결주소 (LINK_URL) */
	private static void checkLinkUrl(BdBannerVO vo, List<String> errors) {
		String value = vo.getLinkUrl();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 200) {
			errors.add("연결주소 값이 너무 깁니다. (최대 200바이트)");
		}
	}

	/** 시작일자 (START_DT) */
	private static void checkStartDt(BdBannerVO vo, List<String> errors) {
		String value = vo.getStartDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("시작일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("시작일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 종료일자 (END_DT) */
	private static void checkEndDt(BdBannerVO vo, List<String> errors) {
		String value = vo.getEndDt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("종료일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 클릭수 (CLICK_CNT) */
	private static void checkClickCnt(BdBannerVO vo, List<String> errors) {
		String value = vo.getClickCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("클릭수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("클릭수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 9) {
			errors.add("클릭수 값은 9자리를 넘을 수 없습니다.");
		}
	}

	/** 노출수 (EXPOSE_CNT) */
	private static void checkExposeCnt(BdBannerVO vo, List<String> errors) {
		String value = vo.getExposeCnt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("노출수 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("노출수 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 12) {
			errors.add("노출수 값은 12자리를 넘을 수 없습니다.");
		}
	}

	/** 새창여부 (NEW_WINDOW_YN) */
	private static void checkNewWindowYn(BdBannerVO vo, List<String> errors) {
		String value = vo.getNewWindowYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("새창여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(BdBannerVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(BdBannerVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(BdBannerVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(BdBannerVO vo, List<String> errors) {
		if (!ValidUtil.isEmpty(vo.getStartDt()) && !ValidUtil.isEmpty(vo.getEndDt()) && vo.getStartDt().compareTo(vo.getEndDt()) > 0) {
			errors.add("시작일자은(는) 종료일자보다 늦을 수 없습니다.");
		}
		if (AmtUtil.toDec(vo.getClickCnt()).compareTo(AmtUtil.toDec(vo.getExposeCnt())) > 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (클릭수 ≤ 노출수)");
		}
	}
}
