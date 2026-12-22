package kr.co.nurilife.cpt.sc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScLoginLogVO.java
 * @Description : 로그인기록 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ScLoginLogVO extends CmmDefaultVO {

	private static final long serialVersionUID = 906287889443867440L;

	/** 기록번호 */
	private String loginLogNo;

	/** 회원번호 */
	private String memberNo;

	/** 로그인ID */
	private String loginId;

	/** 회원명 */
	private String memberNm;

	/** 로그인일자 */
	private String loginDt;

	/** 로그인시각 */
	private String loginTm;

	/** 접속IP */
	private String loginIp;

	/** 인증수단 */
	private String authTypeCd;

	/** 연속실패횟수 */
	private String failCnt;

	/** 성공여부 */
	private String successYn;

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
	 * 기록번호을(를) 반환한다.
	 * @return loginLogNo
	 */
	public String getLoginLogNo() {
		return loginLogNo;
	}

	/**
	 * 기록번호을(를) 설정한다.
	 * @param loginLogNo
	 */
	public void setLoginLogNo(String loginLogNo) {
		this.loginLogNo = loginLogNo;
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
	 * 로그인일자을(를) 반환한다.
	 * @return loginDt
	 */
	public String getLoginDt() {
		return loginDt;
	}

	/**
	 * 로그인일자을(를) 설정한다.
	 * @param loginDt
	 */
	public void setLoginDt(String loginDt) {
		this.loginDt = loginDt;
	}

	/**
	 * 로그인시각을(를) 반환한다.
	 * @return loginTm
	 */
	public String getLoginTm() {
		return loginTm;
	}

	/**
	 * 로그인시각을(를) 설정한다.
	 * @param loginTm
	 */
	public void setLoginTm(String loginTm) {
		this.loginTm = loginTm;
	}

	/**
	 * 접속IP을(를) 반환한다.
	 * @return loginIp
	 */
	public String getLoginIp() {
		return loginIp;
	}

	/**
	 * 접속IP을(를) 설정한다.
	 * @param loginIp
	 */
	public void setLoginIp(String loginIp) {
		this.loginIp = loginIp;
	}

	/**
	 * 인증수단을(를) 반환한다.
	 * @return authTypeCd
	 */
	public String getAuthTypeCd() {
		return authTypeCd;
	}

	/**
	 * 인증수단을(를) 설정한다.
	 * @param authTypeCd
	 */
	public void setAuthTypeCd(String authTypeCd) {
		this.authTypeCd = authTypeCd;
	}

	/**
	 * 연속실패횟수을(를) 반환한다.
	 * @return failCnt
	 */
	public String getFailCnt() {
		return failCnt;
	}

	/**
	 * 연속실패횟수을(를) 설정한다.
	 * @param failCnt
	 */
	public void setFailCnt(String failCnt) {
		this.failCnt = failCnt;
	}

	/**
	 * 성공여부을(를) 반환한다.
	 * @return successYn
	 */
	public String getSuccessYn() {
		return successYn;
	}

	/**
	 * 성공여부을(를) 설정한다.
	 * @param successYn
	 */
	public void setSuccessYn(String successYn) {
		this.successYn = successYn;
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
