package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfClawbackVO.java
 * @Description : 환수 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     황보람         최초생성
 * @ 2022.11.22     최동욱         CSR-2022-0696 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfClawbackVO extends CmmDefaultVO {

	private static final long serialVersionUID = 284283242232774641L;

	/** 환수번호 */
	private String clawbackNo;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 계약번호 */
	private String contNo;

	/** 발생일자 */
	private String occurDt;

	/** 환수사유 */
	private String reasonCd;

	/** 기지급수수료금액 */
	private String paidCommAmt;

	/** 환수금액 */
	private String clawbackAmt;

	/** 회수금액 */
	private String collectAmt;

	/** 분할횟수 */
	private String installCnt;

	/** 보증보험청구여부 */
	private String guaranteeUseYn;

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

	/**
	 * 환수번호을(를) 반환한다.
	 * @return clawbackNo
	 */
	public String getClawbackNo() {
		return clawbackNo;
	}

	/**
	 * 환수번호을(를) 설정한다.
	 * @param clawbackNo
	 */
	public void setClawbackNo(String clawbackNo) {
		this.clawbackNo = clawbackNo;
	}

	/**
	 * 설계사코드을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 설계사코드을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 설계사명을(를) 반환한다.
	 * @return agentNm
	 */
	public String getAgentNm() {
		return agentNm;
	}

	/**
	 * 설계사명을(를) 설정한다.
	 * @param agentNm
	 */
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	/**
	 * 계약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 계약번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 발생일자을(를) 반환한다.
	 * @return occurDt
	 */
	public String getOccurDt() {
		return occurDt;
	}

	/**
	 * 발생일자을(를) 설정한다.
	 * @param occurDt
	 */
	public void setOccurDt(String occurDt) {
		this.occurDt = occurDt;
	}

	/**
	 * 환수사유을(를) 반환한다.
	 * @return reasonCd
	 */
	public String getReasonCd() {
		return reasonCd;
	}

	/**
	 * 환수사유을(를) 설정한다.
	 * @param reasonCd
	 */
	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
	}

	/**
	 * 기지급수수료금액을(를) 반환한다.
	 * @return paidCommAmt
	 */
	public String getPaidCommAmt() {
		return paidCommAmt;
	}

	/**
	 * 기지급수수료금액을(를) 설정한다.
	 * @param paidCommAmt
	 */
	public void setPaidCommAmt(String paidCommAmt) {
		this.paidCommAmt = paidCommAmt;
	}

	/**
	 * 환수금액을(를) 반환한다.
	 * @return clawbackAmt
	 */
	public String getClawbackAmt() {
		return clawbackAmt;
	}

	/**
	 * 환수금액을(를) 설정한다.
	 * @param clawbackAmt
	 */
	public void setClawbackAmt(String clawbackAmt) {
		this.clawbackAmt = clawbackAmt;
	}

	/**
	 * 회수금액을(를) 반환한다.
	 * @return collectAmt
	 */
	public String getCollectAmt() {
		return collectAmt;
	}

	/**
	 * 회수금액을(를) 설정한다.
	 * @param collectAmt
	 */
	public void setCollectAmt(String collectAmt) {
		this.collectAmt = collectAmt;
	}

	/**
	 * 분할횟수을(를) 반환한다.
	 * @return installCnt
	 */
	public String getInstallCnt() {
		return installCnt;
	}

	/**
	 * 분할횟수을(를) 설정한다.
	 * @param installCnt
	 */
	public void setInstallCnt(String installCnt) {
		this.installCnt = installCnt;
	}

	/**
	 * 보증보험청구여부을(를) 반환한다.
	 * @return guaranteeUseYn
	 */
	public String getGuaranteeUseYn() {
		return guaranteeUseYn;
	}

	/**
	 * 보증보험청구여부을(를) 설정한다.
	 * @param guaranteeUseYn
	 */
	public void setGuaranteeUseYn(String guaranteeUseYn) {
		this.guaranteeUseYn = guaranteeUseYn;
	}

	/**
	 * 상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 처리자을(를) 반환한다.
	 * @return procUserId
	 */
	public String getProcUserId() {
		return procUserId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param procUserId
	 */
	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	/**
	 * 비고을(를) 반환한다.
	 * @return rmkCn
	 */
	public String getRmkCn() {
		return rmkCn;
	}

	/**
	 * 비고을(를) 설정한다.
	 * @param rmkCn
	 */
	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
	}

	/**
	 * 등록자ID을(를) 반환한다.
	 * @return regId
	 */
	public String getRegId() {
		return regId;
	}

	/**
	 * 등록자ID을(를) 설정한다.
	 * @param regId
	 */
	public void setRegId(String regId) {
		this.regId = regId;
	}

	/**
	 * 등록일시을(를) 반환한다.
	 * @return regDt
	 */
	public String getRegDt() {
		return regDt;
	}

	/**
	 * 등록일시을(를) 설정한다.
	 * @param regDt
	 */
	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	/**
	 * 수정자ID을(를) 반환한다.
	 * @return updId
	 */
	public String getUpdId() {
		return updId;
	}

	/**
	 * 수정자ID을(를) 설정한다.
	 * @param updId
	 */
	public void setUpdId(String updId) {
		this.updId = updId;
	}

	/**
	 * 수정일시을(를) 반환한다.
	 * @return updDt
	 */
	public String getUpdDt() {
		return updDt;
	}

	/**
	 * 수정일시을(를) 설정한다.
	 * @param updDt
	 */
	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
