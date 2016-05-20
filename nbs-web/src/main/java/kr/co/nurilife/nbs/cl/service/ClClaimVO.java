package kr.co.nurilife.nbs.cl.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClClaimVO.java
 * @Description : 보험금청구 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     강민호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ClClaimVO extends CmmDefaultVO {

	private static final long serialVersionUID = 542337628973335673L;

	/** 청구번호 */
	private String claimNo;

	/** 청약번호 */
	private String contNo;

	/** 청구유형 */
	private String claimTypeCd;

	/** 사고일 */
	private String accidentDt;

	/** 진단코드 */
	private String diagCd;

	/** 진단명 */
	private String diagNm;

	/** 병원명 */
	private String hospitalNm;

	/** 입원일수 */
	private String hospitalDays;

	/** 수술코드 */
	private String surgeryCd;

	/** 급여본인부담금 */
	private String coveredAmt;

	/** 비급여금액 */
	private String nonCoveredAmt;

	/** 청구금액 */
	private String claimAmt;

	/** 청구일 */
	private String claimDt;

	/** 처리상태 */
	private String statCd;

	/** 조사여부 */
	private String investYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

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
	 * 청약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 청약번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 청구유형을(를) 반환한다.
	 * @return claimTypeCd
	 */
	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	/**
	 * 청구유형을(를) 설정한다.
	 * @param claimTypeCd
	 */
	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	/**
	 * 사고일을(를) 반환한다.
	 * @return accidentDt
	 */
	public String getAccidentDt() {
		return accidentDt;
	}

	/**
	 * 사고일을(를) 설정한다.
	 * @param accidentDt
	 */
	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	/**
	 * 진단코드을(를) 반환한다.
	 * @return diagCd
	 */
	public String getDiagCd() {
		return diagCd;
	}

	/**
	 * 진단코드을(를) 설정한다.
	 * @param diagCd
	 */
	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
	}

	/**
	 * 진단명을(를) 반환한다.
	 * @return diagNm
	 */
	public String getDiagNm() {
		return diagNm;
	}

	/**
	 * 진단명을(를) 설정한다.
	 * @param diagNm
	 */
	public void setDiagNm(String diagNm) {
		this.diagNm = diagNm;
	}

	/**
	 * 병원명을(를) 반환한다.
	 * @return hospitalNm
	 */
	public String getHospitalNm() {
		return hospitalNm;
	}

	/**
	 * 병원명을(를) 설정한다.
	 * @param hospitalNm
	 */
	public void setHospitalNm(String hospitalNm) {
		this.hospitalNm = hospitalNm;
	}

	/**
	 * 입원일수을(를) 반환한다.
	 * @return hospitalDays
	 */
	public String getHospitalDays() {
		return hospitalDays;
	}

	/**
	 * 입원일수을(를) 설정한다.
	 * @param hospitalDays
	 */
	public void setHospitalDays(String hospitalDays) {
		this.hospitalDays = hospitalDays;
	}

	/**
	 * 수술코드을(를) 반환한다.
	 * @return surgeryCd
	 */
	public String getSurgeryCd() {
		return surgeryCd;
	}

	/**
	 * 수술코드을(를) 설정한다.
	 * @param surgeryCd
	 */
	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	/**
	 * 급여본인부담금을(를) 반환한다.
	 * @return coveredAmt
	 */
	public String getCoveredAmt() {
		return coveredAmt;
	}

	/**
	 * 급여본인부담금을(를) 설정한다.
	 * @param coveredAmt
	 */
	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	/**
	 * 비급여금액을(를) 반환한다.
	 * @return nonCoveredAmt
	 */
	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	/**
	 * 비급여금액을(를) 설정한다.
	 * @param nonCoveredAmt
	 */
	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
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
	 * 청구일을(를) 반환한다.
	 * @return claimDt
	 */
	public String getClaimDt() {
		return claimDt;
	}

	/**
	 * 청구일을(를) 설정한다.
	 * @param claimDt
	 */
	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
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
	 * 조사여부을(를) 반환한다.
	 * @return investYn
	 */
	public String getInvestYn() {
		return investYn;
	}

	/**
	 * 조사여부을(를) 설정한다.
	 * @param investYn
	 */
	public void setInvestYn(String investYn) {
		this.investYn = investYn;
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
