package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaContractorChgVO.java
 * @Description : 계약자변경 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     오지은         최초생성
 * @ 2019.06.09     조은비         CSR-2019-0787 개인정보 마스킹 적용
 * @ 2020.04.27     강민호         CSR-2020-0002 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaContractorChgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 819916750816437095L;

	/** 증권번호 */
	private String contNo;

	/** 변경순번 */
	private String chgSeq;

	/** 변경전계약자 */
	private String befCustNo;

	/** 변경후계약자 */
	private String aftCustNo;

	/** 변경사유 */
	private String chgReasonCd;

	/** 피보험자동의 */
	private String consentYn;

	/** 적용일 */
	private String applyDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 증권번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 증권번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 변경순번을(를) 반환한다.
	 * @return chgSeq
	 */
	public String getChgSeq() {
		return chgSeq;
	}

	/**
	 * 변경순번을(를) 설정한다.
	 * @param chgSeq
	 */
	public void setChgSeq(String chgSeq) {
		this.chgSeq = chgSeq;
	}

	/**
	 * 변경전계약자을(를) 반환한다.
	 * @return befCustNo
	 */
	public String getBefCustNo() {
		return befCustNo;
	}

	/**
	 * 변경전계약자을(를) 설정한다.
	 * @param befCustNo
	 */
	public void setBefCustNo(String befCustNo) {
		this.befCustNo = befCustNo;
	}

	/**
	 * 변경후계약자을(를) 반환한다.
	 * @return aftCustNo
	 */
	public String getAftCustNo() {
		return aftCustNo;
	}

	/**
	 * 변경후계약자을(를) 설정한다.
	 * @param aftCustNo
	 */
	public void setAftCustNo(String aftCustNo) {
		this.aftCustNo = aftCustNo;
	}

	/**
	 * 변경사유을(를) 반환한다.
	 * @return chgReasonCd
	 */
	public String getChgReasonCd() {
		return chgReasonCd;
	}

	/**
	 * 변경사유을(를) 설정한다.
	 * @param chgReasonCd
	 */
	public void setChgReasonCd(String chgReasonCd) {
		this.chgReasonCd = chgReasonCd;
	}

	/**
	 * 피보험자동의을(를) 반환한다.
	 * @return consentYn
	 */
	public String getConsentYn() {
		return consentYn;
	}

	/**
	 * 피보험자동의을(를) 설정한다.
	 * @param consentYn
	 */
	public void setConsentYn(String consentYn) {
		this.consentYn = consentYn;
	}

	/**
	 * 적용일을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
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
