package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApVendorVO.java
 * @Description : 거래처 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     임재현         최초생성
 * @ 2014.03.24     윤태식         CSR-2014-0355 조회조건 추가
 * @ 2016.08.12     이정민         CSR-2016-0619 불필요 로그 정리
 * @ 2024.05.03     신미경         CSR-2024-0278 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApVendorVO extends CmmDefaultVO {

	private static final long serialVersionUID = 109112556088154413L;

	/** 거래처코드 */
	private String vendorCd;

	/** 거래처명 */
	private String vendorNm;

	/** 사업자등록번호 */
	private String bizNo;

	/** 대표자명 */
	private String ceoNm;

	/** 업태 */
	private String bizTypeNm;

	/** 전화번호 */
	private String telNo;

	/** 우편번호 */
	private String zip;

	/** 주소 */
	private String addr;

	/** 여신한도금액 */
	private String creditLimitAmt;

	/** 거래시작일 */
	private String contractStartDt;

	/** 거래종료일 */
	private String contractEndDt;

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

	public String getVendorCd() {
		return vendorCd;
	}

	public void setVendorCd(String vendorCd) {
		this.vendorCd = vendorCd;
	}

	public String getVendorNm() {
		return vendorNm;
	}

	public void setVendorNm(String vendorNm) {
		this.vendorNm = vendorNm;
	}

	public String getBizNo() {
		return bizNo;
	}

	public void setBizNo(String bizNo) {
		this.bizNo = bizNo;
	}

	public String getCeoNm() {
		return ceoNm;
	}

	public void setCeoNm(String ceoNm) {
		this.ceoNm = ceoNm;
	}

	public String getBizTypeNm() {
		return bizTypeNm;
	}

	public void setBizTypeNm(String bizTypeNm) {
		this.bizTypeNm = bizTypeNm;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCreditLimitAmt() {
		return creditLimitAmt;
	}

	public void setCreditLimitAmt(String creditLimitAmt) {
		this.creditLimitAmt = creditLimitAmt;
	}

	public String getContractStartDt() {
		return contractStartDt;
	}

	public void setContractStartDt(String contractStartDt) {
		this.contractStartDt = contractStartDt;
	}

	public String getContractEndDt() {
		return contractEndDt;
	}

	public void setContractEndDt(String contractEndDt) {
		this.contractEndDt = contractEndDt;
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
