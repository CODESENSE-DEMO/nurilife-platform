package kr.co.nurilife.sfa.rm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmRecruitVO.java
 * @Description : 위촉 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     권혁진         최초생성
 * @ 2019.09.11     김성훈         CSR-2019-0447 컬럼 추가에 따른 수정
 * @ 2024.08.15     황보람         CSR-2024-0438 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmRecruitVO extends CmmDefaultVO {

	private static final long serialVersionUID = 803712334546117396L;

	/** 위촉번호 */
	private String recruitNo;

	/** 설계사명 */
	private String agentNm;

	/** 휴대폰번호 */
	private String mobileNo;

	/** 소속조직 */
	private String orgCd;

	/** 유치자코드 */
	private String recruiterCd;

	/** 신청일자 */
	private String applyDt;

	/** 위촉일자 */
	private String recruitDt;

	/** 경력구분 */
	private String careerTypeCd;

	/** 정착지원금액 */
	private String settleAmt;

	/** 보증금액 */
	private String guaranteeAmt;

	/** 교차모집여부 */
	private String crossSellYn;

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
	 * 위촉번호을(를) 반환한다.
	 * @return recruitNo
	 */
	public String getRecruitNo() {
		return recruitNo;
	}

	/**
	 * 위촉번호을(를) 설정한다.
	 * @param recruitNo
	 */
	public void setRecruitNo(String recruitNo) {
		this.recruitNo = recruitNo;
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
	 * 유치자코드을(를) 반환한다.
	 * @return recruiterCd
	 */
	public String getRecruiterCd() {
		return recruiterCd;
	}

	/**
	 * 유치자코드을(를) 설정한다.
	 * @param recruiterCd
	 */
	public void setRecruiterCd(String recruiterCd) {
		this.recruiterCd = recruiterCd;
	}

	/**
	 * 신청일자을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 신청일자을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 위촉일자을(를) 반환한다.
	 * @return recruitDt
	 */
	public String getRecruitDt() {
		return recruitDt;
	}

	/**
	 * 위촉일자을(를) 설정한다.
	 * @param recruitDt
	 */
	public void setRecruitDt(String recruitDt) {
		this.recruitDt = recruitDt;
	}

	/**
	 * 경력구분을(를) 반환한다.
	 * @return careerTypeCd
	 */
	public String getCareerTypeCd() {
		return careerTypeCd;
	}

	/**
	 * 경력구분을(를) 설정한다.
	 * @param careerTypeCd
	 */
	public void setCareerTypeCd(String careerTypeCd) {
		this.careerTypeCd = careerTypeCd;
	}

	/**
	 * 정착지원금액을(를) 반환한다.
	 * @return settleAmt
	 */
	public String getSettleAmt() {
		return settleAmt;
	}

	/**
	 * 정착지원금액을(를) 설정한다.
	 * @param settleAmt
	 */
	public void setSettleAmt(String settleAmt) {
		this.settleAmt = settleAmt;
	}

	/**
	 * 보증금액을(를) 반환한다.
	 * @return guaranteeAmt
	 */
	public String getGuaranteeAmt() {
		return guaranteeAmt;
	}

	/**
	 * 보증금액을(를) 설정한다.
	 * @param guaranteeAmt
	 */
	public void setGuaranteeAmt(String guaranteeAmt) {
		this.guaranteeAmt = guaranteeAmt;
	}

	/**
	 * 교차모집여부을(를) 반환한다.
	 * @return crossSellYn
	 */
	public String getCrossSellYn() {
		return crossSellYn;
	}

	/**
	 * 교차모집여부을(를) 설정한다.
	 * @param crossSellYn
	 */
	public void setCrossSellYn(String crossSellYn) {
		this.crossSellYn = crossSellYn;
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
