package kr.co.nurilife.sfa.ld.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdDbPurchaseCrctVO.java
 * @Description : DB구매 정정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     최동욱         최초생성
 * @ 2016.08.04     권혁진         CSR-2016-0018 상품 개정 반영
 * @ 2019.09.13     이정민         CSR-2019-0861 운영 오류 수정
 * @ 2022.07.17     강민호         CSR-2022-0230 운영 오류 수정
 * @ 2024.05.08     한승우         CSR-2024-0147 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdDbPurchaseCrctVO extends CmmDefaultVO {

	private static final long serialVersionUID = 199111945902274180L;

	/** 구매번호 */
	private String purchaseNo;

	/** 정정순번 */
	private String crctSeq;

	/** 공급업체명 */
	private String supplierNm;

	/** 구매금액 */
	private String purchaseAmt;

	/** 정정구분 */
	private String crctTypeCd;

	/** 정정항목명 */
	private String crctItemNm;

	/** 정정전내용 */
	private String befCrctCn;

	/** 정정후내용 */
	private String aftCrctCn;

	/** 정정전금액 */
	private String befCrctAmt;

	/** 정정후금액 */
	private String aftCrctAmt;

	/** 정정사유 */
	private String crctReasonCn;

	/** 정정자 */
	private String crctUserId;

	/** 정정일자 */
	private String crctDt;

	/** 승인여부 */
	private String aprvYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 구매번호을(를) 반환한다.
	 * @return purchaseNo
	 */
	public String getPurchaseNo() {
		return purchaseNo;
	}

	/**
	 * 구매번호을(를) 설정한다.
	 * @param purchaseNo
	 */
	public void setPurchaseNo(String purchaseNo) {
		this.purchaseNo = purchaseNo;
	}

	/**
	 * 정정순번을(를) 반환한다.
	 * @return crctSeq
	 */
	public String getCrctSeq() {
		return crctSeq;
	}

	/**
	 * 정정순번을(를) 설정한다.
	 * @param crctSeq
	 */
	public void setCrctSeq(String crctSeq) {
		this.crctSeq = crctSeq;
	}

	/**
	 * 공급업체명을(를) 반환한다.
	 * @return supplierNm
	 */
	public String getSupplierNm() {
		return supplierNm;
	}

	/**
	 * 공급업체명을(를) 설정한다.
	 * @param supplierNm
	 */
	public void setSupplierNm(String supplierNm) {
		this.supplierNm = supplierNm;
	}

	/**
	 * 구매금액을(를) 반환한다.
	 * @return purchaseAmt
	 */
	public String getPurchaseAmt() {
		return purchaseAmt;
	}

	/**
	 * 구매금액을(를) 설정한다.
	 * @param purchaseAmt
	 */
	public void setPurchaseAmt(String purchaseAmt) {
		this.purchaseAmt = purchaseAmt;
	}

	/**
	 * 정정구분을(를) 반환한다.
	 * @return crctTypeCd
	 */
	public String getCrctTypeCd() {
		return crctTypeCd;
	}

	/**
	 * 정정구분을(를) 설정한다.
	 * @param crctTypeCd
	 */
	public void setCrctTypeCd(String crctTypeCd) {
		this.crctTypeCd = crctTypeCd;
	}

	/**
	 * 정정항목명을(를) 반환한다.
	 * @return crctItemNm
	 */
	public String getCrctItemNm() {
		return crctItemNm;
	}

	/**
	 * 정정항목명을(를) 설정한다.
	 * @param crctItemNm
	 */
	public void setCrctItemNm(String crctItemNm) {
		this.crctItemNm = crctItemNm;
	}

	/**
	 * 정정전내용을(를) 반환한다.
	 * @return befCrctCn
	 */
	public String getBefCrctCn() {
		return befCrctCn;
	}

	/**
	 * 정정전내용을(를) 설정한다.
	 * @param befCrctCn
	 */
	public void setBefCrctCn(String befCrctCn) {
		this.befCrctCn = befCrctCn;
	}

	/**
	 * 정정후내용을(를) 반환한다.
	 * @return aftCrctCn
	 */
	public String getAftCrctCn() {
		return aftCrctCn;
	}

	/**
	 * 정정후내용을(를) 설정한다.
	 * @param aftCrctCn
	 */
	public void setAftCrctCn(String aftCrctCn) {
		this.aftCrctCn = aftCrctCn;
	}

	/**
	 * 정정전금액을(를) 반환한다.
	 * @return befCrctAmt
	 */
	public String getBefCrctAmt() {
		return befCrctAmt;
	}

	/**
	 * 정정전금액을(를) 설정한다.
	 * @param befCrctAmt
	 */
	public void setBefCrctAmt(String befCrctAmt) {
		this.befCrctAmt = befCrctAmt;
	}

	/**
	 * 정정후금액을(를) 반환한다.
	 * @return aftCrctAmt
	 */
	public String getAftCrctAmt() {
		return aftCrctAmt;
	}

	/**
	 * 정정후금액을(를) 설정한다.
	 * @param aftCrctAmt
	 */
	public void setAftCrctAmt(String aftCrctAmt) {
		this.aftCrctAmt = aftCrctAmt;
	}

	/**
	 * 정정사유을(를) 반환한다.
	 * @return crctReasonCn
	 */
	public String getCrctReasonCn() {
		return crctReasonCn;
	}

	/**
	 * 정정사유을(를) 설정한다.
	 * @param crctReasonCn
	 */
	public void setCrctReasonCn(String crctReasonCn) {
		this.crctReasonCn = crctReasonCn;
	}

	/**
	 * 정정자을(를) 반환한다.
	 * @return crctUserId
	 */
	public String getCrctUserId() {
		return crctUserId;
	}

	/**
	 * 정정자을(를) 설정한다.
	 * @param crctUserId
	 */
	public void setCrctUserId(String crctUserId) {
		this.crctUserId = crctUserId;
	}

	/**
	 * 정정일자을(를) 반환한다.
	 * @return crctDt
	 */
	public String getCrctDt() {
		return crctDt;
	}

	/**
	 * 정정일자을(를) 설정한다.
	 * @param crctDt
	 */
	public void setCrctDt(String crctDt) {
		this.crctDt = crctDt;
	}

	/**
	 * 승인여부을(를) 반환한다.
	 * @return aprvYn
	 */
	public String getAprvYn() {
		return aprvYn;
	}

	/**
	 * 승인여부을(를) 설정한다.
	 * @param aprvYn
	 */
	public void setAprvYn(String aprvYn) {
		this.aprvYn = aprvYn;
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
