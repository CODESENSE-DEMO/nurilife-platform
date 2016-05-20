package kr.co.nurilife.nbs.cl.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClPaymentVO.java
 * @Description : 보험금지급 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     이정민         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ClPaymentVO extends CmmDefaultVO {

	private static final long serialVersionUID = 676643237980555355L;

	/** 청구번호 */
	private String claimNo;

	/** 지급순번 */
	private String paySeq;

	/** 지급특약 */
	private String riderCd;

	/** 지급유형 */
	private String payTypeCd;

	/** 지급금액 */
	private String payAmt;

	/** 공제금액 */
	private String deductAmt;

	/** 지급일 */
	private String payDt;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 상태 */
	private String statCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 청구번호을(를) 반환한다.
	 * @return claimNo
	 */
	public String getClaimNo() {
		return claimNo;
	}

	/**
	 * 청구번호을(를) 설정한다.
	 * @param claimNo
	 */
	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	/**
	 * 지급순번을(를) 반환한다.
	 * @return paySeq
	 */
	public String getPaySeq() {
		return paySeq;
	}

	/**
	 * 지급순번을(를) 설정한다.
	 * @param paySeq
	 */
	public void setPaySeq(String paySeq) {
		this.paySeq = paySeq;
	}

	/**
	 * 지급특약을(를) 반환한다.
	 * @return riderCd
	 */
	public String getRiderCd() {
		return riderCd;
	}

	/**
	 * 지급특약을(를) 설정한다.
	 * @param riderCd
	 */
	public void setRiderCd(String riderCd) {
		this.riderCd = riderCd;
	}

	/**
	 * 지급유형을(를) 반환한다.
	 * @return payTypeCd
	 */
	public String getPayTypeCd() {
		return payTypeCd;
	}

	/**
	 * 지급유형을(를) 설정한다.
	 * @param payTypeCd
	 */
	public void setPayTypeCd(String payTypeCd) {
		this.payTypeCd = payTypeCd;
	}

	/**
	 * 지급금액을(를) 반환한다.
	 * @return payAmt
	 */
	public String getPayAmt() {
		return payAmt;
	}

	/**
	 * 지급금액을(를) 설정한다.
	 * @param payAmt
	 */
	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	/**
	 * 공제금액을(를) 반환한다.
	 * @return deductAmt
	 */
	public String getDeductAmt() {
		return deductAmt;
	}

	/**
	 * 공제금액을(를) 설정한다.
	 * @param deductAmt
	 */
	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	/**
	 * 지급일을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 지급일을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	/**
	 * 은행코드을(를) 반환한다.
	 * @return bankCd
	 */
	public String getBankCd() {
		return bankCd;
	}

	/**
	 * 은행코드을(를) 설정한다.
	 * @param bankCd
	 */
	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	/**
	 * 계좌번호을(를) 반환한다.
	 * @return acctNo
	 */
	public String getAcctNo() {
		return acctNo;
	}

	/**
	 * 계좌번호을(를) 설정한다.
	 * @param acctNo
	 */
	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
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
