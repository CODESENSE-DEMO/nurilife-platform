package kr.co.nurilife.fis.iv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvLoanVO.java
 * @Description : 대출자산 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     최동욱         최초생성
 * @ 2024.03.18     박지영         CSR-2024-0148 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class IvLoanVO extends CmmDefaultVO {

	private static final long serialVersionUID = 289948027233692000L;

	/** 대출번호 */
	private String loanNo;

	/** 차주명 */
	private String borrowerNm;

	/** 대출유형 */
	private String loanTypeCd;

	/** 실행일자 */
	private String execDt;

	/** 만기일자 */
	private String expireDt;

	/** 대출금액 */
	private String loanAmt;

	/** 잔액금액 */
	private String balanceAmt;

	/** 이율 */
	private String intRate;

	/** 담보금액 */
	private String collateralAmt;

	/** 연체일수 */
	private String overdueDays;

	/** 금리재산정여부 */
	private String refixYn;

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

	public String getLoanNo() {
		return loanNo;
	}

	public void setLoanNo(String loanNo) {
		this.loanNo = loanNo;
	}

	public String getBorrowerNm() {
		return borrowerNm;
	}

	public void setBorrowerNm(String borrowerNm) {
		this.borrowerNm = borrowerNm;
	}

	public String getLoanTypeCd() {
		return loanTypeCd;
	}

	public void setLoanTypeCd(String loanTypeCd) {
		this.loanTypeCd = loanTypeCd;
	}

	public String getExecDt() {
		return execDt;
	}

	public void setExecDt(String execDt) {
		this.execDt = execDt;
	}

	public String getExpireDt() {
		return expireDt;
	}

	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	public String getLoanAmt() {
		return loanAmt;
	}

	public void setLoanAmt(String loanAmt) {
		this.loanAmt = loanAmt;
	}

	public String getBalanceAmt() {
		return balanceAmt;
	}

	public void setBalanceAmt(String balanceAmt) {
		this.balanceAmt = balanceAmt;
	}

	public String getIntRate() {
		return intRate;
	}

	public void setIntRate(String intRate) {
		this.intRate = intRate;
	}

	public String getCollateralAmt() {
		return collateralAmt;
	}

	public void setCollateralAmt(String collateralAmt) {
		this.collateralAmt = collateralAmt;
	}

	public String getOverdueDays() {
		return overdueDays;
	}

	public void setOverdueDays(String overdueDays) {
		this.overdueDays = overdueDays;
	}

	public String getRefixYn() {
		return refixYn;
	}

	public void setRefixYn(String refixYn) {
		this.refixYn = refixYn;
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
