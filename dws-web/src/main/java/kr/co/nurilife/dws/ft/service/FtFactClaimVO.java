package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactClaimVO.java
 * @Description : 보험금팩트 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     황보람         최초생성
 * @ 2019.02.19     강민호         CSR-2019-0712 상품 개정 반영
 * @ 2019.09.06     조은비         CSR-2019-0344 정렬순서 변경
 * @ 2022.10.12     한승우         CSR-2022-0043 상품 개정 반영
 * @ 2023.06.02     장혜린         CSR-2023-0289 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactClaimVO extends CmmDefaultVO {

	private static final long serialVersionUID = 574438524119544897L;

	/** 팩트번호 */
	private String factClaimNo;

	/** 기준일자 */
	private String baseDt;

	/** 청구번호 */
	private String claimNo;

	/** 상품키 */
	private String prodKey;

	/** 청구명 */
	private String claimNm;

	/** 청구건수 */
	private String claimCnt;

	/** 청구금액 */
	private String claimAmt;

	/** 지급금액 */
	private String payAmt;

	/** 부지급금액 */
	private String rejectAmt;

	/** 처리일수 */
	private String procDays;

	/** 조사여부 */
	private String surveyYn;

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
	 * 팩트번호을(를) 반환한다.
	 * @return factClaimNo
	 */
	public String getFactClaimNo() {
		return factClaimNo;
	}

	/**
	 * 팩트번호을(를) 설정한다.
	 * @param factClaimNo
	 */
	public void setFactClaimNo(String factClaimNo) {
		this.factClaimNo = factClaimNo;
	}

	/**
	 * 기준일자을(를) 반환한다.
	 * @return baseDt
	 */
	public String getBaseDt() {
		return baseDt;
	}

	/**
	 * 기준일자을(를) 설정한다.
	 * @param baseDt
	 */
	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
	}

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
	 * 상품키을(를) 반환한다.
	 * @return prodKey
	 */
	public String getProdKey() {
		return prodKey;
	}

	/**
	 * 상품키을(를) 설정한다.
	 * @param prodKey
	 */
	public void setProdKey(String prodKey) {
		this.prodKey = prodKey;
	}

	/**
	 * 청구명을(를) 반환한다.
	 * @return claimNm
	 */
	public String getClaimNm() {
		return claimNm;
	}

	/**
	 * 청구명을(를) 설정한다.
	 * @param claimNm
	 */
	public void setClaimNm(String claimNm) {
		this.claimNm = claimNm;
	}

	/**
	 * 청구건수을(를) 반환한다.
	 * @return claimCnt
	 */
	public String getClaimCnt() {
		return claimCnt;
	}

	/**
	 * 청구건수을(를) 설정한다.
	 * @param claimCnt
	 */
	public void setClaimCnt(String claimCnt) {
		this.claimCnt = claimCnt;
	}

	/**
	 * 청구금액을(를) 반환한다.
	 * @return claimAmt
	 */
	public String getClaimAmt() {
		return claimAmt;
	}

	/**
	 * 청구금액을(를) 설정한다.
	 * @param claimAmt
	 */
	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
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
	 * 부지급금액을(를) 반환한다.
	 * @return rejectAmt
	 */
	public String getRejectAmt() {
		return rejectAmt;
	}

	/**
	 * 부지급금액을(를) 설정한다.
	 * @param rejectAmt
	 */
	public void setRejectAmt(String rejectAmt) {
		this.rejectAmt = rejectAmt;
	}

	/**
	 * 처리일수을(를) 반환한다.
	 * @return procDays
	 */
	public String getProcDays() {
		return procDays;
	}

	/**
	 * 처리일수을(를) 설정한다.
	 * @param procDays
	 */
	public void setProcDays(String procDays) {
		this.procDays = procDays;
	}

	/**
	 * 조사여부을(를) 반환한다.
	 * @return surveyYn
	 */
	public String getSurveyYn() {
		return surveyYn;
	}

	/**
	 * 조사여부을(를) 설정한다.
	 * @param surveyYn
	 */
	public void setSurveyYn(String surveyYn) {
		this.surveyYn = surveyYn;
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
