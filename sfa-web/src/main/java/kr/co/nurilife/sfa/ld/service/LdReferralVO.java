package kr.co.nurilife.sfa.ld.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdReferralVO.java
 * @Description : 소개 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     장혜린         최초생성
 * @ 2024.02.20     최동욱         CSR-2024-0808 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdReferralVO extends CmmDefaultVO {

	private static final long serialVersionUID = 850454021747755001L;

	/** 소개번호 */
	private String referNo;

	/** 소개자고객번호 */
	private String referrerNo;

	/** 소개자명 */
	private String referrerNm;

	/** 피소개자명 */
	private String targetNm;

	/** 피소개자휴대폰 */
	private String targetMobileNo;

	/** 소개일자 */
	private String referDt;

	/** 관계 */
	private String relCd;

	/** 사례금액 */
	private String rewardAmt;

	/** 체결여부 */
	private String contractYn;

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
	 * 소개번호을(를) 반환한다.
	 * @return referNo
	 */
	public String getReferNo() {
		return referNo;
	}

	/**
	 * 소개번호을(를) 설정한다.
	 * @param referNo
	 */
	public void setReferNo(String referNo) {
		this.referNo = referNo;
	}

	/**
	 * 소개자고객번호을(를) 반환한다.
	 * @return referrerNo
	 */
	public String getReferrerNo() {
		return referrerNo;
	}

	/**
	 * 소개자고객번호을(를) 설정한다.
	 * @param referrerNo
	 */
	public void setReferrerNo(String referrerNo) {
		this.referrerNo = referrerNo;
	}

	/**
	 * 소개자명을(를) 반환한다.
	 * @return referrerNm
	 */
	public String getReferrerNm() {
		return referrerNm;
	}

	/**
	 * 소개자명을(를) 설정한다.
	 * @param referrerNm
	 */
	public void setReferrerNm(String referrerNm) {
		this.referrerNm = referrerNm;
	}

	/**
	 * 피소개자명을(를) 반환한다.
	 * @return targetNm
	 */
	public String getTargetNm() {
		return targetNm;
	}

	/**
	 * 피소개자명을(를) 설정한다.
	 * @param targetNm
	 */
	public void setTargetNm(String targetNm) {
		this.targetNm = targetNm;
	}

	/**
	 * 피소개자휴대폰을(를) 반환한다.
	 * @return targetMobileNo
	 */
	public String getTargetMobileNo() {
		return targetMobileNo;
	}

	/**
	 * 피소개자휴대폰을(를) 설정한다.
	 * @param targetMobileNo
	 */
	public void setTargetMobileNo(String targetMobileNo) {
		this.targetMobileNo = targetMobileNo;
	}

	/**
	 * 소개일자을(를) 반환한다.
	 * @return referDt
	 */
	public String getReferDt() {
		return referDt;
	}

	/**
	 * 소개일자을(를) 설정한다.
	 * @param referDt
	 */
	public void setReferDt(String referDt) {
		this.referDt = referDt;
	}

	/**
	 * 관계을(를) 반환한다.
	 * @return relCd
	 */
	public String getRelCd() {
		return relCd;
	}

	/**
	 * 관계을(를) 설정한다.
	 * @param relCd
	 */
	public void setRelCd(String relCd) {
		this.relCd = relCd;
	}

	/**
	 * 사례금액을(를) 반환한다.
	 * @return rewardAmt
	 */
	public String getRewardAmt() {
		return rewardAmt;
	}

	/**
	 * 사례금액을(를) 설정한다.
	 * @param rewardAmt
	 */
	public void setRewardAmt(String rewardAmt) {
		this.rewardAmt = rewardAmt;
	}

	/**
	 * 체결여부을(를) 반환한다.
	 * @return contractYn
	 */
	public String getContractYn() {
		return contractYn;
	}

	/**
	 * 체결여부을(를) 설정한다.
	 * @param contractYn
	 */
	public void setContractYn(String contractYn) {
		this.contractYn = contractYn;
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
