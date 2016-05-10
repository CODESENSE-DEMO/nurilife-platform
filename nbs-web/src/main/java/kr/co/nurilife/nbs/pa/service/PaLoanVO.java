package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaLoanVO.java
 * @Description : 약관대출 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     황보람         최초생성
 * @ 2022.10.24     황보람         CSR-2022-0882 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaLoanVO extends CmmDefaultVO {

	private static final long serialVersionUID = 445568269857194716L;

	/** 증권번호 */
	private String contNo;

	/** 대출순번 */
	private String loanSeq;

	/** 대출일 */
	private String loanDt;

	/** 대출금액 */
	private String loanAmt;

	/** 대출이율 */
	private String loanRate;

	/** 대출잔액 */
	private String balanceAmt;

	/** 대출한도 */
	private String maxLoanAmt;

	/** 상환일 */
	private String repayDt;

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
	 * 대출순번을(를) 반환한다.
	 * @return loanSeq
	 */
	public String getLoanSeq() {
		return loanSeq;
	}

	/**
	 * 대출순번을(를) 설정한다.
	 * @param loanSeq
	 */
	public void setLoanSeq(String loanSeq) {
		this.loanSeq = loanSeq;
	}

	/**
	 * 대출일을(를) 반환한다.
	 * @return loanDt
	 */
	public String getLoanDt() {
		return loanDt;
	}

	/**
	 * 대출일을(를) 설정한다.
	 * @param loanDt
	 */
	public void setLoanDt(String loanDt) {
		this.loanDt = loanDt;
	}

	/**
	 * 대출금액을(를) 반환한다.
	 * @return loanAmt
	 */
	public String getLoanAmt() {
		return loanAmt;
	}

	/**
	 * 대출금액을(를) 설정한다.
	 * @param loanAmt
	 */
	public void setLoanAmt(String loanAmt) {
		this.loanAmt = loanAmt;
	}

	/**
	 * 대출이율을(를) 반환한다.
	 * @return loanRate
	 */
	public String getLoanRate() {
		return loanRate;
	}

	/**
	 * 대출이율을(를) 설정한다.
	 * @param loanRate
	 */
	public void setLoanRate(String loanRate) {
		this.loanRate = loanRate;
	}

	/**
	 * 대출잔액을(를) 반환한다.
	 * @return balanceAmt
	 */
	public String getBalanceAmt() {
		return balanceAmt;
	}

	/**
	 * 대출잔액을(를) 설정한다.
	 * @param balanceAmt
	 */
	public void setBalanceAmt(String balanceAmt) {
		this.balanceAmt = balanceAmt;
	}

	/**
	 * 대출한도을(를) 반환한다.
	 * @return maxLoanAmt
	 */
	public String getMaxLoanAmt() {
		return maxLoanAmt;
	}

	/**
	 * 대출한도을(를) 설정한다.
	 * @param maxLoanAmt
	 */
	public void setMaxLoanAmt(String maxLoanAmt) {
		this.maxLoanAmt = maxLoanAmt;
	}

	/**
	 * 상환일을(를) 반환한다.
	 * @return repayDt
	 */
	public String getRepayDt() {
		return repayDt;
	}

	/**
	 * 상환일을(를) 설정한다.
	 * @param repayDt
	 */
	public void setRepayDt(String repayDt) {
		this.repayDt = repayDt;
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
