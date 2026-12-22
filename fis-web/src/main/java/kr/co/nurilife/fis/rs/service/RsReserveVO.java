package kr.co.nurilife.fis.rs.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsReserveVO.java
 * @Description : 책임준비금 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     황보람         최초생성
 * @ 2022.05.27     최동욱         CSR-2022-0244 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsReserveVO extends CmmDefaultVO {

	private static final long serialVersionUID = 263050987833688755L;

	/** 산출번호 */
	private String reserveNo;

	/** 기준일자 */
	private String baseDt;

	/** 상품분류 */
	private String prodCatCd;

	/** 준비금유형 */
	private String reserveTypeCd;

	/** 계약건수 */
	private String contCnt;

	/** 순보험료금액 */
	private String netPremAmt;

	/** 적립금액 */
	private String reserveAmt;

	/** 전기적립금액 */
	private String befReserveAmt;

	/** 적용이율 */
	private String intRate;

	/** 검증여부 */
	private String verifyYn;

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

	public String getReserveNo() {
		return reserveNo;
	}

	public void setReserveNo(String reserveNo) {
		this.reserveNo = reserveNo;
	}

	public String getBaseDt() {
		return baseDt;
	}

	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
	}

	public String getProdCatCd() {
		return prodCatCd;
	}

	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

	public String getReserveTypeCd() {
		return reserveTypeCd;
	}

	public void setReserveTypeCd(String reserveTypeCd) {
		this.reserveTypeCd = reserveTypeCd;
	}

	public String getContCnt() {
		return contCnt;
	}

	public void setContCnt(String contCnt) {
		this.contCnt = contCnt;
	}

	public String getNetPremAmt() {
		return netPremAmt;
	}

	public void setNetPremAmt(String netPremAmt) {
		this.netPremAmt = netPremAmt;
	}

	public String getReserveAmt() {
		return reserveAmt;
	}

	public void setReserveAmt(String reserveAmt) {
		this.reserveAmt = reserveAmt;
	}

	public String getBefReserveAmt() {
		return befReserveAmt;
	}

	public void setBefReserveAmt(String befReserveAmt) {
		this.befReserveAmt = befReserveAmt;
	}

	public String getIntRate() {
		return intRate;
	}

	public void setIntRate(String intRate) {
		this.intRate = intRate;
	}

	public String getVerifyYn() {
		return verifyYn;
	}

	public void setVerifyYn(String verifyYn) {
		this.verifyYn = verifyYn;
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
