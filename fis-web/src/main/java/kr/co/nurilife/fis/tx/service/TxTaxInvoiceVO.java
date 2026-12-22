package kr.co.nurilife.fis.tx.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceVO.java
 * @Description : 세금계산서 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxTaxInvoiceVO extends CmmDefaultVO {

	private static final long serialVersionUID = 349731243737602502L;

	/** 계산서번호 */
	private String invoiceNo;

	/** 작성일자 */
	private String writeDt;

	/** 전송일자 */
	private String sendDt;

	/** 공급자사업자번호 */
	private String supplierBizNo;

	/** 매입자사업자번호 */
	private String buyerBizNo;

	/** 매입자명 */
	private String buyerNm;

	/** 공급금액 */
	private String supplyAmt;

	/** 세액금액 */
	private String taxAmt;

	/** 계산서유형 */
	private String invoiceTypeCd;

	/** 국세청승인번호 */
	private String ntsAprvNo;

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

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getWriteDt() {
		return writeDt;
	}

	public void setWriteDt(String writeDt) {
		this.writeDt = writeDt;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getSupplierBizNo() {
		return supplierBizNo;
	}

	public void setSupplierBizNo(String supplierBizNo) {
		this.supplierBizNo = supplierBizNo;
	}

	public String getBuyerBizNo() {
		return buyerBizNo;
	}

	public void setBuyerBizNo(String buyerBizNo) {
		this.buyerBizNo = buyerBizNo;
	}

	public String getBuyerNm() {
		return buyerNm;
	}

	public void setBuyerNm(String buyerNm) {
		this.buyerNm = buyerNm;
	}

	public String getSupplyAmt() {
		return supplyAmt;
	}

	public void setSupplyAmt(String supplyAmt) {
		this.supplyAmt = supplyAmt;
	}

	public String getTaxAmt() {
		return taxAmt;
	}

	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
	}

	public String getInvoiceTypeCd() {
		return invoiceTypeCd;
	}

	public void setInvoiceTypeCd(String invoiceTypeCd) {
		this.invoiceTypeCd = invoiceTypeCd;
	}

	public String getNtsAprvNo() {
		return ntsAprvNo;
	}

	public void setNtsAprvNo(String ntsAprvNo) {
		this.ntsAprvNo = ntsAprvNo;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
	}

	public String getRegId() {
		return regId;
	}

	public void setRegId(String regId) {
		this.regId = regId;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getUpdId() {
		return updId;
	}

	public void setUpdId(String updId) {
		this.updId = updId;
	}

	public String getUpdDt() {
		return updDt;
	}

	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
