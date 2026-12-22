package kr.co.nurilife.fis.rs.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacHistVO.java
 * @Description : 이연신계약비 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     임재현         최초생성
 * @ 2019.01.19     임재현         CSR-2019-0224 화면 항목 변경
 * @ 2019.08.06     강민호         CSR-2019-0450 화면 항목 변경
 * @ 2024.01.18     조은비         CSR-2024-0523 예외처리 보완
 * @ 2024.12.17     신미경         CSR-2024-0163 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsDacHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 323000799764657672L;

	/** 이연번호 */
	private String dacNo;

	/** 이력순번 */
	private String histSeq;

	/** 계약년월 */
	private String contYm;

	/** 이연금액 */
	private String deferAmt;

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

	public String getDacNo() {
		return dacNo;
	}

	public void setDacNo(String dacNo) {
		this.dacNo = dacNo;
	}

	public String getHistSeq() {
		return histSeq;
	}

	public void setHistSeq(String histSeq) {
		this.histSeq = histSeq;
	}

	public String getContYm() {
		return contYm;
	}

	public void setContYm(String contYm) {
		this.contYm = contYm;
	}

	public String getDeferAmt() {
		return deferAmt;
	}

	public void setDeferAmt(String deferAmt) {
		this.deferAmt = deferAmt;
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
