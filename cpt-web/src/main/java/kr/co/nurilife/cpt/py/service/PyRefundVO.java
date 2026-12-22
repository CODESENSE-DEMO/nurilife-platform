package kr.co.nurilife.cpt.py.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyRefundVO.java
 * @Description : 환급금지급 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     김성훈         최초생성
 * @ 2021.11.23     조은비         CSR-2021-0296 차세대 전환 대응
 * @ 2023.05.11     김성훈         CSR-2023-0644 검색조건 기본값 변경
 * @ 2024.01.28     황보람         CSR-2024-0097 상품 개정 반영
 * @ 2024.02.03     서준호         CSR-2024-0101 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyRefundVO extends CmmDefaultVO {

	private static final long serialVersionUID = 864717174838605049L;

	/** 환급번호 */
	private String refundNo;

	/** 계약번호 */
	private String contNo;

	/** 회원명 */
	private String memberNm;

	/** 환급유형 */
	private String refundTypeCd;

	/** 발생일자 */
	private String occurDt;

	/** 지급일자 */
	private String payDt;

	/** 환급금액 */
	private String refundAmt;

	/** 이자금액 */
	private String interestAmt;

	/** 세금금액 */
	private String taxAmt;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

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
	 * 환급번호을(를) 반환한다.
	 * @return refundNo
	 */
	public String getRefundNo() {
		return refundNo;
	}

	/**
	 * 환급번호을(를) 설정한다.
	 * @param refundNo
	 */
	public void setRefundNo(String refundNo) {
		this.refundNo = refundNo;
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
	 * 환급유형을(를) 반환한다.
	 * @return refundTypeCd
	 */
	public String getRefundTypeCd() {
		return refundTypeCd;
	}

	/**
	 * 환급유형을(를) 설정한다.
	 * @param refundTypeCd
	 */
	public void setRefundTypeCd(String refundTypeCd) {
		this.refundTypeCd = refundTypeCd;
	}

	/**
	 * 발생일자을(를) 반환한다.
	 * @return occurDt
	 */
	public String getOccurDt() {
		return occurDt;
	}

	/**
	 * 발생일자을(를) 설정한다.
	 * @param occurDt
	 */
	public void setOccurDt(String occurDt) {
		this.occurDt = occurDt;
	}

	/**
	 * 지급일자을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 지급일자을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	/**
	 * 환급금액을(를) 반환한다.
	 * @return refundAmt
	 */
	public String getRefundAmt() {
		return refundAmt;
	}

	/**
	 * 환급금액을(를) 설정한다.
	 * @param refundAmt
	 */
	public void setRefundAmt(String refundAmt) {
		this.refundAmt = refundAmt;
	}

	/**
	 * 이자금액을(를) 반환한다.
	 * @return interestAmt
	 */
	public String getInterestAmt() {
		return interestAmt;
	}

	/**
	 * 이자금액을(를) 설정한다.
	 * @param interestAmt
	 */
	public void setInterestAmt(String interestAmt) {
		this.interestAmt = interestAmt;
	}

	/**
	 * 세금금액을(를) 반환한다.
	 * @return taxAmt
	 */
	public String getTaxAmt() {
		return taxAmt;
	}

	/**
	 * 세금금액을(를) 설정한다.
	 * @param taxAmt
	 */
	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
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
