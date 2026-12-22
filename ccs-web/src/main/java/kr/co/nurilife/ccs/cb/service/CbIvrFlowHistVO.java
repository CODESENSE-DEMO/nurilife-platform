package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowHistVO.java
 * @Description : ARS시나리오 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     윤태식         최초생성
 * @ 2015.04.25     황보람         CSR-2015-0345 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbIvrFlowHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 129092664812365790L;

	/** 시나리오번호 */
	private String ivrFlowNo;

	/** 이력순번 */
	private String histSeq;

	/** 시나리오명 */
	private String ivrFlowNm;

	/** 적용시작일자 */
	private String applyStartDt;

	/** 변경구분 */
	private String chgTypeCd;

	/** 변경전상태 */
	private String befStatCd;

	/** 변경후상태 */
	private String aftStatCd;

	/** 변경전값 */
	private String befValueCn;

	/** 변경후값 */
	private String aftValueCn;

	/** 변경사유 */
	private String chgReasonCn;

	/** 변경자 */
	private String chgUserId;

	/** 변경일시 */
	private String chgDt;

	/** 변경IP */
	private String chgIp;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getIvrFlowNo() {
		return ivrFlowNo;
	}

	public void setIvrFlowNo(String ivrFlowNo) {
		this.ivrFlowNo = ivrFlowNo;
	}

	public String getHistSeq() {
		return histSeq;
	}

	public void setHistSeq(String histSeq) {
		this.histSeq = histSeq;
	}

	public String getIvrFlowNm() {
		return ivrFlowNm;
	}

	public void setIvrFlowNm(String ivrFlowNm) {
		this.ivrFlowNm = ivrFlowNm;
	}

	public String getApplyStartDt() {
		return applyStartDt;
	}

	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
	}

	public String getChgTypeCd() {
		return chgTypeCd;
	}

	public void setChgTypeCd(String chgTypeCd) {
		this.chgTypeCd = chgTypeCd;
	}

	public String getBefStatCd() {
		return befStatCd;
	}

	public void setBefStatCd(String befStatCd) {
		this.befStatCd = befStatCd;
	}

	public String getAftStatCd() {
		return aftStatCd;
	}

	public void setAftStatCd(String aftStatCd) {
		this.aftStatCd = aftStatCd;
	}

	public String getBefValueCn() {
		return befValueCn;
	}

	public void setBefValueCn(String befValueCn) {
		this.befValueCn = befValueCn;
	}

	public String getAftValueCn() {
		return aftValueCn;
	}

	public void setAftValueCn(String aftValueCn) {
		this.aftValueCn = aftValueCn;
	}

	public String getChgReasonCn() {
		return chgReasonCn;
	}

	public void setChgReasonCn(String chgReasonCn) {
		this.chgReasonCn = chgReasonCn;
	}

	public String getChgUserId() {
		return chgUserId;
	}

	public void setChgUserId(String chgUserId) {
		this.chgUserId = chgUserId;
	}

	public String getChgDt() {
		return chgDt;
	}

	public void setChgDt(String chgDt) {
		this.chgDt = chgDt;
	}

	public String getChgIp() {
		return chgIp;
	}

	public void setChgIp(String chgIp) {
		this.chgIp = chgIp;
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
