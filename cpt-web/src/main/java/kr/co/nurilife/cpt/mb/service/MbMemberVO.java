package kr.co.nurilife.cpt.mb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbMemberVO.java
 * @Description : 포털회원 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     이정민         최초생성
 * @ 2019.04.19     조은비         CSR-2019-0815 권한 체크 추가
 * @ 2022.10.11     임재현         CSR-2022-0667 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MbMemberVO extends CmmDefaultVO {

	private static final long serialVersionUID = 919804755549486988L;

	/** 회원번호 */
	private String memberNo;

	/** 로그인ID */
	private String loginId;

	/** 회원명 */
	private String memberNm;

	/** 생년월일 */
	private String birthDt;

	/** 휴대폰번호 */
	private String mobileNo;

	/** 이메일 */
	private String emailAddr;

	/** 가입일자 */
	private String joinDt;

	/** 최종로그인일자 */
	private String lastLoginDt;

	/** 비밀번호오류횟수 */
	private String pwdFailCnt;

	/** 휴면여부 */
	private String dormantYn;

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
	 * 로그인ID을(를) 반환한다.
	 * @return loginId
	 */
	public String getLoginId() {
		return loginId;
	}

	/**
	 * 로그인ID을(를) 설정한다.
	 * @param loginId
	 */
	public void setLoginId(String loginId) {
		this.loginId = loginId;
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
	 * 생년월일을(를) 반환한다.
	 * @return birthDt
	 */
	public String getBirthDt() {
		return birthDt;
	}

	/**
	 * 생년월일을(를) 설정한다.
	 * @param birthDt
	 */
	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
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
	 * 이메일을(를) 반환한다.
	 * @return emailAddr
	 */
	public String getEmailAddr() {
		return emailAddr;
	}

	/**
	 * 이메일을(를) 설정한다.
	 * @param emailAddr
	 */
	public void setEmailAddr(String emailAddr) {
		this.emailAddr = emailAddr;
	}

	/**
	 * 가입일자을(를) 반환한다.
	 * @return joinDt
	 */
	public String getJoinDt() {
		return joinDt;
	}

	/**
	 * 가입일자을(를) 설정한다.
	 * @param joinDt
	 */
	public void setJoinDt(String joinDt) {
		this.joinDt = joinDt;
	}

	/**
	 * 최종로그인일자을(를) 반환한다.
	 * @return lastLoginDt
	 */
	public String getLastLoginDt() {
		return lastLoginDt;
	}

	/**
	 * 최종로그인일자을(를) 설정한다.
	 * @param lastLoginDt
	 */
	public void setLastLoginDt(String lastLoginDt) {
		this.lastLoginDt = lastLoginDt;
	}

	/**
	 * 비밀번호오류횟수을(를) 반환한다.
	 * @return pwdFailCnt
	 */
	public String getPwdFailCnt() {
		return pwdFailCnt;
	}

	/**
	 * 비밀번호오류횟수을(를) 설정한다.
	 * @param pwdFailCnt
	 */
	public void setPwdFailCnt(String pwdFailCnt) {
		this.pwdFailCnt = pwdFailCnt;
	}

	/**
	 * 휴면여부을(를) 반환한다.
	 * @return dormantYn
	 */
	public String getDormantYn() {
		return dormantYn;
	}

	/**
	 * 휴면여부을(를) 설정한다.
	 * @param dormantYn
	 */
	public void setDormantYn(String dormantYn) {
		this.dormantYn = dormantYn;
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
