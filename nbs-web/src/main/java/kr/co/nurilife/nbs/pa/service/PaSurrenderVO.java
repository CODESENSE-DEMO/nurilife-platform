package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaSurrenderVO.java
 * @Description : 해약 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.17     황보람         최초생성
 * @ 2021.03.26     이정민         CSR-2021-0755 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaSurrenderVO extends CmmDefaultVO {

	private static final long serialVersionUID = 257094290786685390L;

	/** 증권번호 */
	private String contNo;

	/** 신청일 */
	private String reqDt;

	/** 해약일 */
	private String surrenderDt;

	/** 책임준비금 */
	private String reserveAmt;

	/** 해약공제액 */
	private String deductAmt;

	/** 약관대출잔액 */
	private String loanBalance;

	/** 미납보험료 */
	private String unpaidPremium;

	/** 해약환급금 */
	private String surrenderAmt;

	/** 원천징수세액 */
	private String taxAmt;

	/** 실지급액 */
	private String payAmt;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 처리상태 */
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
	 * 증권번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 증권번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 신청일을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 신청일을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 해약일을(를) 반환한다.
	 * @return surrenderDt
	 */
	public String getSurrenderDt() {
		return surrenderDt;
	}

	/**
	 * 해약일을(를) 설정한다.
	 * @param surrenderDt
	 */
	public void setSurrenderDt(String surrenderDt) {
		this.surrenderDt = surrenderDt;
	}

	/**
	 * 책임준비금을(를) 반환한다.
	 * @return reserveAmt
	 */
	public String getReserveAmt() {
		return reserveAmt;
	}

	/**
	 * 책임준비금을(를) 설정한다.
	 * @param reserveAmt
	 */
	public void setReserveAmt(String reserveAmt) {
		this.reserveAmt = reserveAmt;
	}

	/**
	 * 해약공제액을(를) 반환한다.
	 * @return deductAmt
	 */
	public String getDeductAmt() {
		return deductAmt;
	}

	/**
	 * 해약공제액을(를) 설정한다.
	 * @param deductAmt
	 */
	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	/**
	 * 약관대출잔액을(를) 반환한다.
	 * @return loanBalance
	 */
	public String getLoanBalance() {
		return loanBalance;
	}

	/**
	 * 약관대출잔액을(를) 설정한다.
	 * @param loanBalance
	 */
	public void setLoanBalance(String loanBalance) {
		this.loanBalance = loanBalance;
	}

	/**
	 * 미납보험료을(를) 반환한다.
	 * @return unpaidPremium
	 */
	public String getUnpaidPremium() {
		return unpaidPremium;
	}

	/**
	 * 미납보험료을(를) 설정한다.
	 * @param unpaidPremium
	 */
	public void setUnpaidPremium(String unpaidPremium) {
		this.unpaidPremium = unpaidPremium;
	}

	/**
	 * 해약환급금을(를) 반환한다.
	 * @return surrenderAmt
	 */
	public String getSurrenderAmt() {
		return surrenderAmt;
	}

	/**
	 * 해약환급금을(를) 설정한다.
	 * @param surrenderAmt
	 */
	public void setSurrenderAmt(String surrenderAmt) {
		this.surrenderAmt = surrenderAmt;
	}

	/**
	 * 원천징수세액을(를) 반환한다.
	 * @return taxAmt
	 */
	public String getTaxAmt() {
		return taxAmt;
	}

	/**
	 * 원천징수세액을(를) 설정한다.
	 * @param taxAmt
	 */
	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
	}

	/**
	 * 실지급액을(를) 반환한다.
	 * @return payAmt
	 */
	public String getPayAmt() {
		return payAmt;
	}

	/**
	 * 실지급액을(를) 설정한다.
	 * @param payAmt
	 */
	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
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
	 * 처리상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 처리상태을(를) 설정한다.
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
