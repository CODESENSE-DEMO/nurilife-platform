package kr.co.nurilife.nbs.ag.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgAgentVO.java
 * @Description : 설계사 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     권혁진         최초생성
 * @ 2018.07.07     오지은         CSR-2018-0229 조회조건 추가
 * @ 2020.06.09     윤태식         CSR-2020-0032 검색조건 기본값 변경
 * @ 2021.07.12     한승우         CSR-2021-0074 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AgAgentVO extends CmmDefaultVO {

	private static final long serialVersionUID = 112998555863022094L;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 소속조직 */
	private String orgCd;

	/** 설계사유형 */
	private String agentTypeCd;

	/** 등록번호 */
	private String licenseNo;

	/** 위촉일 */
	private String entryDt;

	/** 해촉일 */
	private String retireDt;

	/** 등급 */
	private String gradeCd;

	/** 휴대폰번호 */
	private String mobileNo;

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
	 * 소속조직을(를) 반환한다.
	 * @return orgCd
	 */
	public String getOrgCd() {
		return orgCd;
	}

	/**
	 * 소속조직을(를) 설정한다.
	 * @param orgCd
	 */
	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	/**
	 * 설계사유형을(를) 반환한다.
	 * @return agentTypeCd
	 */
	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	/**
	 * 설계사유형을(를) 설정한다.
	 * @param agentTypeCd
	 */
	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	/**
	 * 등록번호을(를) 반환한다.
	 * @return licenseNo
	 */
	public String getLicenseNo() {
		return licenseNo;
	}

	/**
	 * 등록번호을(를) 설정한다.
	 * @param licenseNo
	 */
	public void setLicenseNo(String licenseNo) {
		this.licenseNo = licenseNo;
	}

	/**
	 * 위촉일을(를) 반환한다.
	 * @return entryDt
	 */
	public String getEntryDt() {
		return entryDt;
	}

	/**
	 * 위촉일을(를) 설정한다.
	 * @param entryDt
	 */
	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	/**
	 * 해촉일을(를) 반환한다.
	 * @return retireDt
	 */
	public String getRetireDt() {
		return retireDt;
	}

	/**
	 * 해촉일을(를) 설정한다.
	 * @param retireDt
	 */
	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	/**
	 * 등급을(를) 반환한다.
	 * @return gradeCd
	 */
	public String getGradeCd() {
		return gradeCd;
	}

	/**
	 * 등급을(를) 설정한다.
	 * @param gradeCd
	 */
	public void setGradeCd(String gradeCd) {
		this.gradeCd = gradeCd;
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
