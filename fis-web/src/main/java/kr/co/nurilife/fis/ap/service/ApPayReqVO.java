package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApPayReqVO.java
 * @Description : 지급요청 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     한승우         최초생성
 * @ 2013.11.01     장혜린         CSR-2013-0690 불필요 로그 정리
 * @ 2013.12.05     신미경         CSR-2013-0292 검색조건 기본값 변경
 * @ 2015.06.27     서준호         CSR-2015-0412 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApPayReqVO extends CmmDefaultVO {

	private static final long serialVersionUID = 893845595905719802L;

	/** 지급요청번호 */
	private String payReqNo;

	/** 요청일자 */
	private String reqDt;

	/** 지급예정일 */
	private String payDueDt;

	/** 거래처코드 */
	private String vendorCd;

	/** 거래처명 */
	private String vendorNm;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 공급가액 */
	private String supplyAmt;

	/** 부가세액 */
	private String vatAmt;

	/** 지급금액 */
	private String payAmt;

	/** 지급유형 */
	private String payTypeCd;

	/** 긴급여부 */
	private String urgentYn;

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

	public String getPayReqNo() {
		return payReqNo;
	}

	public void setPayReqNo(String payReqNo) {
		this.payReqNo = payReqNo;
	}

	public String getReqDt() {
		return reqDt;
	}

	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	public String getPayDueDt() {
		return payDueDt;
	}

	public void setPayDueDt(String payDueDt) {
		this.payDueDt = payDueDt;
	}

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

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getSupplyAmt() {
		return supplyAmt;
	}

	public void setSupplyAmt(String supplyAmt) {
		this.supplyAmt = supplyAmt;
	}

	public String getVatAmt() {
		return vatAmt;
	}

	public void setVatAmt(String vatAmt) {
		this.vatAmt = vatAmt;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getPayTypeCd() {
		return payTypeCd;
	}

	public void setPayTypeCd(String payTypeCd) {
		this.payTypeCd = payTypeCd;
	}

	public String getUrgentYn() {
		return urgentYn;
	}

	public void setUrgentYn(String urgentYn) {
		this.urgentYn = urgentYn;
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
