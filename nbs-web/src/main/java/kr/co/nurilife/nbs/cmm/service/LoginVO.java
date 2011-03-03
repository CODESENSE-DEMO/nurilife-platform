package kr.co.nurilife.nbs.cmm.service;

import java.io.Serializable;

/**
 * @Class Name : LoginVO.java
 * @Description : 로그인 사용자 세션 VO
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 * @ 2014.02.17     박지영        심사자등급(uwGradeCd) 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public class LoginVO implements Serializable {

	private static final long serialVersionUID = 8274004534207618049L;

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
	/** 심사자등급 (1:심사역, 2:책임심사역, 3:심사팀장) */
	private String uwGradeCd;
	/** 접속IP */
	private String ip;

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

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}
}
