package kr.co.nurilife.sfa.ld.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdLeadVO.java
 * @Description : 가망고객 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     황보람         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdLeadVO extends CmmDefaultVO {

	private static final long serialVersionUID = 251307074302790888L;

	/** 가망고객번호 */
	private String leadNo;

	/** 가망고객명 */
	private String leadNm;

	/** 휴대폰번호 */
	private String mobileNo;

	/** 생년월일 */
	private String birthDt;

	/** 성별 */
	private String sexCd;

	/** 유입경로 */
	private String sourceCd;

	/** 관심상품 */
	private String interestProdCd;

	/** 예상보험료금액 */
	private String expectPremAmt;

	/** 담당설계사 */
	private String agentCd;

	/** 마케팅동의여부 */
	private String agreeYn;

	/** 동의만료일자 */
	private String agreeExpireDt;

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
	 * 가망고객번호을(를) 반환한다.
	 * @return leadNo
	 */
	public String getLeadNo() {
		return leadNo;
	}

	/**
	 * 가망고객번호을(를) 설정한다.
	 * @param leadNo
	 */
	public void setLeadNo(String leadNo) {
		this.leadNo = leadNo;
	}

	/**
	 * 가망고객명을(를) 반환한다.
	 * @return leadNm
	 */
	public String getLeadNm() {
		return leadNm;
	}

	/**
	 * 가망고객명을(를) 설정한다.
	 * @param leadNm
	 */
	public void setLeadNm(String leadNm) {
		this.leadNm = leadNm;
	}

	/**
	 * 휴대폰번호을(를) 반환한다.
	 * @return mobileNo
	 */
	public String getMobileNo() {
		return mobileNo;
	}

	/**
	 * 휴대폰번호을(를) 설정한다.
	 * @param mobileNo
	 */
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	/**
	 * 생년월일을(를) 반환한다.
	 * @return birthDt
	 */
	public String getBirthDt() {
		return birthDt;
	}

	/**
	 * 생년월일을(를) 설정한다.
	 * @param birthDt
	 */
	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	/**
	 * 성별을(를) 반환한다.
	 * @return sexCd
	 */
	public String getSexCd() {
		return sexCd;
	}

	/**
	 * 성별을(를) 설정한다.
	 * @param sexCd
	 */
	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	/**
	 * 유입경로을(를) 반환한다.
	 * @return sourceCd
	 */
	public String getSourceCd() {
		return sourceCd;
	}

	/**
	 * 유입경로을(를) 설정한다.
	 * @param sourceCd
	 */
	public void setSourceCd(String sourceCd) {
		this.sourceCd = sourceCd;
	}

	/**
	 * 관심상품을(를) 반환한다.
	 * @return interestProdCd
	 */
	public String getInterestProdCd() {
		return interestProdCd;
	}

	/**
	 * 관심상품을(를) 설정한다.
	 * @param interestProdCd
	 */
	public void setInterestProdCd(String interestProdCd) {
		this.interestProdCd = interestProdCd;
	}

	/**
	 * 예상보험료금액을(를) 반환한다.
	 * @return expectPremAmt
	 */
	public String getExpectPremAmt() {
		return expectPremAmt;
	}

	/**
	 * 예상보험료금액을(를) 설정한다.
	 * @param expectPremAmt
	 */
	public void setExpectPremAmt(String expectPremAmt) {
		this.expectPremAmt = expectPremAmt;
	}

	/**
	 * 담당설계사을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 담당설계사을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 마케팅동의여부을(를) 반환한다.
	 * @return agreeYn
	 */
	public String getAgreeYn() {
		return agreeYn;
	}

	/**
	 * 마케팅동의여부을(를) 설정한다.
	 * @param agreeYn
	 */
	public void setAgreeYn(String agreeYn) {
		this.agreeYn = agreeYn;
	}

	/**
	 * 동의만료일자을(를) 반환한다.
	 * @return agreeExpireDt
	 */
	public String getAgreeExpireDt() {
		return agreeExpireDt;
	}

	/**
	 * 동의만료일자을(를) 설정한다.
	 * @param agreeExpireDt
	 */
	public void setAgreeExpireDt(String agreeExpireDt) {
		this.agreeExpireDt = agreeExpireDt;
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
