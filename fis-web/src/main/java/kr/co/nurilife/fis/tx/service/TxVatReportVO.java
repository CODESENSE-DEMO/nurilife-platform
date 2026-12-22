package kr.co.nurilife.fis.tx.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxVatReportVO.java
 * @Description : 부가세신고 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     윤태식         최초생성
 * @ 2014.05.16     윤태식         CSR-2014-0657 검색조건 기본값 변경
 * @ 2016.12.15     이정민         CSR-2016-0431 조회조건 추가
 * @ 2018.04.12     박지영         CSR-2018-0842 권한 체크 추가
 * @ 2019.06.20     신미경         CSR-2019-0374 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxVatReportVO extends CmmDefaultVO {

	private static final long serialVersionUID = 218961942601367723L;

	/** 신고번호 */
	private String vatReportNo;

	/** 신고연도 */
	private String vatYy;

	/** 신고기수 */
	private String vatTermCd;

	/** 신고일자 */
	private String reportDt;

	/** 매출금액 */
	private String salesAmt;

	/** 매입금액 */
	private String purchaseAmt;

	/** 매출세액금액 */
	private String salesTaxAmt;

	/** 매입세액금액 */
	private String purchaseTaxAmt;

	/** 납부세액금액 */
	private String payTaxAmt;

	/** 관할세무서명 */
	private String taxOfficeNm;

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

	public String getVatReportNo() {
		return vatReportNo;
	}

	public void setVatReportNo(String vatReportNo) {
		this.vatReportNo = vatReportNo;
	}

	public String getVatYy() {
		return vatYy;
	}

	public void setVatYy(String vatYy) {
		this.vatYy = vatYy;
	}

	public String getVatTermCd() {
		return vatTermCd;
	}

	public void setVatTermCd(String vatTermCd) {
		this.vatTermCd = vatTermCd;
	}

	public String getReportDt() {
		return reportDt;
	}

	public void setReportDt(String reportDt) {
		this.reportDt = reportDt;
	}

	public String getSalesAmt() {
		return salesAmt;
	}

	public void setSalesAmt(String salesAmt) {
		this.salesAmt = salesAmt;
	}

	public String getPurchaseAmt() {
		return purchaseAmt;
	}

	public void setPurchaseAmt(String purchaseAmt) {
		this.purchaseAmt = purchaseAmt;
	}

	public String getSalesTaxAmt() {
		return salesTaxAmt;
	}

	public void setSalesTaxAmt(String salesTaxAmt) {
		this.salesTaxAmt = salesTaxAmt;
	}

	public String getPurchaseTaxAmt() {
		return purchaseTaxAmt;
	}

	public void setPurchaseTaxAmt(String purchaseTaxAmt) {
		this.purchaseTaxAmt = purchaseTaxAmt;
	}

	public String getPayTaxAmt() {
		return payTaxAmt;
	}

	public void setPayTaxAmt(String payTaxAmt) {
		this.payTaxAmt = payTaxAmt;
	}

	public String getTaxOfficeNm() {
		return taxOfficeNm;
	}

	public void setTaxOfficeNm(String taxOfficeNm) {
		this.taxOfficeNm = taxOfficeNm;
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
