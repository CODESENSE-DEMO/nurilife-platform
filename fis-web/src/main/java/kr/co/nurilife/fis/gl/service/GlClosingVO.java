package kr.co.nurilife.fis.gl.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlClosingVO.java
 * @Description : 결산작업 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     조은비         최초생성
 * @ 2016.11.01     이정민         CSR-2016-0320 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlClosingVO extends CmmDefaultVO {

	private static final long serialVersionUID = 622319967758140486L;

	/** 결산번호 */
	private String closingNo;

	/** 결산년월 */
	private String closingYm;

	/** 결산구분 */
	private String closingTypeCd;

	/** 결산작업명 */
	private String closingNm;

	/** 작업순서 */
	private String workOrdr;

	/** 예정일자 */
	private String planDt;

	/** 완료일자 */
	private String finishDt;

	/** 대상건수 */
	private String targetCnt;

	/** 당기손익금액 */
	private String profitAmt;

	/** 강제마감여부 */
	private String forceYn;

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

	public String getClosingNo() {
		return closingNo;
	}

	public void setClosingNo(String closingNo) {
		this.closingNo = closingNo;
	}

	public String getClosingYm() {
		return closingYm;
	}

	public void setClosingYm(String closingYm) {
		this.closingYm = closingYm;
	}

	public String getClosingTypeCd() {
		return closingTypeCd;
	}

	public void setClosingTypeCd(String closingTypeCd) {
		this.closingTypeCd = closingTypeCd;
	}

	public String getClosingNm() {
		return closingNm;
	}

	public void setClosingNm(String closingNm) {
		this.closingNm = closingNm;
	}

	public String getWorkOrdr() {
		return workOrdr;
	}

	public void setWorkOrdr(String workOrdr) {
		this.workOrdr = workOrdr;
	}

	public String getPlanDt() {
		return planDt;
	}

	public void setPlanDt(String planDt) {
		this.planDt = planDt;
	}

	public String getFinishDt() {
		return finishDt;
	}

	public void setFinishDt(String finishDt) {
		this.finishDt = finishDt;
	}

	public String getTargetCnt() {
		return targetCnt;
	}

	public void setTargetCnt(String targetCnt) {
		this.targetCnt = targetCnt;
	}

	public String getProfitAmt() {
		return profitAmt;
	}

	public void setProfitAmt(String profitAmt) {
		this.profitAmt = profitAmt;
	}

	public String getForceYn() {
		return forceYn;
	}

	public void setForceYn(String forceYn) {
		this.forceYn = forceYn;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
