package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqClaimReqVO.java
 * @Description : 보험금청구 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqClaimReqVO extends CmmDefaultVO {

	private static final long serialVersionUID = 908343190628078967L;

	/** 청구번호 */
	private String claimReqNo;

	/** 계약번호 */
	private String contNo;

	/** 회원번호 */
	private String memberNo;

	/** 피보험자명 */
	private String insuredNm;

	/** 사고일자 */
	private String accidentDt;

	/** 청구유형 */
	private String claimTypeCd;

	/** 의료기관명 */
	private String hospitalNm;

	/** 질병코드 */
	private String diseaseCd;

	/** 청구금액 */
	private String claimAmt;

	/** 접수일자 */
	private String receiveDt;

	/** 지급은행 */
	private String bankCd;

	/** 지급계좌번호 */
	private String acctNo;

	/** 간편청구여부 */
	private String simpleYn;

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
	 * 청구번호을(를) 반환한다.
	 * @return claimReqNo
	 */
	public String getClaimReqNo() {
		return claimReqNo;
	}

	/**
	 * 청구번호을(를) 설정한다.
	 * @param claimReqNo
	 */
	public void setClaimReqNo(String claimReqNo) {
		this.claimReqNo = claimReqNo;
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
	 * 회원번호을(를) 반환한다.
	 * @return memberNo
	 */
	public String getMemberNo() {
		return memberNo;
	}

	/**
	 * 회원번호을(를) 설정한다.
	 * @param memberNo
	 */
	public void setMemberNo(String memberNo) {
		this.memberNo = memberNo;
	}

	/**
	 * 피보험자명을(를) 반환한다.
	 * @return insuredNm
	 */
	public String getInsuredNm() {
		return insuredNm;
	}

	/**
	 * 피보험자명을(를) 설정한다.
	 * @param insuredNm
	 */
	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	/**
	 * 사고일자을(를) 반환한다.
	 * @return accidentDt
	 */
	public String getAccidentDt() {
		return accidentDt;
	}

	/**
	 * 사고일자을(를) 설정한다.
	 * @param accidentDt
	 */
	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	/**
	 * 청구유형을(를) 반환한다.
	 * @return claimTypeCd
	 */
	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	/**
	 * 청구유형을(를) 설정한다.
	 * @param claimTypeCd
	 */
	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	/**
	 * 의료기관명을(를) 반환한다.
	 * @return hospitalNm
	 */
	public String getHospitalNm() {
		return hospitalNm;
	}

	/**
	 * 의료기관명을(를) 설정한다.
	 * @param hospitalNm
	 */
	public void setHospitalNm(String hospitalNm) {
		this.hospitalNm = hospitalNm;
	}

	/**
	 * 질병코드을(를) 반환한다.
	 * @return diseaseCd
	 */
	public String getDiseaseCd() {
		return diseaseCd;
	}

	/**
	 * 질병코드을(를) 설정한다.
	 * @param diseaseCd
	 */
	public void setDiseaseCd(String diseaseCd) {
		this.diseaseCd = diseaseCd;
	}

	/**
	 * 청구금액을(를) 반환한다.
	 * @return claimAmt
	 */
	public String getClaimAmt() {
		return claimAmt;
	}

	/**
	 * 청구금액을(를) 설정한다.
	 * @param claimAmt
	 */
	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	/**
	 * 접수일자을(를) 반환한다.
	 * @return receiveDt
	 */
	public String getReceiveDt() {
		return receiveDt;
	}

	/**
	 * 접수일자을(를) 설정한다.
	 * @param receiveDt
	 */
	public void setReceiveDt(String receiveDt) {
		this.receiveDt = receiveDt;
	}

	/**
	 * 지급은행을(를) 반환한다.
	 * @return bankCd
	 */
	public String getBankCd() {
		return bankCd;
	}

	/**
	 * 지급은행을(를) 설정한다.
	 * @param bankCd
	 */
	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	/**
	 * 지급계좌번호을(를) 반환한다.
	 * @return acctNo
	 */
	public String getAcctNo() {
		return acctNo;
	}

	/**
	 * 지급계좌번호을(를) 설정한다.
	 * @param acctNo
	 */
	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	/**
	 * 간편청구여부을(를) 반환한다.
	 * @return simpleYn
	 */
	public String getSimpleYn() {
		return simpleYn;
	}

	/**
	 * 간편청구여부을(를) 설정한다.
	 * @param simpleYn
	 */
	public void setSimpleYn(String simpleYn) {
		this.simpleYn = simpleYn;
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
