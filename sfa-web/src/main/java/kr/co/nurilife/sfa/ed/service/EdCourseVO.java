package kr.co.nurilife.sfa.ed.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseVO.java
 * @Description : 교육과정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdCourseVO extends CmmDefaultVO {

	private static final long serialVersionUID = 516827012395662188L;

	/** 과정번호 */
	private String courseNo;

	/** 과정명 */
	private String courseNm;

	/** 과정유형 */
	private String courseTypeCd;

	/** 시작일자 */
	private String startDt;

	/** 종료일자 */
	private String endDt;

	/** 교육시간 */
	private String eduHour;

	/** 정원수 */
	private String capacityCnt;

	/** 신청자수 */
	private String applyCnt;

	/** 강사명 */
	private String lecturerNm;

	/** 교육비금액 */
	private String costAmt;

	/** 법정교육여부 */
	private String legalYn;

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
	 * 과정번호을(를) 반환한다.
	 * @return courseNo
	 */
	public String getCourseNo() {
		return courseNo;
	}

	/**
	 * 과정번호을(를) 설정한다.
	 * @param courseNo
	 */
	public void setCourseNo(String courseNo) {
		this.courseNo = courseNo;
	}

	/**
	 * 과정명을(를) 반환한다.
	 * @return courseNm
	 */
	public String getCourseNm() {
		return courseNm;
	}

	/**
	 * 과정명을(를) 설정한다.
	 * @param courseNm
	 */
	public void setCourseNm(String courseNm) {
		this.courseNm = courseNm;
	}

	/**
	 * 과정유형을(를) 반환한다.
	 * @return courseTypeCd
	 */
	public String getCourseTypeCd() {
		return courseTypeCd;
	}

	/**
	 * 과정유형을(를) 설정한다.
	 * @param courseTypeCd
	 */
	public void setCourseTypeCd(String courseTypeCd) {
		this.courseTypeCd = courseTypeCd;
	}

	/**
	 * 시작일자을(를) 반환한다.
	 * @return startDt
	 */
	public String getStartDt() {
		return startDt;
	}

	/**
	 * 시작일자을(를) 설정한다.
	 * @param startDt
	 */
	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	/**
	 * 종료일자을(를) 반환한다.
	 * @return endDt
	 */
	public String getEndDt() {
		return endDt;
	}

	/**
	 * 종료일자을(를) 설정한다.
	 * @param endDt
	 */
	public void setEndDt(String endDt) {
		this.endDt = endDt;
	}

	/**
	 * 교육시간을(를) 반환한다.
	 * @return eduHour
	 */
	public String getEduHour() {
		return eduHour;
	}

	/**
	 * 교육시간을(를) 설정한다.
	 * @param eduHour
	 */
	public void setEduHour(String eduHour) {
		this.eduHour = eduHour;
	}

	/**
	 * 정원수을(를) 반환한다.
	 * @return capacityCnt
	 */
	public String getCapacityCnt() {
		return capacityCnt;
	}

	/**
	 * 정원수을(를) 설정한다.
	 * @param capacityCnt
	 */
	public void setCapacityCnt(String capacityCnt) {
		this.capacityCnt = capacityCnt;
	}

	/**
	 * 신청자수을(를) 반환한다.
	 * @return applyCnt
	 */
	public String getApplyCnt() {
		return applyCnt;
	}

	/**
	 * 신청자수을(를) 설정한다.
	 * @param applyCnt
	 */
	public void setApplyCnt(String applyCnt) {
		this.applyCnt = applyCnt;
	}

	/**
	 * 강사명을(를) 반환한다.
	 * @return lecturerNm
	 */
	public String getLecturerNm() {
		return lecturerNm;
	}

	/**
	 * 강사명을(를) 설정한다.
	 * @param lecturerNm
	 */
	public void setLecturerNm(String lecturerNm) {
		this.lecturerNm = lecturerNm;
	}

	/**
	 * 교육비금액을(를) 반환한다.
	 * @return costAmt
	 */
	public String getCostAmt() {
		return costAmt;
	}

	/**
	 * 교육비금액을(를) 설정한다.
	 * @param costAmt
	 */
	public void setCostAmt(String costAmt) {
		this.costAmt = costAmt;
	}

	/**
	 * 법정교육여부을(를) 반환한다.
	 * @return legalYn
	 */
	public String getLegalYn() {
		return legalYn;
	}

	/**
	 * 법정교육여부을(를) 설정한다.
	 * @param legalYn
	 */
	public void setLegalYn(String legalYn) {
		this.legalYn = legalYn;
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
