package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcRemedyVO.java
 * @Description : 개선과제 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     권혁진         최초생성
 * @ 2014.06.08     김성훈         CSR-2014-0840 권한 체크 추가
 * @ 2021.01.27     윤태식         CSR-2021-0747 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcRemedyVO extends CmmDefaultVO {

	private static final long serialVersionUID = 123042468755263844L;

	/** 과제번호 */
	private String remedyNo;

	/** 과제명 */
	private String remedyNm;

	/** 담당부서 */
	private String deptCd;

	/** 계획시작일자 */
	private String planStartDt;

	/** 계획종료일자 */
	private String planEndDt;

	/** 진척률 */
	private String progressRate;

	/** 소요비용금액 */
	private String costAmt;

	/** 기대효과금액 */
	private String effectAmt;

	/** 중요도 */
	private String gradeCd;

	/** 경영진보고여부 */
	private String reportYn;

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

	public String getRemedyNo() {
		return remedyNo;
	}

	public void setRemedyNo(String remedyNo) {
		this.remedyNo = remedyNo;
	}

	public String getRemedyNm() {
		return remedyNm;
	}

	public void setRemedyNm(String remedyNm) {
		this.remedyNm = remedyNm;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getPlanStartDt() {
		return planStartDt;
	}

	public void setPlanStartDt(String planStartDt) {
		this.planStartDt = planStartDt;
	}

	public String getPlanEndDt() {
		return planEndDt;
	}

	public void setPlanEndDt(String planEndDt) {
		this.planEndDt = planEndDt;
	}

	public String getProgressRate() {
		return progressRate;
	}

	public void setProgressRate(String progressRate) {
		this.progressRate = progressRate;
	}

	public String getCostAmt() {
		return costAmt;
	}

	public void setCostAmt(String costAmt) {
		this.costAmt = costAmt;
	}

	public String getEffectAmt() {
		return effectAmt;
	}

	public void setEffectAmt(String effectAmt) {
		this.effectAmt = effectAmt;
	}

	public String getGradeCd() {
		return gradeCd;
	}

	public void setGradeCd(String gradeCd) {
		this.gradeCd = gradeCd;
	}

	public String getReportYn() {
		return reportYn;
	}

	public void setReportYn(String reportYn) {
		this.reportYn = reportYn;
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
