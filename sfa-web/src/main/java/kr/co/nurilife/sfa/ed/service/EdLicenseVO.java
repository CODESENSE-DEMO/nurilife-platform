package kr.co.nurilife.sfa.ed.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdLicenseVO.java
 * @Description : 판매자격 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     정수진         최초생성
 * @ 2021.05.11     조은비         CSR-2021-0503 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdLicenseVO extends CmmDefaultVO {

	private static final long serialVersionUID = 314577491381204457L;

	/** 자격번호 */
	private String licenseNo;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 자격유형 */
	private String licenseTypeCd;

	/** 취득일자 */
	private String acquireDt;

	/** 만료일자 */
	private String expireDt;

	/** 발급기관명 */
	private String issueOrgNm;

	/** 갱신횟수 */
	private String renewCnt;

	/** 변액판매가능여부 */
	private String variableYn;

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
	 * 자격번호을(를) 반환한다.
	 * @return licenseNo
	 */
	public String getLicenseNo() {
		return licenseNo;
	}

	/**
	 * 자격번호을(를) 설정한다.
	 * @param licenseNo
	 */
	public void setLicenseNo(String licenseNo) {
		this.licenseNo = licenseNo;
	}

	/**
	 * 설계사코드을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 설계사코드을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 설계사명을(를) 반환한다.
	 * @return agentNm
	 */
	public String getAgentNm() {
		return agentNm;
	}

	/**
	 * 설계사명을(를) 설정한다.
	 * @param agentNm
	 */
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	/**
	 * 자격유형을(를) 반환한다.
	 * @return licenseTypeCd
	 */
	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	/**
	 * 자격유형을(를) 설정한다.
	 * @param licenseTypeCd
	 */
	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	/**
	 * 취득일자을(를) 반환한다.
	 * @return acquireDt
	 */
	public String getAcquireDt() {
		return acquireDt;
	}

	/**
	 * 취득일자을(를) 설정한다.
	 * @param acquireDt
	 */
	public void setAcquireDt(String acquireDt) {
		this.acquireDt = acquireDt;
	}

	/**
	 * 만료일자을(를) 반환한다.
	 * @return expireDt
	 */
	public String getExpireDt() {
		return expireDt;
	}

	/**
	 * 만료일자을(를) 설정한다.
	 * @param expireDt
	 */
	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	/**
	 * 발급기관명을(를) 반환한다.
	 * @return issueOrgNm
	 */
	public String getIssueOrgNm() {
		return issueOrgNm;
	}

	/**
	 * 발급기관명을(를) 설정한다.
	 * @param issueOrgNm
	 */
	public void setIssueOrgNm(String issueOrgNm) {
		this.issueOrgNm = issueOrgNm;
	}

	/**
	 * 갱신횟수을(를) 반환한다.
	 * @return renewCnt
	 */
	public String getRenewCnt() {
		return renewCnt;
	}

	/**
	 * 갱신횟수을(를) 설정한다.
	 * @param renewCnt
	 */
	public void setRenewCnt(String renewCnt) {
		this.renewCnt = renewCnt;
	}

	/**
	 * 변액판매가능여부을(를) 반환한다.
	 * @return variableYn
	 */
	public String getVariableYn() {
		return variableYn;
	}

	/**
	 * 변액판매가능여부을(를) 설정한다.
	 * @param variableYn
	 */
	public void setVariableYn(String variableYn) {
		this.variableYn = variableYn;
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
