package kr.co.nurilife.fis.gl.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlBudgetVO.java
 * @Description : 예산 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     정수진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlBudgetVO extends CmmDefaultVO {

	private static final long serialVersionUID = 980262401698975240L;

	/** 예산번호 */
	private String budgetNo;

	/** 예산연도 */
	private String budgetYy;

	/** 부서코드 */
	private String deptCd;

	/** 계정코드 */
	private String acctCd;

	/** 예산명 */
	private String budgetNm;

	/** 최초예산액 */
	private String orgBudgetAmt;

	/** 추경예산액 */
	private String addBudgetAmt;

	/** 집행금액 */
	private String usedAmt;

	/** 통제방식 */
	private String ctrlTypeCd;

	/** 적용일자 */
	private String applyDt;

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

	public String getBudgetNo() {
		return budgetNo;
	}

	public void setBudgetNo(String budgetNo) {
		this.budgetNo = budgetNo;
	}

	public String getBudgetYy() {
		return budgetYy;
	}

	public void setBudgetYy(String budgetYy) {
		this.budgetYy = budgetYy;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getAcctCd() {
		return acctCd;
	}

	public void setAcctCd(String acctCd) {
		this.acctCd = acctCd;
	}

	public String getBudgetNm() {
		return budgetNm;
	}

	public void setBudgetNm(String budgetNm) {
		this.budgetNm = budgetNm;
	}

	public String getOrgBudgetAmt() {
		return orgBudgetAmt;
	}

	public void setOrgBudgetAmt(String orgBudgetAmt) {
		this.orgBudgetAmt = orgBudgetAmt;
	}

	public String getAddBudgetAmt() {
		return addBudgetAmt;
	}

	public void setAddBudgetAmt(String addBudgetAmt) {
		this.addBudgetAmt = addBudgetAmt;
	}

	public String getUsedAmt() {
		return usedAmt;
	}

	public void setUsedAmt(String usedAmt) {
		this.usedAmt = usedAmt;
	}

	public String getCtrlTypeCd() {
		return ctrlTypeCd;
	}

	public void setCtrlTypeCd(String ctrlTypeCd) {
		this.ctrlTypeCd = ctrlTypeCd;
	}

	public String getApplyDt() {
		return applyDt;
	}

	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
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
