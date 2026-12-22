package kr.co.nurilife.fis.ar.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArReceivableVO.java
 * @Description : 미수채권 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ArReceivableVO extends CmmDefaultVO {

	private static final long serialVersionUID = 854624576966876561L;

	/** 채권번호 */
	private String recvNo;

	/** 발생일자 */
	private String occurDt;

	/** 만기일자 */
	private String dueDt;

	/** 채무자코드 */
	private String debtorCd;

	/** 채무자명 */
	private String debtorNm;

	/** 채권유형 */
	private String recvTypeCd;

	/** 원금금액 */
	private String principalAmt;

	/** 이자금액 */
	private String interestAmt;

	/** 회수금액 */
	private String collectAmt;

	/** 부실채권여부 */
	private String badDebtYn;

	/** 보증여부 */
	private String guaranteeYn;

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

	public String getRecvNo() {
		return recvNo;
	}

	public void setRecvNo(String recvNo) {
		this.recvNo = recvNo;
	}

	public String getOccurDt() {
		return occurDt;
	}

	public void setOccurDt(String occurDt) {
		this.occurDt = occurDt;
	}

	public String getDueDt() {
		return dueDt;
	}

	public void setDueDt(String dueDt) {
		this.dueDt = dueDt;
	}

	public String getDebtorCd() {
		return debtorCd;
	}

	public void setDebtorCd(String debtorCd) {
		this.debtorCd = debtorCd;
	}

	public String getDebtorNm() {
		return debtorNm;
	}

	public void setDebtorNm(String debtorNm) {
		this.debtorNm = debtorNm;
	}

	public String getRecvTypeCd() {
		return recvTypeCd;
	}

	public void setRecvTypeCd(String recvTypeCd) {
		this.recvTypeCd = recvTypeCd;
	}

	public String getPrincipalAmt() {
		return principalAmt;
	}

	public void setPrincipalAmt(String principalAmt) {
		this.principalAmt = principalAmt;
	}

	public String getInterestAmt() {
		return interestAmt;
	}

	public void setInterestAmt(String interestAmt) {
		this.interestAmt = interestAmt;
	}

	public String getCollectAmt() {
		return collectAmt;
	}

	public void setCollectAmt(String collectAmt) {
		this.collectAmt = collectAmt;
	}

	public String getBadDebtYn() {
		return badDebtYn;
	}

	public void setBadDebtYn(String badDebtYn) {
		this.badDebtYn = badDebtYn;
	}

	public String getGuaranteeYn() {
		return guaranteeYn;
	}

	public void setGuaranteeYn(String guaranteeYn) {
		this.guaranteeYn = guaranteeYn;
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
