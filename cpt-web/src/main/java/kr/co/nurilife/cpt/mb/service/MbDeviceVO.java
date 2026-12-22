package kr.co.nurilife.cpt.mb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbDeviceVO.java
 * @Description : 등록기기 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MbDeviceVO extends CmmDefaultVO {

	private static final long serialVersionUID = 468333111440132255L;

	/** 기기번호 */
	private String deviceNo;

	/** 회원번호 */
	private String memberNo;

	/** 기기명 */
	private String deviceNm;

	/** 운영체제 */
	private String osTypeCd;

	/** 앱버전 */
	private String appVer;

	/** 등록일자 */
	private String registDt;

	/** 최종사용일자 */
	private String lastUseDt;

	/** 푸시수신여부 */
	private String pushYn;

	/** 생체인증여부 */
	private String bioYn;

	/** 인증실패횟수 */
	private String failCnt;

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
	 * 기기번호을(를) 반환한다.
	 * @return deviceNo
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 기기번호을(를) 설정한다.
	 * @param deviceNo
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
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
	 * 기기명을(를) 반환한다.
	 * @return deviceNm
	 */
	public String getDeviceNm() {
		return deviceNm;
	}

	/**
	 * 기기명을(를) 설정한다.
	 * @param deviceNm
	 */
	public void setDeviceNm(String deviceNm) {
		this.deviceNm = deviceNm;
	}

	/**
	 * 운영체제을(를) 반환한다.
	 * @return osTypeCd
	 */
	public String getOsTypeCd() {
		return osTypeCd;
	}

	/**
	 * 운영체제을(를) 설정한다.
	 * @param osTypeCd
	 */
	public void setOsTypeCd(String osTypeCd) {
		this.osTypeCd = osTypeCd;
	}

	/**
	 * 앱버전을(를) 반환한다.
	 * @return appVer
	 */
	public String getAppVer() {
		return appVer;
	}

	/**
	 * 앱버전을(를) 설정한다.
	 * @param appVer
	 */
	public void setAppVer(String appVer) {
		this.appVer = appVer;
	}

	/**
	 * 등록일자을(를) 반환한다.
	 * @return registDt
	 */
	public String getRegistDt() {
		return registDt;
	}

	/**
	 * 등록일자을(를) 설정한다.
	 * @param registDt
	 */
	public void setRegistDt(String registDt) {
		this.registDt = registDt;
	}

	/**
	 * 최종사용일자을(를) 반환한다.
	 * @return lastUseDt
	 */
	public String getLastUseDt() {
		return lastUseDt;
	}

	/**
	 * 최종사용일자을(를) 설정한다.
	 * @param lastUseDt
	 */
	public void setLastUseDt(String lastUseDt) {
		this.lastUseDt = lastUseDt;
	}

	/**
	 * 푸시수신여부을(를) 반환한다.
	 * @return pushYn
	 */
	public String getPushYn() {
		return pushYn;
	}

	/**
	 * 푸시수신여부을(를) 설정한다.
	 * @param pushYn
	 */
	public void setPushYn(String pushYn) {
		this.pushYn = pushYn;
	}

	/**
	 * 생체인증여부을(를) 반환한다.
	 * @return bioYn
	 */
	public String getBioYn() {
		return bioYn;
	}

	/**
	 * 생체인증여부을(를) 설정한다.
	 * @param bioYn
	 */
	public void setBioYn(String bioYn) {
		this.bioYn = bioYn;
	}

	/**
	 * 인증실패횟수을(를) 반환한다.
	 * @return failCnt
	 */
	public String getFailCnt() {
		return failCnt;
	}

	/**
	 * 인증실패횟수을(를) 설정한다.
	 * @param failCnt
	 */
	public void setFailCnt(String failCnt) {
		this.failCnt = failCnt;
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
