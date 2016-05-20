package kr.co.nurilife.nbs.cl.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClInvestigationVO.java
 * @Description : 보험금조사 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.15     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ClInvestigationVO extends CmmDefaultVO {

	private static final long serialVersionUID = 128295412434382748L;

	/** 청구번호 */
	private String claimNo;

	/** 조사순번 */
	private String investSeq;

	/** 조사유형 */
	private String investTypeCd;

	/** 조사자 */
	private String investorNm;

	/** 의뢰일 */
	private String requestDt;

	/** 완료일 */
	private String completeDt;

	/** 조사결과 */
	private String resultCd;

	/** 조사내용 */
	private String resultCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 청구번호을(를) 반환한다.
	 * @return claimNo
	 */
	public String getClaimNo() {
		return claimNo;
	}

	/**
	 * 청구번호을(를) 설정한다.
	 * @param claimNo
	 */
	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	/**
	 * 조사순번을(를) 반환한다.
	 * @return investSeq
	 */
	public String getInvestSeq() {
		return investSeq;
	}

	/**
	 * 조사순번을(를) 설정한다.
	 * @param investSeq
	 */
	public void setInvestSeq(String investSeq) {
		this.investSeq = investSeq;
	}

	/**
	 * 조사유형을(를) 반환한다.
	 * @return investTypeCd
	 */
	public String getInvestTypeCd() {
		return investTypeCd;
	}

	/**
	 * 조사유형을(를) 설정한다.
	 * @param investTypeCd
	 */
	public void setInvestTypeCd(String investTypeCd) {
		this.investTypeCd = investTypeCd;
	}

	/**
	 * 조사자을(를) 반환한다.
	 * @return investorNm
	 */
	public String getInvestorNm() {
		return investorNm;
	}

	/**
	 * 조사자을(를) 설정한다.
	 * @param investorNm
	 */
	public void setInvestorNm(String investorNm) {
		this.investorNm = investorNm;
	}

	/**
	 * 의뢰일을(를) 반환한다.
	 * @return requestDt
	 */
	public String getRequestDt() {
		return requestDt;
	}

	/**
	 * 의뢰일을(를) 설정한다.
	 * @param requestDt
	 */
	public void setRequestDt(String requestDt) {
		this.requestDt = requestDt;
	}

	/**
	 * 완료일을(를) 반환한다.
	 * @return completeDt
	 */
	public String getCompleteDt() {
		return completeDt;
	}

	/**
	 * 완료일을(를) 설정한다.
	 * @param completeDt
	 */
	public void setCompleteDt(String completeDt) {
		this.completeDt = completeDt;
	}

	/**
	 * 조사결과을(를) 반환한다.
	 * @return resultCd
	 */
	public String getResultCd() {
		return resultCd;
	}

	/**
	 * 조사결과을(를) 설정한다.
	 * @param resultCd
	 */
	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
	}

	/**
	 * 조사내용을(를) 반환한다.
	 * @return resultCn
	 */
	public String getResultCn() {
		return resultCn;
	}

	/**
	 * 조사내용을(를) 설정한다.
	 * @param resultCn
	 */
	public void setResultCn(String resultCn) {
		this.resultCn = resultCn;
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
