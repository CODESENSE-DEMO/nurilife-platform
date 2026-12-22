package kr.co.nurilife.dws.rp.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpReportVO.java
 * @Description : 정형보고서 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     최동욱         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RpReportVO extends CmmDefaultVO {

	private static final long serialVersionUID = 848534506259455655L;

	/** 보고서번호 */
	private String reportNo;

	/** 보고서명 */
	private String reportNm;

	/** 보고서유형 */
	private String reportTypeCd;

	/** 주관부서 */
	private String ownerDeptCd;

	/** 발행주기 */
	private String cycleCd;

	/** 발행일자 */
	private String publishDt;

	/** 페이지수 */
	private String pageCnt;

	/** 조회수 */
	private String viewCnt;

	/** 서식경로명 */
	private String templatePathNm;

	/** 대외비여부 */
	private String securityYn;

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
	 * 보고서번호을(를) 반환한다.
	 * @return reportNo
	 */
	public String getReportNo() {
		return reportNo;
	}

	/**
	 * 보고서번호을(를) 설정한다.
	 * @param reportNo
	 */
	public void setReportNo(String reportNo) {
		this.reportNo = reportNo;
	}

	/**
	 * 보고서명을(를) 반환한다.
	 * @return reportNm
	 */
	public String getReportNm() {
		return reportNm;
	}

	/**
	 * 보고서명을(를) 설정한다.
	 * @param reportNm
	 */
	public void setReportNm(String reportNm) {
		this.reportNm = reportNm;
	}

	/**
	 * 보고서유형을(를) 반환한다.
	 * @return reportTypeCd
	 */
	public String getReportTypeCd() {
		return reportTypeCd;
	}

	/**
	 * 보고서유형을(를) 설정한다.
	 * @param reportTypeCd
	 */
	public void setReportTypeCd(String reportTypeCd) {
		this.reportTypeCd = reportTypeCd;
	}

	/**
	 * 주관부서을(를) 반환한다.
	 * @return ownerDeptCd
	 */
	public String getOwnerDeptCd() {
		return ownerDeptCd;
	}

	/**
	 * 주관부서을(를) 설정한다.
	 * @param ownerDeptCd
	 */
	public void setOwnerDeptCd(String ownerDeptCd) {
		this.ownerDeptCd = ownerDeptCd;
	}

	/**
	 * 발행주기을(를) 반환한다.
	 * @return cycleCd
	 */
	public String getCycleCd() {
		return cycleCd;
	}

	/**
	 * 발행주기을(를) 설정한다.
	 * @param cycleCd
	 */
	public void setCycleCd(String cycleCd) {
		this.cycleCd = cycleCd;
	}

	/**
	 * 발행일자을(를) 반환한다.
	 * @return publishDt
	 */
	public String getPublishDt() {
		return publishDt;
	}

	/**
	 * 발행일자을(를) 설정한다.
	 * @param publishDt
	 */
	public void setPublishDt(String publishDt) {
		this.publishDt = publishDt;
	}

	/**
	 * 페이지수을(를) 반환한다.
	 * @return pageCnt
	 */
	public String getPageCnt() {
		return pageCnt;
	}

	/**
	 * 페이지수을(를) 설정한다.
	 * @param pageCnt
	 */
	public void setPageCnt(String pageCnt) {
		this.pageCnt = pageCnt;
	}

	/**
	 * 조회수을(를) 반환한다.
	 * @return viewCnt
	 */
	public String getViewCnt() {
		return viewCnt;
	}

	/**
	 * 조회수을(를) 설정한다.
	 * @param viewCnt
	 */
	public void setViewCnt(String viewCnt) {
		this.viewCnt = viewCnt;
	}

	/**
	 * 서식경로명을(를) 반환한다.
	 * @return templatePathNm
	 */
	public String getTemplatePathNm() {
		return templatePathNm;
	}

	/**
	 * 서식경로명을(를) 설정한다.
	 * @param templatePathNm
	 */
	public void setTemplatePathNm(String templatePathNm) {
		this.templatePathNm = templatePathNm;
	}

	/**
	 * 대외비여부을(를) 반환한다.
	 * @return securityYn
	 */
	public String getSecurityYn() {
		return securityYn;
	}

	/**
	 * 대외비여부을(를) 설정한다.
	 * @param securityYn
	 */
	public void setSecurityYn(String securityYn) {
		this.securityYn = securityYn;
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
