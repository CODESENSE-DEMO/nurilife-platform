package kr.co.nurilife.fis.gl.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlSlipVO.java
 * @Description : 회계전표 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     이정민         최초생성
 * @ 2014.02.04     장혜린         CSR-2014-0259 검색조건 기본값 변경
 * @ 2014.11.14     신미경         CSR-2014-0568 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlSlipVO extends CmmDefaultVO {

	private static final long serialVersionUID = 379592911355843691L;

	/** 전표번호 */
	private String slipNo;

	/** 전표일자 */
	private String slipDt;

	/** 전표유형 */
	private String slipTypeCd;

	/** 회계단위 */
	private String acctUnitCd;

	/** 발의부서 */
	private String deptCd;

	/** 전표제목 */
	private String slipNm;

	/** 차변금액 */
	private String debitAmt;

	/** 대변금액 */
	private String creditAmt;

	/** 통화코드 */
	private String currCd;

	/** 환율 */
	private String exchRate;

	/** 역분개여부 */
	private String revSlipYn;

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

	public String getSlipNo() {
		return slipNo;
	}

	public void setSlipNo(String slipNo) {
		this.slipNo = slipNo;
	}

	public String getSlipDt() {
		return slipDt;
	}

	public void setSlipDt(String slipDt) {
		this.slipDt = slipDt;
	}

	public String getSlipTypeCd() {
		return slipTypeCd;
	}

	public void setSlipTypeCd(String slipTypeCd) {
		this.slipTypeCd = slipTypeCd;
	}

	public String getAcctUnitCd() {
		return acctUnitCd;
	}

	public void setAcctUnitCd(String acctUnitCd) {
		this.acctUnitCd = acctUnitCd;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getSlipNm() {
		return slipNm;
	}

	public void setSlipNm(String slipNm) {
		this.slipNm = slipNm;
	}

	public String getDebitAmt() {
		return debitAmt;
	}

	public void setDebitAmt(String debitAmt) {
		this.debitAmt = debitAmt;
	}

	public String getCreditAmt() {
		return creditAmt;
	}

	public void setCreditAmt(String creditAmt) {
		this.creditAmt = creditAmt;
	}

	public String getCurrCd() {
		return currCd;
	}

	public void setCurrCd(String currCd) {
		this.currCd = currCd;
	}

	public String getExchRate() {
		return exchRate;
	}

	public void setExchRate(String exchRate) {
		this.exchRate = exchRate;
	}

	public String getRevSlipYn() {
		return revSlipYn;
	}

	public void setRevSlipYn(String revSlipYn) {
		this.revSlipYn = revSlipYn;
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
