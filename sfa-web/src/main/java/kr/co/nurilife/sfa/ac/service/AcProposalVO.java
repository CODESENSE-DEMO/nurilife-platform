package kr.co.nurilife.sfa.ac.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcProposalVO.java
 * @Description : 가입설계 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     오지은         최초생성
 * @ 2018.02.03     권혁진         CSR-2018-0445 검색조건 기본값 변경
 * @ 2019.01.13     황보람         CSR-2019-0322 권한 체크 추가
 * @ 2020.04.26     임재현         CSR-2020-0842 예외처리 보완
 * @ 2021.12.28     김성훈         CSR-2021-0647 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcProposalVO extends CmmDefaultVO {

	private static final long serialVersionUID = 345520191755387697L;

	/** 설계번호 */
	private String proposalNo;

	/** 설계사코드 */
	private String agentCd;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 상품코드 */
	private String prodCd;

	/** 설계일자 */
	private String proposalDt;

	/** 유효종료일자 */
	private String validEndDt;

	/** 가입금액 */
	private String sumAssuredAmt;

	/** 설계보험료금액 */
	private String premiumAmt;

	/** 납입주기 */
	private String payCycleCd;

	/** 전자서명여부 */
	private String signYn;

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
	 * 설계번호을(를) 반환한다.
	 * @return proposalNo
	 */
	public String getProposalNo() {
		return proposalNo;
	}

	/**
	 * 설계번호을(를) 설정한다.
	 * @param proposalNo
	 */
	public void setProposalNo(String proposalNo) {
		this.proposalNo = proposalNo;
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
	 * 상품코드을(를) 반환한다.
	 * @return prodCd
	 */
	public String getProdCd() {
		return prodCd;
	}

	/**
	 * 상품코드을(를) 설정한다.
	 * @param prodCd
	 */
	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	/**
	 * 설계일자을(를) 반환한다.
	 * @return proposalDt
	 */
	public String getProposalDt() {
		return proposalDt;
	}

	/**
	 * 설계일자을(를) 설정한다.
	 * @param proposalDt
	 */
	public void setProposalDt(String proposalDt) {
		this.proposalDt = proposalDt;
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
	 * 가입금액을(를) 반환한다.
	 * @return sumAssuredAmt
	 */
	public String getSumAssuredAmt() {
		return sumAssuredAmt;
	}

	/**
	 * 가입금액을(를) 설정한다.
	 * @param sumAssuredAmt
	 */
	public void setSumAssuredAmt(String sumAssuredAmt) {
		this.sumAssuredAmt = sumAssuredAmt;
	}

	/**
	 * 설계보험료금액을(를) 반환한다.
	 * @return premiumAmt
	 */
	public String getPremiumAmt() {
		return premiumAmt;
	}

	/**
	 * 설계보험료금액을(를) 설정한다.
	 * @param premiumAmt
	 */
	public void setPremiumAmt(String premiumAmt) {
		this.premiumAmt = premiumAmt;
	}

	/**
	 * 납입주기을(를) 반환한다.
	 * @return payCycleCd
	 */
	public String getPayCycleCd() {
		return payCycleCd;
	}

	/**
	 * 납입주기을(를) 설정한다.
	 * @param payCycleCd
	 */
	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	/**
	 * 전자서명여부을(를) 반환한다.
	 * @return signYn
	 */
	public String getSignYn() {
		return signYn;
	}

	/**
	 * 전자서명여부을(를) 설정한다.
	 * @param signYn
	 */
	public void setSignYn(String signYn) {
		this.signYn = signYn;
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
