package kr.co.nurilife.cpt.sc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScOtpIssueVO.java
 * @Description : 인증번호발급 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ScOtpIssueVO extends CmmDefaultVO {

	private static final long serialVersionUID = 646291865183581943L;

	/** 발급번호 */
	private String otpNo;

	/** 회원번호 */
	private String memberNo;

	/** 회원명 */
	private String memberNm;

	/** 수신번호 */
	private String mobileNo;

	/** 사용목적 */
	private String purposeCd;

	/** 발급일자 */
	private String issueDt;

	/** 유효초 */
	private String expireSec;

	/** 입력횟수 */
	private String tryCnt;

	/** 인증완료여부 */
	private String verifyYn;

	/** 인증번호해시 */
	private String otpHash;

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
	 * 발급번호을(를) 반환한다.
	 * @return otpNo
	 */
	public String getOtpNo() {
		return otpNo;
	}

	/**
	 * 발급번호을(를) 설정한다.
	 * @param otpNo
	 */
	public void setOtpNo(String otpNo) {
		this.otpNo = otpNo;
	}

	/**
	 * 회원번호을(를) 반환한다.
	 * @return memberNo
	 */
	public String getMemberNo() {
		return memberNo;
	}

	/**
	 * 회원번호을(를) 설정한다.
	 * @param memberNo
	 */
	public void setMemberNo(String memberNo) {
		this.memberNo = memberNo;
	}

	/**
	 * 회원명을(를) 반환한다.
	 * @return memberNm
	 */
	public String getMemberNm() {
		return memberNm;
	}

	/**
	 * 회원명을(를) 설정한다.
	 * @param memberNm
	 */
	public void setMemberNm(String memberNm) {
		this.memberNm = memberNm;
	}

	/**
	 * 수신번호을(를) 반환한다.
	 * @return mobileNo
	 */
	public String getMobileNo() {
		return mobileNo;
	}

	/**
	 * 수신번호을(를) 설정한다.
	 * @param mobileNo
	 */
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	/**
	 * 사용목적을(를) 반환한다.
	 * @return purposeCd
	 */
	public String getPurposeCd() {
		return purposeCd;
	}

	/**
	 * 사용목적을(를) 설정한다.
	 * @param purposeCd
	 */
	public void setPurposeCd(String purposeCd) {
		this.purposeCd = purposeCd;
	}

	/**
	 * 발급일자을(를) 반환한다.
	 * @return issueDt
	 */
	public String getIssueDt() {
		return issueDt;
	}

	/**
	 * 발급일자을(를) 설정한다.
	 * @param issueDt
	 */
	public void setIssueDt(String issueDt) {
		this.issueDt = issueDt;
	}

	/**
	 * 유효초을(를) 반환한다.
	 * @return expireSec
	 */
	public String getExpireSec() {
		return expireSec;
	}

	/**
	 * 유효초을(를) 설정한다.
	 * @param expireSec
	 */
	public void setExpireSec(String expireSec) {
		this.expireSec = expireSec;
	}

	/**
	 * 입력횟수을(를) 반환한다.
	 * @return tryCnt
	 */
	public String getTryCnt() {
		return tryCnt;
	}

	/**
	 * 입력횟수을(를) 설정한다.
	 * @param tryCnt
	 */
	public void setTryCnt(String tryCnt) {
		this.tryCnt = tryCnt;
	}

	/**
	 * 인증완료여부을(를) 반환한다.
	 * @return verifyYn
	 */
	public String getVerifyYn() {
		return verifyYn;
	}

	/**
	 * 인증완료여부을(를) 설정한다.
	 * @param verifyYn
	 */
	public void setVerifyYn(String verifyYn) {
		this.verifyYn = verifyYn;
	}

	/**
	 * 인증번호해시을(를) 반환한다.
	 * @return otpHash
	 */
	public String getOtpHash() {
		return otpHash;
	}

	/**
	 * 인증번호해시을(를) 설정한다.
	 * @param otpHash
	 */
	public void setOtpHash(String otpHash) {
		this.otpHash = otpHash;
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
