package kr.co.nurilife.sfa.cm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionDtlVO.java
 * @Description : 시책 상세 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     임재현         최초생성
 * @ 2016.09.07     최동욱         CSR-2016-0893 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmPromotionDtlVO extends CmmDefaultVO {

	private static final long serialVersionUID = 592514286200840874L;

	/** 시책번호 */
	private String promoNo;

	/** 상세순번 */
	private String dtlSeq;

	/** 시책명 */
	private String promoNm;

	/** 최소보험료금액 */
	private String minPremAmt;

	/** 항목코드 */
	private String itemCd;

	/** 항목명 */
	private String itemNm;

	/** 항목유형 */
	private String itemTypeCd;

	/** 수량 */
	private String itemQty;

	/** 단위금액 */
	private String unitAmt;

	/** 상세금액 */
	private String dtlAmt;

	/** 관리번호 */
	private String mgmtNo;

	/** 정렬순서 */
	private String sortOrdr;

	/** 상세비고 */
	private String dtlRmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 시책번호을(를) 반환한다.
	 * @return promoNo
	 */
	public String getPromoNo() {
		return promoNo;
	}

	/**
	 * 시책번호을(를) 설정한다.
	 * @param promoNo
	 */
	public void setPromoNo(String promoNo) {
		this.promoNo = promoNo;
	}

	/**
	 * 상세순번을(를) 반환한다.
	 * @return dtlSeq
	 */
	public String getDtlSeq() {
		return dtlSeq;
	}

	/**
	 * 상세순번을(를) 설정한다.
	 * @param dtlSeq
	 */
	public void setDtlSeq(String dtlSeq) {
		this.dtlSeq = dtlSeq;
	}

	/**
	 * 시책명을(를) 반환한다.
	 * @return promoNm
	 */
	public String getPromoNm() {
		return promoNm;
	}

	/**
	 * 시책명을(를) 설정한다.
	 * @param promoNm
	 */
	public void setPromoNm(String promoNm) {
		this.promoNm = promoNm;
	}

	/**
	 * 최소보험료금액을(를) 반환한다.
	 * @return minPremAmt
	 */
	public String getMinPremAmt() {
		return minPremAmt;
	}

	/**
	 * 최소보험료금액을(를) 설정한다.
	 * @param minPremAmt
	 */
	public void setMinPremAmt(String minPremAmt) {
		this.minPremAmt = minPremAmt;
	}

	/**
	 * 항목코드을(를) 반환한다.
	 * @return itemCd
	 */
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * 항목코드을(를) 설정한다.
	 * @param itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	/**
	 * 항목명을(를) 반환한다.
	 * @return itemNm
	 */
	public String getItemNm() {
		return itemNm;
	}

	/**
	 * 항목명을(를) 설정한다.
	 * @param itemNm
	 */
	public void setItemNm(String itemNm) {
		this.itemNm = itemNm;
	}

	/**
	 * 항목유형을(를) 반환한다.
	 * @return itemTypeCd
	 */
	public String getItemTypeCd() {
		return itemTypeCd;
	}

	/**
	 * 항목유형을(를) 설정한다.
	 * @param itemTypeCd
	 */
	public void setItemTypeCd(String itemTypeCd) {
		this.itemTypeCd = itemTypeCd;
	}

	/**
	 * 수량을(를) 반환한다.
	 * @return itemQty
	 */
	public String getItemQty() {
		return itemQty;
	}

	/**
	 * 수량을(를) 설정한다.
	 * @param itemQty
	 */
	public void setItemQty(String itemQty) {
		this.itemQty = itemQty;
	}

	/**
	 * 단위금액을(를) 반환한다.
	 * @return unitAmt
	 */
	public String getUnitAmt() {
		return unitAmt;
	}

	/**
	 * 단위금액을(를) 설정한다.
	 * @param unitAmt
	 */
	public void setUnitAmt(String unitAmt) {
		this.unitAmt = unitAmt;
	}

	/**
	 * 상세금액을(를) 반환한다.
	 * @return dtlAmt
	 */
	public String getDtlAmt() {
		return dtlAmt;
	}

	/**
	 * 상세금액을(를) 설정한다.
	 * @param dtlAmt
	 */
	public void setDtlAmt(String dtlAmt) {
		this.dtlAmt = dtlAmt;
	}

	/**
	 * 관리번호을(를) 반환한다.
	 * @return mgmtNo
	 */
	public String getMgmtNo() {
		return mgmtNo;
	}

	/**
	 * 관리번호을(를) 설정한다.
	 * @param mgmtNo
	 */
	public void setMgmtNo(String mgmtNo) {
		this.mgmtNo = mgmtNo;
	}

	/**
	 * 정렬순서을(를) 반환한다.
	 * @return sortOrdr
	 */
	public String getSortOrdr() {
		return sortOrdr;
	}

	/**
	 * 정렬순서을(를) 설정한다.
	 * @param sortOrdr
	 */
	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
	}

	/**
	 * 상세비고을(를) 반환한다.
	 * @return dtlRmkCn
	 */
	public String getDtlRmkCn() {
		return dtlRmkCn;
	}

	/**
	 * 상세비고을(를) 설정한다.
	 * @param dtlRmkCn
	 */
	public void setDtlRmkCn(String dtlRmkCn) {
		this.dtlRmkCn = dtlRmkCn;
	}

	/**
	 * 등록자ID을(를) 반환한다.
	 * @return regId
	 */
	public String getRegId() {
		return regId;
	}

	/**
	 * 등록자ID을(를) 설정한다.
	 * @param regId
	 */
	public void setRegId(String regId) {
		this.regId = regId;
	}

	/**
	 * 등록일시을(를) 반환한다.
	 * @return regDt
	 */
	public String getRegDt() {
		return regDt;
	}

	/**
	 * 등록일시을(를) 설정한다.
	 * @param regDt
	 */
	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	/**
	 * 수정자ID을(를) 반환한다.
	 * @return updId
	 */
	public String getUpdId() {
		return updId;
	}

	/**
	 * 수정자ID을(를) 설정한다.
	 * @param updId
	 */
	public void setUpdId(String updId) {
		this.updId = updId;
	}

	/**
	 * 수정일시을(를) 반환한다.
	 * @return updDt
	 */
	public String getUpdDt() {
		return updDt;
	}

	/**
	 * 수정일시을(를) 설정한다.
	 * @param updDt
	 */
	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
