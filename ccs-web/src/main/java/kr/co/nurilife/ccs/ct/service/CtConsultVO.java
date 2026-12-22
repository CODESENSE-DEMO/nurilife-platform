package kr.co.nurilife.ccs.ct.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtConsultVO.java
 * @Description : 상담이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtConsultVO extends CmmDefaultVO {

	private static final long serialVersionUID = 759882465740231141L;

	/** 상담번호 */
	private String consultNo;

	/** 상담일자 */
	private String consultDt;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 계약번호 */
	private String contNo;

	/** 상담유형 */
	private String consultTypeCd;

	/** 상담내용 */
	private String consultCn;

	/** 상담원ID */
	private String agentId;

	/** 재연락일자 */
	private String reContactDt;

	/** 본인확인여부 */
	private String authYn;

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

	public String getConsultNo() {
		return consultNo;
	}

	public void setConsultNo(String consultNo) {
		this.consultNo = consultNo;
	}

	public String getConsultDt() {
		return consultDt;
	}

	public void setConsultDt(String consultDt) {
		this.consultDt = consultDt;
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

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getConsultTypeCd() {
		return consultTypeCd;
	}

	public void setConsultTypeCd(String consultTypeCd) {
		this.consultTypeCd = consultTypeCd;
	}

	public String getConsultCn() {
		return consultCn;
	}

	public void setConsultCn(String consultCn) {
		this.consultCn = consultCn;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getReContactDt() {
		return reContactDt;
	}

	public void setReContactDt(String reContactDt) {
		this.reContactDt = reContactDt;
	}

	public String getAuthYn() {
		return authYn;
	}

	public void setAuthYn(String authYn) {
		this.authYn = authYn;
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
