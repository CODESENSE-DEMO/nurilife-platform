package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwAuthorityVO.java
 * @Description : 심사권한 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     최동욱         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwAuthorityVO extends CmmDefaultVO {

	private static final long serialVersionUID = 219044529937257877L;

	/** 심사자등급 */
	private String uwGradeCd;

	/** 등급명 */
	private String gradeNm;

	/** 최대승인금액 */
	private String maxSumAssured;

	/** 거절권한 */
	private String rejectAuthYn;

	/** 표준미달체승인권한 */
	private String substdAuthYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getUwGradeCd() {
		return uwGradeCd;
	}

	public void setUwGradeCd(String uwGradeCd) {
		this.uwGradeCd = uwGradeCd;
	}

	public String getGradeNm() {
		return gradeNm;
	}

	public void setGradeNm(String gradeNm) {
		this.gradeNm = gradeNm;
	}

	public String getMaxSumAssured() {
		return maxSumAssured;
	}

	public void setMaxSumAssured(String maxSumAssured) {
		this.maxSumAssured = maxSumAssured;
	}

	public String getRejectAuthYn() {
		return rejectAuthYn;
	}

	public void setRejectAuthYn(String rejectAuthYn) {
		this.rejectAuthYn = rejectAuthYn;
	}

	public String getSubstdAuthYn() {
		return substdAuthYn;
	}

	public void setSubstdAuthYn(String substdAuthYn) {
		this.substdAuthYn = substdAuthYn;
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
