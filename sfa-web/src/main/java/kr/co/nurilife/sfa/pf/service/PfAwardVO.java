package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfAwardVO.java
 * @Description : 시상 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     이정민         최초생성
 * @ 2016.05.07     권혁진         CSR-2016-0616 예외처리 보완
 * @ 2016.09.06     최동욱         CSR-2016-0654 페이징 오류 수정
 * @ 2020.07.08     오지은         CSR-2020-0855 페이징 오류 수정
 * @ 2020.10.28     윤태식         CSR-2020-0872 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfAwardVO extends CmmDefaultVO {

	private static final long serialVersionUID = 710486248067920123L;

	/** 시상번호 */
	private String awardNo;

	/** 시상명 */
	private String awardNm;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 시책번호 */
	private String promoNo;

	/** 시상일자 */
	private String awardDt;

	/** 시상유형 */
	private String awardTypeCd;

	/** 시상금액 */
	private String awardAmt;

	/** 원천세액금액 */
	private String taxAmt;

	/** 수령여부 */
	private String receiveYn;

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
	 * 시상번호을(를) 반환한다.
	 * @return awardNo
	 */
	public String getAwardNo() {
		return awardNo;
	}

	/**
	 * 시상번호을(를) 설정한다.
	 * @param awardNo
	 */
	public void setAwardNo(String awardNo) {
		this.awardNo = awardNo;
	}

	/**
	 * 시상명을(를) 반환한다.
	 * @return awardNm
	 */
	public String getAwardNm() {
		return awardNm;
	}

	/**
	 * 시상명을(를) 설정한다.
	 * @param awardNm
	 */
	public void setAwardNm(String awardNm) {
		this.awardNm = awardNm;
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
	 * 시책번호을(를) 반환한다.
	 * @return promoNo
	 */
	public String getPromoNo() {
		return promoNo;
	}

	/**
	 * 시책번호을(를) 설정한다.
	 * @param promoNo
	 */
	public void setPromoNo(String promoNo) {
		this.promoNo = promoNo;
	}

	/**
	 * 시상일자을(를) 반환한다.
	 * @return awardDt
	 */
	public String getAwardDt() {
		return awardDt;
	}

	/**
	 * 시상일자을(를) 설정한다.
	 * @param awardDt
	 */
	public void setAwardDt(String awardDt) {
		this.awardDt = awardDt;
	}

	/**
	 * 시상유형을(를) 반환한다.
	 * @return awardTypeCd
	 */
	public String getAwardTypeCd() {
		return awardTypeCd;
	}

	/**
	 * 시상유형을(를) 설정한다.
	 * @param awardTypeCd
	 */
	public void setAwardTypeCd(String awardTypeCd) {
		this.awardTypeCd = awardTypeCd;
	}

	/**
	 * 시상금액을(를) 반환한다.
	 * @return awardAmt
	 */
	public String getAwardAmt() {
		return awardAmt;
	}

	/**
	 * 시상금액을(를) 설정한다.
	 * @param awardAmt
	 */
	public void setAwardAmt(String awardAmt) {
		this.awardAmt = awardAmt;
	}

	/**
	 * 원천세액금액을(를) 반환한다.
	 * @return taxAmt
	 */
	public String getTaxAmt() {
		return taxAmt;
	}

	/**
	 * 원천세액금액을(를) 설정한다.
	 * @param taxAmt
	 */
	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
	}

	/**
	 * 수령여부을(를) 반환한다.
	 * @return receiveYn
	 */
	public String getReceiveYn() {
		return receiveYn;
	}

	/**
	 * 수령여부을(를) 설정한다.
	 * @param receiveYn
	 */
	public void setReceiveYn(String receiveYn) {
		this.receiveYn = receiveYn;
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
