package kr.co.nurilife.fis.fa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaDisposalVO.java
 * @Description : 자산처분 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     한승우         최초생성
 * @ 2013.06.22     강민호         CSR-2013-0682 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FaDisposalVO extends CmmDefaultVO {

	private static final long serialVersionUID = 895198402105243305L;

	/** 처분번호 */
	private String disposalNo;

	/** 자산번호 */
	private String assetNo;

	/** 처분일자 */
	private String disposalDt;

	/** 처분유형 */
	private String disposalTypeCd;

	/** 장부금액 */
	private String bookAmt;

	/** 매각금액 */
	private String saleAmt;

	/** 처분손익금액 */
	private String gainLossAmt;

	/** 매수자명 */
	private String buyerNm;

	/** 세금계산서여부 */
	private String taxInvoiceYn;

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

	public String getDisposalNo() {
		return disposalNo;
	}

	public void setDisposalNo(String disposalNo) {
		this.disposalNo = disposalNo;
	}

	public String getAssetNo() {
		return assetNo;
	}

	public void setAssetNo(String assetNo) {
		this.assetNo = assetNo;
	}

	public String getDisposalDt() {
		return disposalDt;
	}

	public void setDisposalDt(String disposalDt) {
		this.disposalDt = disposalDt;
	}

	public String getDisposalTypeCd() {
		return disposalTypeCd;
	}

	public void setDisposalTypeCd(String disposalTypeCd) {
		this.disposalTypeCd = disposalTypeCd;
	}

	public String getBookAmt() {
		return bookAmt;
	}

	public void setBookAmt(String bookAmt) {
		this.bookAmt = bookAmt;
	}

	public String getSaleAmt() {
		return saleAmt;
	}

	public void setSaleAmt(String saleAmt) {
		this.saleAmt = saleAmt;
	}

	public String getGainLossAmt() {
		return gainLossAmt;
	}

	public void setGainLossAmt(String gainLossAmt) {
		this.gainLossAmt = gainLossAmt;
	}

	public String getBuyerNm() {
		return buyerNm;
	}

	public void setBuyerNm(String buyerNm) {
		this.buyerNm = buyerNm;
	}

	public String getTaxInvoiceYn() {
		return taxInvoiceYn;
	}

	public void setTaxInvoiceYn(String taxInvoiceYn) {
		this.taxInvoiceYn = taxInvoiceYn;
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
