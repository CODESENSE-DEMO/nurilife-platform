package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfCommissionVO.java
 * @Description : 모집수수료 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     신미경         최초생성
 * @ 2017.03.13     황보람         CSR-2017-0507 페이징 오류 수정
 * @ 2017.05.03     이정민         CSR-2017-0461 상품 개정 반영
 * @ 2021.10.12     임재현         CSR-2021-0450 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfCommissionVO extends CmmDefaultVO {

	private static final long serialVersionUID = 446270647061591958L;

	/** 수수료번호 */
	private String commNo;

	/** 지급년월 */
	private String commYm;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 계약번호 */
	private String contNo;

	/** 수수료유형 */
	private String commTypeCd;

	/** 기준보험료금액 */
	private String basePremAmt;

	/** 지급률 */
	private String commRate;

	/** 수수료금액 */
	private String commAmt;

	/** 지급일자 */
	private String payDt;

	/** 환수대상여부 */
	private String clawbackYn;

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
	 * 수수료번호을(를) 반환한다.
	 * @return commNo
	 */
	public String getCommNo() {
		return commNo;
	}

	/**
	 * 수수료번호을(를) 설정한다.
	 * @param commNo
	 */
	public void setCommNo(String commNo) {
		this.commNo = commNo;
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
	 * 계약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 계약번호을(를) 설정한다.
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
	 * 기준보험료금액을(를) 반환한다.
	 * @return basePremAmt
	 */
	public String getBasePremAmt() {
		return basePremAmt;
	}

	/**
	 * 기준보험료금액을(를) 설정한다.
	 * @param basePremAmt
	 */
	public void setBasePremAmt(String basePremAmt) {
		this.basePremAmt = basePremAmt;
	}

	/**
	 * 지급률을(를) 반환한다.
	 * @return commRate
	 */
	public String getCommRate() {
		return commRate;
	}

	/**
	 * 지급률을(를) 설정한다.
	 * @param commRate
	 */
	public void setCommRate(String commRate) {
		this.commRate = commRate;
	}

	/**
	 * 수수료금액을(를) 반환한다.
	 * @return commAmt
	 */
	public String getCommAmt() {
		return commAmt;
	}

	/**
	 * 수수료금액을(를) 설정한다.
	 * @param commAmt
	 */
	public void setCommAmt(String commAmt) {
		this.commAmt = commAmt;
	}

	/**
	 * 지급일자을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 지급일자을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	/**
	 * 환수대상여부을(를) 반환한다.
	 * @return clawbackYn
	 */
	public String getClawbackYn() {
		return clawbackYn;
	}

	/**
	 * 환수대상여부을(를) 설정한다.
	 * @param clawbackYn
	 */
	public void setClawbackYn(String clawbackYn) {
		this.clawbackYn = clawbackYn;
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
