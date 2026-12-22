package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbCallbackVO.java
 * @Description : 콜백 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     장혜린         최초생성
 * @ 2016.10.02     윤태식         CSR-2016-0169 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbCallbackVO extends CmmDefaultVO {

	private static final long serialVersionUID = 624240644731219720L;

	/** 콜백번호 */
	private String callbackNo;

	/** 요청일자 */
	private String reqDt;

	/** 요청시각 */
	private String reqTm;

	/** 고객명 */
	private String custNm;

	/** 전화번호 */
	private String telNo;

	/** 희망일자 */
	private String hopeDt;

	/** 희망시각 */
	private String hopeTm;

	/** 콜백사유 */
	private String reasonCd;

	/** 시도횟수 */
	private String tryCnt;

	/** 상담원ID */
	private String agentId;

	/** 우선순위 */
	private String priorityCd;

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

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getReqDt() {
		return reqDt;
	}

	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	public String getReqTm() {
		return reqTm;
	}

	public void setReqTm(String reqTm) {
		this.reqTm = reqTm;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getHopeDt() {
		return hopeDt;
	}

	public void setHopeDt(String hopeDt) {
		this.hopeDt = hopeDt;
	}

	public String getHopeTm() {
		return hopeTm;
	}

	public void setHopeTm(String hopeTm) {
		this.hopeTm = hopeTm;
	}

	public String getReasonCd() {
		return reasonCd;
	}

	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
	}

	public String getTryCnt() {
		return tryCnt;
	}

	public void setTryCnt(String tryCnt) {
		this.tryCnt = tryCnt;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getPriorityCd() {
		return priorityCd;
	}

	public void setPriorityCd(String priorityCd) {
		this.priorityCd = priorityCd;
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
