package kr.co.nurilife.fis.fa.service;

import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FaDisposalValidator.java
 * @Description : 자산처분 입력값/업무규칙 검증
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class FaDisposalValidator {

	private FaDisposalValidator() {
	}

	/** 오류가 하나라도 있으면 BizRuleException */
	public static void check(FaDisposalVO vo) {
		List<String> errors = validate(vo);
		if (!errors.isEmpty()) {
			throw new BizRuleException(errors);
		}
	}

	/** 오류 메시지 목록 (정상이면 빈 목록) */
	public static List<String> validate(FaDisposalVO vo) {
		List<String> errors = new ArrayList<String>();
		checkDisposalNo(vo, errors);
		checkAssetNo(vo, errors);
		checkDisposalDt(vo, errors);
		checkDisposalTypeCd(vo, errors);
		checkBookAmt(vo, errors);
		checkSaleAmt(vo, errors);
		checkGainLossAmt(vo, errors);
		checkBuyerNm(vo, errors);
		checkTaxInvoiceYn(vo, errors);
		checkStatCd(vo, errors);
		checkProcUserId(vo, errors);
		checkRmkCn(vo, errors);
		// 개별 항목이 모두 정상일 때만 항목 간 관계를 본다 (숫자/일자 변환 오류 방지)
		if (errors.isEmpty()) {
			checkRelation(vo, errors);
		}
		return errors;
	}

	/** 처분번호 (DISPOSAL_NO) */
	private static void checkDisposalNo(FaDisposalVO vo, List<String> errors) {
		String value = vo.getDisposalNo();
		if (ValidUtil.isEmpty(value)) {
			errors.add("처분번호은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("처분번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 자산번호 (ASSET_NO) */
	private static void checkAssetNo(FaDisposalVO vo, List<String> errors) {
		String value = vo.getAssetNo();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 14) {
			errors.add("자산번호 값이 너무 깁니다. (최대 14바이트)");
		}
	}

	/** 처분일자 (DISPOSAL_DT) */
	private static void checkDisposalDt(FaDisposalVO vo, List<String> errors) {
		String value = vo.getDisposalDt();
		if (ValidUtil.isEmpty(value)) {
			errors.add("처분일자은(는) 필수입니다.");
			return;
		}
		if (!DtUtil.isDate(value)) {
			errors.add("처분일자 일자가 올바르지 않습니다. (YYYYMMDD)");
		}
	}

	/** 처분유형 (DISPOSAL_TYPE_CD) */
	private static void checkDisposalTypeCd(FaDisposalVO vo, List<String> errors) {
		String value = vo.getDisposalTypeCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("처분유형 코드는 숫자 2자리입니다.");
		}
	}

	/** 장부금액 (BOOK_AMT) */
	private static void checkBookAmt(FaDisposalVO vo, List<String> errors) {
		String value = vo.getBookAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("장부금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("장부금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("장부금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매각금액 (SALE_AMT) */
	private static void checkSaleAmt(FaDisposalVO vo, List<String> errors) {
		String value = vo.getSaleAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("매각금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).signum() < 0) {
			errors.add("매각금액 값은 음수일 수 없습니다.");
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("매각금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 처분손익금액 (GAIN_LOSS_AMT) */
	private static void checkGainLossAmt(FaDisposalVO vo, List<String> errors) {
		String value = vo.getGainLossAmt();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!AmtUtil.isNumber(value)) {
			errors.add("처분손익금액 값이 숫자가 아닙니다.");
			return;
		}
		if (AmtUtil.toDec(value).abs().toBigInteger().toString().length() > 15) {
			errors.add("처분손익금액 값은 15자리를 넘을 수 없습니다.");
		}
	}

	/** 매수자명 (BUYER_NM) */
	private static void checkBuyerNm(FaDisposalVO vo, List<String> errors) {
		String value = vo.getBuyerNm();
		if (ValidUtil.isEmpty(value)) {
			errors.add("매수자명은(는) 필수입니다.");
			return;
		}
		if (ValidUtil.byteLen(value) > 100) {
			errors.add("매수자명 값이 너무 깁니다. (최대 100바이트)");
		}
	}

	/** 세금계산서여부 (TAX_INVOICE_YN) */
	private static void checkTaxInvoiceYn(FaDisposalVO vo, List<String> errors) {
		String value = vo.getTaxInvoiceYn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isYn(value)) {
			errors.add("세금계산서여부 값은 Y 또는 N 이어야 합니다.");
		}
	}

	/** 상태 (STAT_CD) */
	private static void checkStatCd(FaDisposalVO vo, List<String> errors) {
		String value = vo.getStatCd();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (!ValidUtil.isDigits(value) || value.length() != 2) {
			errors.add("상태 코드는 숫자 2자리입니다.");
		}
	}

	/** 처리자 (PROC_USER_ID) */
	private static void checkProcUserId(FaDisposalVO vo, List<String> errors) {
		String value = vo.getProcUserId();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 20) {
			errors.add("처리자 값이 너무 깁니다. (최대 20바이트)");
		}
	}

	/** 비고 (RMK_CN) */
	private static void checkRmkCn(FaDisposalVO vo, List<String> errors) {
		String value = vo.getRmkCn();
		if (ValidUtil.isEmpty(value)) {
			return;
		}
		if (ValidUtil.byteLen(value) > 1000) {
			errors.add("비고 값이 너무 깁니다. (최대 1000바이트)");
		}
	}

	/** 항목 간 관계 */
	private static void checkRelation(FaDisposalVO vo, List<String> errors) {
		if (AmtUtil.toDec(vo.getGainLossAmt()).compareTo(AmtUtil.toDec(vo.getSaleAmt()).subtract(AmtUtil.toDec(vo.getBookAmt()))) != 0) {
			errors.add("금액/건수 관계가 맞지 않습니다. (처분손익금액 = 매각금액 - 장부금액)");
		}
	}

	/** 산식으로 정해지는 항목을 다시 계산해 VO 에 채운다. */
	public static void calculate(FaDisposalVO vo) {
		// 처분손익금액 = 매각금액 - 장부금액
		vo.setGainLossAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSaleAmt()).subtract(AmtUtil.toDec(vo.getBookAmt()))));
	}
}
