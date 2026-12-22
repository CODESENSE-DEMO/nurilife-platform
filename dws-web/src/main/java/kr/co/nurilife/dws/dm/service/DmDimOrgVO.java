package kr.co.nurilife.dws.dm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimOrgVO.java
 * @Description : 조직차원 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     이정민         최초생성
 * @ 2020.07.17     이정민         CSR-2020-0865 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimOrgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 657652482373087665L;

	/** 조직키 */
	private String orgKey;

	/** 조직코드 */
	private String orgCd;

	/** 조직명 */
	private String orgNm;

	/** 상위조직 */
	private String upperOrgCd;

	/** 조직레벨 */
	private String orgLevel;

	/** 조직유형 */
	private String orgTypeCd;

	/** 유효시작일자 */
	private String validStartDt;

	/** 유효종료일자 */
	private String validEndDt;

	/** 인원수 */
	private String headCnt;

	/** 폐쇄여부 */
	private String closeYn;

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
	 * 조직키을(를) 반환한다.
	 * @return orgKey
	 */
	public String getOrgKey() {
		return orgKey;
	}

	/**
	 * 조직키을(를) 설정한다.
	 * @param orgKey
	 */
	public void setOrgKey(String orgKey) {
		this.orgKey = orgKey;
	}

	/**
	 * 조직코드을(를) 반환한다.
	 * @return orgCd
	 */
	public String getOrgCd() {
		return orgCd;
	}

	/**
	 * 조직코드을(를) 설정한다.
	 * @param orgCd
	 */
	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	/**
	 * 조직명을(를) 반환한다.
	 * @return orgNm
	 */
	public String getOrgNm() {
		return orgNm;
	}

	/**
	 * 조직명을(를) 설정한다.
	 * @param orgNm
	 */
	public void setOrgNm(String orgNm) {
		this.orgNm = orgNm;
	}

	/**
	 * 상위조직을(를) 반환한다.
	 * @return upperOrgCd
	 */
	public String getUpperOrgCd() {
		return upperOrgCd;
	}

	/**
	 * 상위조직을(를) 설정한다.
	 * @param upperOrgCd
	 */
	public void setUpperOrgCd(String upperOrgCd) {
		this.upperOrgCd = upperOrgCd;
	}

	/**
	 * 조직레벨을(를) 반환한다.
	 * @return orgLevel
	 */
	public String getOrgLevel() {
		return orgLevel;
	}

	/**
	 * 조직레벨을(를) 설정한다.
	 * @param orgLevel
	 */
	public void setOrgLevel(String orgLevel) {
		this.orgLevel = orgLevel;
	}

	/**
	 * 조직유형을(를) 반환한다.
	 * @return orgTypeCd
	 */
	public String getOrgTypeCd() {
		return orgTypeCd;
	}

	/**
	 * 조직유형을(를) 설정한다.
	 * @param orgTypeCd
	 */
	public void setOrgTypeCd(String orgTypeCd) {
		this.orgTypeCd = orgTypeCd;
	}

	/**
	 * 유효시작일자을(를) 반환한다.
	 * @return validStartDt
	 */
	public String getValidStartDt() {
		return validStartDt;
	}

	/**
	 * 유효시작일자을(를) 설정한다.
	 * @param validStartDt
	 */
	public void setValidStartDt(String validStartDt) {
		this.validStartDt = validStartDt;
	}

	/**
	 * 유효종료일자을(를) 반환한다.
	 * @return validEndDt
	 */
	public String getValidEndDt() {
		return validEndDt;
	}

	/**
	 * 유효종료일자을(를) 설정한다.
	 * @param validEndDt
	 */
	public void setValidEndDt(String validEndDt) {
		this.validEndDt = validEndDt;
	}

	/**
	 * 인원수을(를) 반환한다.
	 * @return headCnt
	 */
	public String getHeadCnt() {
		return headCnt;
	}

	/**
	 * 인원수을(를) 설정한다.
	 * @param headCnt
	 */
	public void setHeadCnt(String headCnt) {
		this.headCnt = headCnt;
	}

	/**
	 * 폐쇄여부을(를) 반환한다.
	 * @return closeYn
	 */
	public String getCloseYn() {
		return closeYn;
	}

	/**
	 * 폐쇄여부을(를) 설정한다.
	 * @param closeYn
	 */
	public void setCloseYn(String closeYn) {
		this.closeYn = closeYn;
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
