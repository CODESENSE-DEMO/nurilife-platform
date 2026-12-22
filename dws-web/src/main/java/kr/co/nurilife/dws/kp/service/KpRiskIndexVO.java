package kr.co.nurilife.dws.kp.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpRiskIndexVO.java
 * @Description : 리스크지표 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     박지영         최초생성
 * @ 2021.01.16     임재현         CSR-2021-0836 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class KpRiskIndexVO extends CmmDefaultVO {

	private static final long serialVersionUID = 286885621982876634L;

	/** 리스크번호 */
	private String riskNo;

	/** 리스크명 */
	private String riskNm;

	/** 리스크유형 */
	private String riskTypeCd;

	/** 기준일자 */
	private String baseDt;

	/** 익스포저금액 */
	private String exposureAmt;

	/** 요구자본금액 */
	private String riskAmt;

	/** 한도금액 */
	private String limitAmt;

	/** 한도소진율 */
	private String usageRate;

	/** 신뢰수준율 */
	private String confidenceRate;

	/** 한도초과여부 */
	private String breachYn;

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
	 * 리스크번호을(를) 반환한다.
	 * @return riskNo
	 */
	public String getRiskNo() {
		return riskNo;
	}

	/**
	 * 리스크번호을(를) 설정한다.
	 * @param riskNo
	 */
	public void setRiskNo(String riskNo) {
		this.riskNo = riskNo;
	}

	/**
	 * 리스크명을(를) 반환한다.
	 * @return riskNm
	 */
	public String getRiskNm() {
		return riskNm;
	}

	/**
	 * 리스크명을(를) 설정한다.
	 * @param riskNm
	 */
	public void setRiskNm(String riskNm) {
		this.riskNm = riskNm;
	}

	/**
	 * 리스크유형을(를) 반환한다.
	 * @return riskTypeCd
	 */
	public String getRiskTypeCd() {
		return riskTypeCd;
	}

	/**
	 * 리스크유형을(를) 설정한다.
	 * @param riskTypeCd
	 */
	public void setRiskTypeCd(String riskTypeCd) {
		this.riskTypeCd = riskTypeCd;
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
	 * 익스포저금액을(를) 반환한다.
	 * @return exposureAmt
	 */
	public String getExposureAmt() {
		return exposureAmt;
	}

	/**
	 * 익스포저금액을(를) 설정한다.
	 * @param exposureAmt
	 */
	public void setExposureAmt(String exposureAmt) {
		this.exposureAmt = exposureAmt;
	}

	/**
	 * 요구자본금액을(를) 반환한다.
	 * @return riskAmt
	 */
	public String getRiskAmt() {
		return riskAmt;
	}

	/**
	 * 요구자본금액을(를) 설정한다.
	 * @param riskAmt
	 */
	public void setRiskAmt(String riskAmt) {
		this.riskAmt = riskAmt;
	}

	/**
	 * 한도금액을(를) 반환한다.
	 * @return limitAmt
	 */
	public String getLimitAmt() {
		return limitAmt;
	}

	/**
	 * 한도금액을(를) 설정한다.
	 * @param limitAmt
	 */
	public void setLimitAmt(String limitAmt) {
		this.limitAmt = limitAmt;
	}

	/**
	 * 한도소진율을(를) 반환한다.
	 * @return usageRate
	 */
	public String getUsageRate() {
		return usageRate;
	}

	/**
	 * 한도소진율을(를) 설정한다.
	 * @param usageRate
	 */
	public void setUsageRate(String usageRate) {
		this.usageRate = usageRate;
	}

	/**
	 * 신뢰수준율을(를) 반환한다.
	 * @return confidenceRate
	 */
	public String getConfidenceRate() {
		return confidenceRate;
	}

	/**
	 * 신뢰수준율을(를) 설정한다.
	 * @param confidenceRate
	 */
	public void setConfidenceRate(String confidenceRate) {
		this.confidenceRate = confidenceRate;
	}

	/**
	 * 한도초과여부을(를) 반환한다.
	 * @return breachYn
	 */
	public String getBreachYn() {
		return breachYn;
	}

	/**
	 * 한도초과여부을(를) 설정한다.
	 * @param breachYn
	 */
	public void setBreachYn(String breachYn) {
		this.breachYn = breachYn;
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
