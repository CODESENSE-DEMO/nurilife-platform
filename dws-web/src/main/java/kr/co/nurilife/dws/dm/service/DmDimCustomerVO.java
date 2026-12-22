package kr.co.nurilife.dws.dm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimCustomerVO.java
 * @Description : 고객차원 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     박지영         최초생성
 * @ 2020.01.12     최동욱         CSR-2020-0872 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimCustomerVO extends CmmDefaultVO {

	private static final long serialVersionUID = 529065674665102559L;

	/** 고객키 */
	private String custKey;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 연령대 */
	private String ageGrpCd;

	/** 성별 */
	private String sexCd;

	/** 지역 */
	private String regionCd;

	/** 고객등급 */
	private String custGradeCd;

	/** 연소득금액 */
	private String incomeAmt;

	/** 유효시작일자 */
	private String validStartDt;

	/** 유효종료일자 */
	private String validEndDt;

	/** 현재여부 */
	private String currentYn;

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
	 * 고객키을(를) 반환한다.
	 * @return custKey
	 */
	public String getCustKey() {
		return custKey;
	}

	/**
	 * 고객키을(를) 설정한다.
	 * @param custKey
	 */
	public void setCustKey(String custKey) {
		this.custKey = custKey;
	}

	/**
	 * 고객번호을(를) 반환한다.
	 * @return custNo
	 */
	public String getCustNo() {
		return custNo;
	}

	/**
	 * 고객번호을(를) 설정한다.
	 * @param custNo
	 */
	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	/**
	 * 고객명을(를) 반환한다.
	 * @return custNm
	 */
	public String getCustNm() {
		return custNm;
	}

	/**
	 * 고객명을(를) 설정한다.
	 * @param custNm
	 */
	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	/**
	 * 연령대을(를) 반환한다.
	 * @return ageGrpCd
	 */
	public String getAgeGrpCd() {
		return ageGrpCd;
	}

	/**
	 * 연령대을(를) 설정한다.
	 * @param ageGrpCd
	 */
	public void setAgeGrpCd(String ageGrpCd) {
		this.ageGrpCd = ageGrpCd;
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
	 * 지역을(를) 반환한다.
	 * @return regionCd
	 */
	public String getRegionCd() {
		return regionCd;
	}

	/**
	 * 지역을(를) 설정한다.
	 * @param regionCd
	 */
	public void setRegionCd(String regionCd) {
		this.regionCd = regionCd;
	}

	/**
	 * 고객등급을(를) 반환한다.
	 * @return custGradeCd
	 */
	public String getCustGradeCd() {
		return custGradeCd;
	}

	/**
	 * 고객등급을(를) 설정한다.
	 * @param custGradeCd
	 */
	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	/**
	 * 연소득금액을(를) 반환한다.
	 * @return incomeAmt
	 */
	public String getIncomeAmt() {
		return incomeAmt;
	}

	/**
	 * 연소득금액을(를) 설정한다.
	 * @param incomeAmt
	 */
	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	/**
	 * 유효시작일자을(를) 반환한다.
	 * @return validStartDt
	 */
	public String getValidStartDt() {
		return validStartDt;
	}

	/**
	 * 유효시작일자을(를) 설정한다.
	 * @param validStartDt
	 */
	public void setValidStartDt(String validStartDt) {
		this.validStartDt = validStartDt;
	}

	/**
	 * 유효종료일자을(를) 반환한다.
	 * @return validEndDt
	 */
	public String getValidEndDt() {
		return validEndDt;
	}

	/**
	 * 유효종료일자을(를) 설정한다.
	 * @param validEndDt
	 */
	public void setValidEndDt(String validEndDt) {
		this.validEndDt = validEndDt;
	}

	/**
	 * 현재여부을(를) 반환한다.
	 * @return currentYn
	 */
	public String getCurrentYn() {
		return currentYn;
	}

	/**
	 * 현재여부을(를) 설정한다.
	 * @param currentYn
	 */
	public void setCurrentYn(String currentYn) {
		this.currentYn = currentYn;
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
