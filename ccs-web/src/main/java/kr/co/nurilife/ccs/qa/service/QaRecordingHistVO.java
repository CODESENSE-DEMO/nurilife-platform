package kr.co.nurilife.ccs.qa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingHistVO.java
 * @Description : 녹취 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     이정민         최초생성
 * @ 2015.09.26     정수진         CSR-2015-0432 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaRecordingHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 290394178459206396L;

	/** 녹취번호 */
	private String recordNo;

	/** 이력순번 */
	private String histSeq;

	/** 상담원명 */
	private String agentNm;

	/** 녹취일자 */
	private String recordDt;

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

	public String getRecordNo() {
		return recordNo;
	}

	public void setRecordNo(String recordNo) {
		this.recordNo = recordNo;
	}

	public String getHistSeq() {
		return histSeq;
	}

	public void setHistSeq(String histSeq) {
		this.histSeq = histSeq;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getRecordDt() {
		return recordDt;
	}

	public void setRecordDt(String recordDt) {
		this.recordDt = recordDt;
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
