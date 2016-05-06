package kr.co.nurilife.nbs.ag.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgCommissionVO.java
 * @Description : 수수료 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     윤태식         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AgCommissionVO extends CmmDefaultVO {

	private static final long serialVersionUID = 623482579851367961L;

	/** 설계사코드 */
	private String agentCd;

	/** 지급년월 */
	private String commYm;

	/** 청약번호 */
	private String contNo;

	/** 수수료유형 */
	private String commTypeCd;

	/** 기준보험료 */
	private String basePremium;

	/** 수수료율 */
	private String commRate;

	/** 수수료 */
	private String commAmt;

	/** 지급여부 */
	private String payYn;

	/** 지급일 */
	private String payDt;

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
	 * 지급년월을(를) 반환한다.
	 * @return commYm
	 */
	public String getCommYm() {
		return commYm;
	}

	/**
	 * 지급년월을(를) 설정한다.
	 * @param commYm
	 */
	public void setCommYm(String commYm) {
		this.commYm = commYm;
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
	 * 수수료유형을(를) 반환한다.
	 * @return commTypeCd
	 */
	public String getCommTypeCd() {
		return commTypeCd;
	}

	/**
	 * 수수료유형을(를) 설정한다.
	 * @param commTypeCd
	 */
	public void setCommTypeCd(String commTypeCd) {
		this.commTypeCd = commTypeCd;
	}

	/**
	 * 기준보험료을(를) 반환한다.
	 * @return basePremium
	 */
	public String getBasePremium() {
		return basePremium;
	}

	/**
	 * 기준보험료을(를) 설정한다.
	 * @param basePremium
	 */
	public void setBasePremium(String basePremium) {
		this.basePremium = basePremium;
	}

	/**
	 * 수수료율을(를) 반환한다.
	 * @return commRate
	 */
	public String getCommRate() {
		return commRate;
	}

	/**
	 * 수수료율을(를) 설정한다.
	 * @param commRate
	 */
	public void setCommRate(String commRate) {
		this.commRate = commRate;
	}

	/**
	 * 수수료을(를) 반환한다.
	 * @return commAmt
	 */
	public String getCommAmt() {
		return commAmt;
	}

	/**
	 * 수수료을(를) 설정한다.
	 * @param commAmt
	 */
	public void setCommAmt(String commAmt) {
		this.commAmt = commAmt;
	}

	/**
	 * 지급여부을(를) 반환한다.
	 * @return payYn
	 */
	public String getPayYn() {
		return payYn;
	}

	/**
	 * 지급여부을(를) 설정한다.
	 * @param payYn
	 */
	public void setPayYn(String payYn) {
		this.payYn = payYn;
	}

	/**
	 * 지급일을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 지급일을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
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
