package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyUserVO.java
 * @Description : 사용자 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     최동욱         최초생성
 * @ 2014.08.25     서준호         CSR-2014-0008 검색조건 기본값 변경
 * @ 2022.04.03     장혜린         CSR-2022-0222 페이징 오류 수정
 * @ 2023.03.21     김성훈         CSR-2023-0548 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SyUserVO extends CmmDefaultVO {

	private static final long serialVersionUID = 776116282402242252L;

	/** 사용자ID */
	private String userId;

	/** 사용자명 */
	private String userNm;

	/** 비밀번호 */
	private String password;

	/** 부서코드 */
	private String deptCd;

	/** 지점코드 */
	private String branchCd;

	/** 권한코드 */
	private String authCd;

	/** 심사자등급 */
	private String uwGradeCd;

	/** 이메일 */
	private String emailAdres;

	/** 휴대폰번호 */
	private String mbtlnum;

	/** 잠금여부 */
	private String lockAt;

	/** 비밀번호오류횟수 */
	private String pwdFailCnt;

	/** 최종접속일 */
	private String lastLoginDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserNm() {
		return userNm;
	}

	public void setUserNm(String userNm) {
		this.userNm = userNm;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getBranchCd() {
		return branchCd;
	}

	public void setBranchCd(String branchCd) {
		this.branchCd = branchCd;
	}

	public String getAuthCd() {
		return authCd;
	}

	public void setAuthCd(String authCd) {
		this.authCd = authCd;
	}

	public String getUwGradeCd() {
		return uwGradeCd;
	}

	public void setUwGradeCd(String uwGradeCd) {
		this.uwGradeCd = uwGradeCd;
	}

	public String getEmailAdres() {
		return emailAdres;
	}

	public void setEmailAdres(String emailAdres) {
		this.emailAdres = emailAdres;
	}

	public String getMbtlnum() {
		return mbtlnum;
	}

	public void setMbtlnum(String mbtlnum) {
		this.mbtlnum = mbtlnum;
	}

	public String getLockAt() {
		return lockAt;
	}

	public void setLockAt(String lockAt) {
		this.lockAt = lockAt;
	}

	public String getPwdFailCnt() {
		return pwdFailCnt;
	}

	public void setPwdFailCnt(String pwdFailCnt) {
		this.pwdFailCnt = pwdFailCnt;
	}

	public String getLastLoginDt() {
		return lastLoginDt;
	}

	public void setLastLoginDt(String lastLoginDt) {
		this.lastLoginDt = lastLoginDt;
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
