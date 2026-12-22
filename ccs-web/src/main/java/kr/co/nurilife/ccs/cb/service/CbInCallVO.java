package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbInCallVO.java
 * @Description : 인바운드콜 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     신미경         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbInCallVO extends CmmDefaultVO {

	private static final long serialVersionUID = 786589659188910359L;

	/** 콜번호 */
	private String callNo;

	/** 콜일자 */
	private String callDt;

	/** 콜시각 */
	private String callTm;

	/** 발신번호 */
	private String callerTelNo;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** ARS메뉴 */
	private String ivrMenuCd;

	/** 대기초 */
	private String waitSec;

	/** 통화초 */
	private String talkSec;

	/** 상담원ID */
	private String agentId;

	/** 포기호여부 */
	private String abandonYn;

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

	public String getCallNo() {
		return callNo;
	}

	public void setCallNo(String callNo) {
		this.callNo = callNo;
	}

	public String getCallDt() {
		return callDt;
	}

	public void setCallDt(String callDt) {
		this.callDt = callDt;
	}

	public String getCallTm() {
		return callTm;
	}

	public void setCallTm(String callTm) {
		this.callTm = callTm;
	}

	public String getCallerTelNo() {
		return callerTelNo;
	}

	public void setCallerTelNo(String callerTelNo) {
		this.callerTelNo = callerTelNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getIvrMenuCd() {
		return ivrMenuCd;
	}

	public void setIvrMenuCd(String ivrMenuCd) {
		this.ivrMenuCd = ivrMenuCd;
	}

	public String getWaitSec() {
		return waitSec;
	}

	public void setWaitSec(String waitSec) {
		this.waitSec = waitSec;
	}

	public String getTalkSec() {
		return talkSec;
	}

	public void setTalkSec(String talkSec) {
		this.talkSec = talkSec;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAbandonYn() {
		return abandonYn;
	}

	public void setAbandonYn(String abandonYn) {
		this.abandonYn = abandonYn;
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
