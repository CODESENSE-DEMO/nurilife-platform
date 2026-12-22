package kr.co.nurilife.fis.ar.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArSuspenseVO.java
 * @Description : 가수금 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     장혜린         최초생성
 * @ 2023.09.13     신미경         CSR-2023-0254 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ArSuspenseVO extends CmmDefaultVO {

	private static final long serialVersionUID = 509419239740434352L;

	/** 가수번호 */
	private String suspNo;

	/** 입금일자 */
	private String depositDt;

	/** 은행코드 */
	private String bankCd;

	/** 입금자명 */
	private String depositorNm;

	/** 입금금액 */
	private String depositAmt;

	/** 정리금액 */
	private String clearAmt;

	/** 정리기한일자 */
	private String clearDueDt;

	/** 가수유형 */
	private String suspTypeCd;

	/** 추정계약번호 */
	private String contNo;

	/** 자동매칭여부 */
	private String autoMatchYn;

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

	public String getSuspNo() {
		return suspNo;
	}

	public void setSuspNo(String suspNo) {
		this.suspNo = suspNo;
	}

	public String getDepositDt() {
		return depositDt;
	}

	public void setDepositDt(String depositDt) {
		this.depositDt = depositDt;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getDepositAmt() {
		return depositAmt;
	}

	public void setDepositAmt(String depositAmt) {
		this.depositAmt = depositAmt;
	}

	public String getClearAmt() {
		return clearAmt;
	}

	public void setClearAmt(String clearAmt) {
		this.clearAmt = clearAmt;
	}

	public String getClearDueDt() {
		return clearDueDt;
	}

	public void setClearDueDt(String clearDueDt) {
		this.clearDueDt = clearDueDt;
	}

	public String getSuspTypeCd() {
		return suspTypeCd;
	}

	public void setSuspTypeCd(String suspTypeCd) {
		this.suspTypeCd = suspTypeCd;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getAutoMatchYn() {
		return autoMatchYn;
	}

	public void setAutoMatchYn(String autoMatchYn) {
		this.autoMatchYn = autoMatchYn;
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
