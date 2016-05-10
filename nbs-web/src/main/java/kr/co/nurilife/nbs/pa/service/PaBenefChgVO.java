package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaBenefChgVO.java
 * @Description : 수익자변경 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.19     신미경         최초생성
 * @ 2024.06.05     박지영         CSR-2024-0330 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaBenefChgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 366378187856862532L;

	/** 증권번호 */
	private String contNo;

	/** 변경순번 */
	private String chgSeq;

	/** 수익자유형 */
	private String benefTypeCd;

	/** 변경전수익자 */
	private String befCustNo;

	/** 변경후수익자 */
	private String aftCustNo;

	/** 지분율 */
	private String shareRate;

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
	 * 수익자유형을(를) 반환한다.
	 * @return benefTypeCd
	 */
	public String getBenefTypeCd() {
		return benefTypeCd;
	}

	/**
	 * 수익자유형을(를) 설정한다.
	 * @param benefTypeCd
	 */
	public void setBenefTypeCd(String benefTypeCd) {
		this.benefTypeCd = benefTypeCd;
	}

	/**
	 * 변경전수익자을(를) 반환한다.
	 * @return befCustNo
	 */
	public String getBefCustNo() {
		return befCustNo;
	}

	/**
	 * 변경전수익자을(를) 설정한다.
	 * @param befCustNo
	 */
	public void setBefCustNo(String befCustNo) {
		this.befCustNo = befCustNo;
	}

	/**
	 * 변경후수익자을(를) 반환한다.
	 * @return aftCustNo
	 */
	public String getAftCustNo() {
		return aftCustNo;
	}

	/**
	 * 변경후수익자을(를) 설정한다.
	 * @param aftCustNo
	 */
	public void setAftCustNo(String aftCustNo) {
		this.aftCustNo = aftCustNo;
	}

	/**
	 * 지분율을(를) 반환한다.
	 * @return shareRate
	 */
	public String getShareRate() {
		return shareRate;
	}

	/**
	 * 지분율을(를) 설정한다.
	 * @param shareRate
	 */
	public void setShareRate(String shareRate) {
		this.shareRate = shareRate;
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
