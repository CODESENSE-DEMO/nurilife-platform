package kr.co.nurilife.fis.iv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvBondVO.java
 * @Description : 채권투자 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class IvBondVO extends CmmDefaultVO {

	private static final long serialVersionUID = 159577391984251145L;

	/** 종목번호 */
	private String bondNo;

	/** 종목명 */
	private String bondNm;

	/** 발행기관명 */
	private String issuerNm;

	/** 발행일자 */
	private String issueDt;

	/** 만기일자 */
	private String maturityDt;

	/** 액면금액 */
	private String faceAmt;

	/** 매입금액 */
	private String buyAmt;

	/** 표면이율 */
	private String couponRate;

	/** 수익률 */
	private String yieldRate;

	/** 신용등급 */
	private String creditGradeCd;

	/** 이자주기개월 */
	private String intCycleMm;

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

	public String getBondNo() {
		return bondNo;
	}

	public void setBondNo(String bondNo) {
		this.bondNo = bondNo;
	}

	public String getBondNm() {
		return bondNm;
	}

	public void setBondNm(String bondNm) {
		this.bondNm = bondNm;
	}

	public String getIssuerNm() {
		return issuerNm;
	}

	public void setIssuerNm(String issuerNm) {
		this.issuerNm = issuerNm;
	}

	public String getIssueDt() {
		return issueDt;
	}

	public void setIssueDt(String issueDt) {
		this.issueDt = issueDt;
	}

	public String getMaturityDt() {
		return maturityDt;
	}

	public void setMaturityDt(String maturityDt) {
		this.maturityDt = maturityDt;
	}

	public String getFaceAmt() {
		return faceAmt;
	}

	public void setFaceAmt(String faceAmt) {
		this.faceAmt = faceAmt;
	}

	public String getBuyAmt() {
		return buyAmt;
	}

	public void setBuyAmt(String buyAmt) {
		this.buyAmt = buyAmt;
	}

	public String getCouponRate() {
		return couponRate;
	}

	public void setCouponRate(String couponRate) {
		this.couponRate = couponRate;
	}

	public String getYieldRate() {
		return yieldRate;
	}

	public void setYieldRate(String yieldRate) {
		this.yieldRate = yieldRate;
	}

	public String getCreditGradeCd() {
		return creditGradeCd;
	}

	public void setCreditGradeCd(String creditGradeCd) {
		this.creditGradeCd = creditGradeCd;
	}

	public String getIntCycleMm() {
		return intCycleMm;
	}

	public void setIntCycleMm(String intCycleMm) {
		this.intCycleMm = intCycleMm;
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
