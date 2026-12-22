package kr.co.nurilife.ccs.ct.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtScriptHistVO.java
 * @Description : 상담스크립트 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     조은비         최초생성
 * @ 2019.06.12     한승우         CSR-2019-0223 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtScriptHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 161220221159665109L;

	/** 스크립트번호 */
	private String scriptNo;

	/** 이력순번 */
	private String histSeq;

	/** 스크립트명 */
	private String scriptNm;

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

	public String getScriptNo() {
		return scriptNo;
	}

	public void setScriptNo(String scriptNo) {
		this.scriptNo = scriptNo;
	}

	public String getHistSeq() {
		return histSeq;
	}

	public void setHistSeq(String histSeq) {
		this.histSeq = histSeq;
	}

	public String getScriptNm() {
		return scriptNm;
	}

	public void setScriptNm(String scriptNm) {
		this.scriptNm = scriptNm;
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
