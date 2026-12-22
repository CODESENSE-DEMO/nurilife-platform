package kr.co.nurilife.sfa.ld.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdDbPurchaseVO.java
 * @Description : DB구매 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     윤태식         최초생성
 * @ 2018.04.07     최동욱         CSR-2018-0283 컬럼 추가에 따른 수정
 * @ 2020.03.14     권혁진         CSR-2020-0263 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdDbPurchaseVO extends CmmDefaultVO {

	private static final long serialVersionUID = 237671074337471872L;

	/** 구매번호 */
	private String purchaseNo;

	/** 공급업체명 */
	private String supplierNm;

	/** 구매일자 */
	private String purchaseDt;

	/** DB유형 */
	private String dbTypeCd;

	/** 구매건수 */
	private String purchaseCnt;

	/** 유효건수 */
	private String validCnt;

	/** 건당단가 */
	private String unitPrice;

	/** 구매금액 */
	private String purchaseAmt;

	/** 사용만료일자 */
	private String expireDt;

	/** 반품여부 */
	private String returnYn;

	/** 상태 */
	private String statCd;

	/** 처리자 */
	private String procUserId;

	/** 비고 */
	private String rmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 구매번호을(를) 반환한다.
	 * @return purchaseNo
	 */
	public String getPurchaseNo() {
		return purchaseNo;
	}

	/**
	 * 구매번호을(를) 설정한다.
	 * @param purchaseNo
	 */
	public void setPurchaseNo(String purchaseNo) {
		this.purchaseNo = purchaseNo;
	}

	/**
	 * 공급업체명을(를) 반환한다.
	 * @return supplierNm
	 */
	public String getSupplierNm() {
		return supplierNm;
	}

	/**
	 * 공급업체명을(를) 설정한다.
	 * @param supplierNm
	 */
	public void setSupplierNm(String supplierNm) {
		this.supplierNm = supplierNm;
	}

	/**
	 * 구매일자을(를) 반환한다.
	 * @return purchaseDt
	 */
	public String getPurchaseDt() {
		return purchaseDt;
	}

	/**
	 * 구매일자을(를) 설정한다.
	 * @param purchaseDt
	 */
	public void setPurchaseDt(String purchaseDt) {
		this.purchaseDt = purchaseDt;
	}

	/**
	 * DB유형을(를) 반환한다.
	 * @return dbTypeCd
	 */
	public String getDbTypeCd() {
		return dbTypeCd;
	}

	/**
	 * DB유형을(를) 설정한다.
	 * @param dbTypeCd
	 */
	public void setDbTypeCd(String dbTypeCd) {
		this.dbTypeCd = dbTypeCd;
	}

	/**
	 * 구매건수을(를) 반환한다.
	 * @return purchaseCnt
	 */
	public String getPurchaseCnt() {
		return purchaseCnt;
	}

	/**
	 * 구매건수을(를) 설정한다.
	 * @param purchaseCnt
	 */
	public void setPurchaseCnt(String purchaseCnt) {
		this.purchaseCnt = purchaseCnt;
	}

	/**
	 * 유효건수을(를) 반환한다.
	 * @return validCnt
	 */
	public String getValidCnt() {
		return validCnt;
	}

	/**
	 * 유효건수을(를) 설정한다.
	 * @param validCnt
	 */
	public void setValidCnt(String validCnt) {
		this.validCnt = validCnt;
	}

	/**
	 * 건당단가을(를) 반환한다.
	 * @return unitPrice
	 */
	public String getUnitPrice() {
		return unitPrice;
	}

	/**
	 * 건당단가을(를) 설정한다.
	 * @param unitPrice
	 */
	public void setUnitPrice(String unitPrice) {
		this.unitPrice = unitPrice;
	}

	/**
	 * 구매금액을(를) 반환한다.
	 * @return purchaseAmt
	 */
	public String getPurchaseAmt() {
		return purchaseAmt;
	}

	/**
	 * 구매금액을(를) 설정한다.
	 * @param purchaseAmt
	 */
	public void setPurchaseAmt(String purchaseAmt) {
		this.purchaseAmt = purchaseAmt;
	}

	/**
	 * 사용만료일자을(를) 반환한다.
	 * @return expireDt
	 */
	public String getExpireDt() {
		return expireDt;
	}

	/**
	 * 사용만료일자을(를) 설정한다.
	 * @param expireDt
	 */
	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	/**
	 * 반품여부을(를) 반환한다.
	 * @return returnYn
	 */
	public String getReturnYn() {
		return returnYn;
	}

	/**
	 * 반품여부을(를) 설정한다.
	 * @param returnYn
	 */
	public void setReturnYn(String returnYn) {
		this.returnYn = returnYn;
	}

	/**
	 * 상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 처리자을(를) 반환한다.
	 * @return procUserId
	 */
	public String getProcUserId() {
		return procUserId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param procUserId
	 */
	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	/**
	 * 비고을(를) 반환한다.
	 * @return rmkCn
	 */
	public String getRmkCn() {
		return rmkCn;
	}

	/**
	 * 비고을(를) 설정한다.
	 * @param rmkCn
	 */
	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
