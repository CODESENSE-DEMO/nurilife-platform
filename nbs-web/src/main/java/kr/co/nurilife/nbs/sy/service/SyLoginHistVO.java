package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyLoginHistVO.java
 * @Description : 접속이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.24     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SyLoginHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 654694049072000018L;

	/** 접속순번 */
	private String loginSn;

	/** 사용자ID */
	private String userId;

	/** 접속IP */
	private String loginIp;

	/** 접속일시 */
	private String loginDt;

	/** 성공여부 */
	private String loginSuccesAt;

	/** 로그아웃일시 */
	private String logoutDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getLoginSn() {
		return loginSn;
	}

	public void setLoginSn(String loginSn) {
		this.loginSn = loginSn;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getLoginIp() {
		return loginIp;
	}

	public void setLoginIp(String loginIp) {
		this.loginIp = loginIp;
	}

	public String getLoginDt() {
		return loginDt;
	}

	public void setLoginDt(String loginDt) {
		this.loginDt = loginDt;
	}

	public String getLoginSuccesAt() {
		return loginSuccesAt;
	}

	public void setLoginSuccesAt(String loginSuccesAt) {
		this.loginSuccesAt = loginSuccesAt;
	}

	public String getLogoutDt() {
		return logoutDt;
	}

	public void setLogoutDt(String logoutDt) {
		this.logoutDt = logoutDt;
	}

	public String getRegId() {
		return regId;
	}

	public void setRegId(String regId) {
		this.regId = regId;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getUpdId() {
		return updId;
	}

	public void setUpdId(String updId) {
		this.updId = updId;
	}

	public String getUpdDt() {
		return updDt;
	}

	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
