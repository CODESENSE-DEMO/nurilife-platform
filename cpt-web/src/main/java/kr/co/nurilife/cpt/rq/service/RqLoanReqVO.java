package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqLoanReqVO.java
 * @Description : 보험계약대출신청 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     서준호         최초생성
 * @ 2020.06.21     최동욱         CSR-2020-0466 컬럼 추가에 따른 수정
 * @ 2022.10.02     윤태식         CSR-2022-0684 차세대 전환 대응
 * @ 2022.11.28     윤태식         CSR-2022-0759 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqLoanReqVO extends CmmDefaultVO {

	private static final long serialVersionUID = 887453407917341461L;

	/** 대출신청번호 */
	private String loanReqNo;

	/** 계약번호 */
	private String contNo;

	/** 회원명 */
	private String memberNm;

	/** 신청일자 */
	private String reqDt;

	/** 대출가능금액 */
	private String limitAmt;

	/** 신청금액 */
	private String reqAmt;

	/** 적용이율 */
	private String intRate;

	/** 입금은행 */
	private String bankCd;

	/** 입금계좌번호 */
	private String acctNo;

	/** 지급예정일자 */
	private String expectPayDt;

	/** 자동연장여부 */
	private String revolvingYn;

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
	 * 대출신청번호을(를) 반환한다.
	 * @return loanReqNo
	 */
	public String getLoanReqNo() {
		return loanReqNo;
	}

	/**
	 * 대출신청번호을(를) 설정한다.
	 * @param loanReqNo
	 */
	public void setLoanReqNo(String loanReqNo) {
		this.loanReqNo = loanReqNo;
	}

	/**
	 * 계약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 계약번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 회원명을(를) 반환한다.
	 * @return memberNm
	 */
	public String getMemberNm() {
		return memberNm;
	}

	/**
	 * 회원명을(를) 설정한다.
	 * @param memberNm
	 */
	public void setMemberNm(String memberNm) {
		this.memberNm = memberNm;
	}

	/**
	 * 신청일자을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 신청일자을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 대출가능금액을(를) 반환한다.
	 * @return limitAmt
	 */
	public String getLimitAmt() {
		return limitAmt;
	}

	/**
	 * 대출가능금액을(를) 설정한다.
	 * @param limitAmt
	 */
	public void setLimitAmt(String limitAmt) {
		this.limitAmt = limitAmt;
	}

	/**
	 * 신청금액을(를) 반환한다.
	 * @return reqAmt
	 */
	public String getReqAmt() {
		return reqAmt;
	}

	/**
	 * 신청금액을(를) 설정한다.
	 * @param reqAmt
	 */
	public void setReqAmt(String reqAmt) {
		this.reqAmt = reqAmt;
	}

	/**
	 * 적용이율을(를) 반환한다.
	 * @return intRate
	 */
	public String getIntRate() {
		return intRate;
	}

	/**
	 * 적용이율을(를) 설정한다.
	 * @param intRate
	 */
	public void setIntRate(String intRate) {
		this.intRate = intRate;
	}

	/**
	 * 입금은행을(를) 반환한다.
	 * @return bankCd
	 */
	public String getBankCd() {
		return bankCd;
	}

	/**
	 * 입금은행을(를) 설정한다.
	 * @param bankCd
	 */
	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	/**
	 * 입금계좌번호을(를) 반환한다.
	 * @return acctNo
	 */
	public String getAcctNo() {
		return acctNo;
	}

	/**
	 * 입금계좌번호을(를) 설정한다.
	 * @param acctNo
	 */
	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	/**
	 * 지급예정일자을(를) 반환한다.
	 * @return expectPayDt
	 */
	public String getExpectPayDt() {
		return expectPayDt;
	}

	/**
	 * 지급예정일자을(를) 설정한다.
	 * @param expectPayDt
	 */
	public void setExpectPayDt(String expectPayDt) {
		this.expectPayDt = expectPayDt;
	}

	/**
	 * 자동연장여부을(를) 반환한다.
	 * @return revolvingYn
	 */
	public String getRevolvingYn() {
		return revolvingYn;
	}

	/**
	 * 자동연장여부을(를) 설정한다.
	 * @param revolvingYn
	 */
	public void setRevolvingYn(String revolvingYn) {
		this.revolvingYn = revolvingYn;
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
