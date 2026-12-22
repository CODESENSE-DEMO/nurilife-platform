package kr.co.nurilife.sfa.cm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmCampaignVO.java
 * @Description : 캠페인 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     정수진         최초생성
 * @ 2022.07.01     조은비         CSR-2022-0642 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmCampaignVO extends CmmDefaultVO {

	private static final long serialVersionUID = 740744729088497469L;

	/** 캠페인번호 */
	private String campNo;

	/** 캠페인명 */
	private String campNm;

	/** 캠페인유형 */
	private String campTypeCd;

	/** 시작일자 */
	private String startDt;

	/** 종료일자 */
	private String endDt;

	/** 대상건수 */
	private String targetCnt;

	/** 예산금액 */
	private String budgetAmt;

	/** 집행금액 */
	private String usedAmt;

	/** 목표달성률 */
	private String goalRate;

	/** 주관부서 */
	private String ownerDeptCd;

	/** 접촉제한횟수 */
	private String contactLimitCnt;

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
	 * 캠페인번호을(를) 반환한다.
	 * @return campNo
	 */
	public String getCampNo() {
		return campNo;
	}

	/**
	 * 캠페인번호을(를) 설정한다.
	 * @param campNo
	 */
	public void setCampNo(String campNo) {
		this.campNo = campNo;
	}

	/**
	 * 캠페인명을(를) 반환한다.
	 * @return campNm
	 */
	public String getCampNm() {
		return campNm;
	}

	/**
	 * 캠페인명을(를) 설정한다.
	 * @param campNm
	 */
	public void setCampNm(String campNm) {
		this.campNm = campNm;
	}

	/**
	 * 캠페인유형을(를) 반환한다.
	 * @return campTypeCd
	 */
	public String getCampTypeCd() {
		return campTypeCd;
	}

	/**
	 * 캠페인유형을(를) 설정한다.
	 * @param campTypeCd
	 */
	public void setCampTypeCd(String campTypeCd) {
		this.campTypeCd = campTypeCd;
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
	 * 대상건수을(를) 반환한다.
	 * @return targetCnt
	 */
	public String getTargetCnt() {
		return targetCnt;
	}

	/**
	 * 대상건수을(를) 설정한다.
	 * @param targetCnt
	 */
	public void setTargetCnt(String targetCnt) {
		this.targetCnt = targetCnt;
	}

	/**
	 * 예산금액을(를) 반환한다.
	 * @return budgetAmt
	 */
	public String getBudgetAmt() {
		return budgetAmt;
	}

	/**
	 * 예산금액을(를) 설정한다.
	 * @param budgetAmt
	 */
	public void setBudgetAmt(String budgetAmt) {
		this.budgetAmt = budgetAmt;
	}

	/**
	 * 집행금액을(를) 반환한다.
	 * @return usedAmt
	 */
	public String getUsedAmt() {
		return usedAmt;
	}

	/**
	 * 집행금액을(를) 설정한다.
	 * @param usedAmt
	 */
	public void setUsedAmt(String usedAmt) {
		this.usedAmt = usedAmt;
	}

	/**
	 * 목표달성률을(를) 반환한다.
	 * @return goalRate
	 */
	public String getGoalRate() {
		return goalRate;
	}

	/**
	 * 목표달성률을(를) 설정한다.
	 * @param goalRate
	 */
	public void setGoalRate(String goalRate) {
		this.goalRate = goalRate;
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
	 * 접촉제한횟수을(를) 반환한다.
	 * @return contactLimitCnt
	 */
	public String getContactLimitCnt() {
		return contactLimitCnt;
	}

	/**
	 * 접촉제한횟수을(를) 설정한다.
	 * @param contactLimitCnt
	 */
	public void setContactLimitCnt(String contactLimitCnt) {
		this.contactLimitCnt = contactLimitCnt;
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
