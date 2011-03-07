package kr.co.nurilife.nbs.cs.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustomerVO.java
 * @Description : 고객 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     정수진         최초생성
 * @ 2018.03.06     임재현         CSR-2018-0886 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CsCustomerVO extends CmmDefaultVO {

	private static final long serialVersionUID = 195154771982095411L;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 주민등록번호 */
	private String juminNo;

	/** 생년월일 */
	private String birthDt;

	/** 성별 */
	private String sexCd;

	/** 외국인여부 */
	private String foreignYn;

	/** 체류자격 */
	private String visaCd;

	/** 직업코드 */
	private String jobCd;

	/** 직업위험등급 */
	private String jobGrade;

	/** 휴대폰번호 */
	private String mobileNo;

	/** 이메일 */
	private String emailAddr;

	/** 연소득 */
	private String annualIncome;

	/** 고객등급 */
	private String custGradeCd;

	/** 사망여부 */
	private String deathYn;

	/** 사망일 */
	private String deathDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getVisaCd() {
		return visaCd;
	}

	public void setVisaCd(String visaCd) {
		this.visaCd = visaCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getJobGrade() {
		return jobGrade;
	}

	public void setJobGrade(String jobGrade) {
		this.jobGrade = jobGrade;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmailAddr() {
		return emailAddr;
	}

	public void setEmailAddr(String emailAddr) {
		this.emailAddr = emailAddr;
	}

	public String getAnnualIncome() {
		return annualIncome;
	}

	public void setAnnualIncome(String annualIncome) {
		this.annualIncome = annualIncome;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getDeathYn() {
		return deathYn;
	}

	public void setDeathYn(String deathYn) {
		this.deathYn = deathYn;
	}

	public String getDeathDt() {
		return deathDt;
	}

	public void setDeathDt(String deathDt) {
		this.deathDt = deathDt;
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
