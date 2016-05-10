package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaLoanRepayVO.java
 * @Description : 대출상환 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     황보람         최초생성
 * @ 2023.05.06     최동욱         CSR-2023-0697 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaLoanRepayVO extends CmmDefaultVO {

	private static final long serialVersionUID = 908934701357889997L;

	/** 증권번호 */
	private String contNo;

	/** 상환순번 */
	private String repaySeq;

	/** 대출순번 */
	private String loanSeq;

	/** 상환일 */
	private String repayDt;

	/** 원금 */
	private String principalAmt;

	/** 이자 */
	private String interestAmt;

	/** 상환방법 */
	private String repayMethodCd;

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
	 * 상환순번을(를) 반환한다.
	 * @return repaySeq
	 */
	public String getRepaySeq() {
		return repaySeq;
	}

	/**
	 * 상환순번을(를) 설정한다.
	 * @param repaySeq
	 */
	public void setRepaySeq(String repaySeq) {
		this.repaySeq = repaySeq;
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
	 * 원금을(를) 반환한다.
	 * @return principalAmt
	 */
	public String getPrincipalAmt() {
		return principalAmt;
	}

	/**
	 * 원금을(를) 설정한다.
	 * @param principalAmt
	 */
	public void setPrincipalAmt(String principalAmt) {
		this.principalAmt = principalAmt;
	}

	/**
	 * 이자을(를) 반환한다.
	 * @return interestAmt
	 */
	public String getInterestAmt() {
		return interestAmt;
	}

	/**
	 * 이자을(를) 설정한다.
	 * @param interestAmt
	 */
	public void setInterestAmt(String interestAmt) {
		this.interestAmt = interestAmt;
	}

	/**
	 * 상환방법을(를) 반환한다.
	 * @return repayMethodCd
	 */
	public String getRepayMethodCd() {
		return repayMethodCd;
	}

	/**
	 * 상환방법을(를) 설정한다.
	 * @param repayMethodCd
	 */
	public void setRepayMethodCd(String repayMethodCd) {
		this.repayMethodCd = repayMethodCd;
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
