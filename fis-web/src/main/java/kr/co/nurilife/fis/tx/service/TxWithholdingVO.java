package kr.co.nurilife.fis.tx.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxWithholdingVO.java
 * @Description : 원천세 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     최동욱         최초생성
 * @ 2013.09.21     신미경         CSR-2013-0277 성능 개선(인덱스 힌트 추가)
 * @ 2021.08.11     최동욱         CSR-2021-0709 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxWithholdingVO extends CmmDefaultVO {

	private static final long serialVersionUID = 316069936722250227L;

	/** 원천번호 */
	private String withholdNo;

	/** 지급년월 */
	private String payYm;

	/** 소득구분 */
	private String incomeTypeCd;

	/** 소득자번호 */
	private String earnerNo;

	/** 소득자명 */
	private String earnerNm;

	/** 지급소득금액 */
	private String incomeAmt;

	/** 세율 */
	private String taxRate;

	/** 소득세금액 */
	private String incomeTaxAmt;

	/** 지방소득세금액 */
	private String localTaxAmt;

	/** 신고일자 */
	private String reportDt;

	/** 거주자여부 */
	private String residentYn;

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

	public String getWithholdNo() {
		return withholdNo;
	}

	public void setWithholdNo(String withholdNo) {
		this.withholdNo = withholdNo;
	}

	public String getPayYm() {
		return payYm;
	}

	public void setPayYm(String payYm) {
		this.payYm = payYm;
	}

	public String getIncomeTypeCd() {
		return incomeTypeCd;
	}

	public void setIncomeTypeCd(String incomeTypeCd) {
		this.incomeTypeCd = incomeTypeCd;
	}

	public String getEarnerNo() {
		return earnerNo;
	}

	public void setEarnerNo(String earnerNo) {
		this.earnerNo = earnerNo;
	}

	public String getEarnerNm() {
		return earnerNm;
	}

	public void setEarnerNm(String earnerNm) {
		this.earnerNm = earnerNm;
	}

	public String getIncomeAmt() {
		return incomeAmt;
	}

	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	public String getTaxRate() {
		return taxRate;
	}

	public void setTaxRate(String taxRate) {
		this.taxRate = taxRate;
	}

	public String getIncomeTaxAmt() {
		return incomeTaxAmt;
	}

	public void setIncomeTaxAmt(String incomeTaxAmt) {
		this.incomeTaxAmt = incomeTaxAmt;
	}

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getReportDt() {
		return reportDt;
	}

	public void setReportDt(String reportDt) {
		this.reportDt = reportDt;
	}

	public String getResidentYn() {
		return residentYn;
	}

	public void setResidentYn(String residentYn) {
		this.residentYn = residentYn;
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
