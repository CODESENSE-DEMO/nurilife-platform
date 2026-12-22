package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractVO.java
 * @Description : 계약팩트 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactContractVO extends CmmDefaultVO {

	private static final long serialVersionUID = 485067680220546963L;

	/** 팩트번호 */
	private String factContNo;

	/** 기준일자 */
	private String baseDt;

	/** 계약번호 */
	private String contNo;

	/** 상품키 */
	private String prodKey;

	/** 조직키 */
	private String orgKey;

	/** 계약건수 */
	private String contCnt;

	/** 월초보험료금액 */
	private String premAmt;

	/** 가입금액 */
	private String sumAssuredAmt;

	/** 유지개월 */
	private String persistMm;

	/** 실효해약여부 */
	private String lapseYn;

	/** 계약명 */
	private String contNm;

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
	 * 팩트번호을(를) 반환한다.
	 * @return factContNo
	 */
	public String getFactContNo() {
		return factContNo;
	}

	/**
	 * 팩트번호을(를) 설정한다.
	 * @param factContNo
	 */
	public void setFactContNo(String factContNo) {
		this.factContNo = factContNo;
	}

	/**
	 * 기준일자을(를) 반환한다.
	 * @return baseDt
	 */
	public String getBaseDt() {
		return baseDt;
	}

	/**
	 * 기준일자을(를) 설정한다.
	 * @param baseDt
	 */
	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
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
	 * 상품키을(를) 반환한다.
	 * @return prodKey
	 */
	public String getProdKey() {
		return prodKey;
	}

	/**
	 * 상품키을(를) 설정한다.
	 * @param prodKey
	 */
	public void setProdKey(String prodKey) {
		this.prodKey = prodKey;
	}

	/**
	 * 조직키을(를) 반환한다.
	 * @return orgKey
	 */
	public String getOrgKey() {
		return orgKey;
	}

	/**
	 * 조직키을(를) 설정한다.
	 * @param orgKey
	 */
	public void setOrgKey(String orgKey) {
		this.orgKey = orgKey;
	}

	/**
	 * 계약건수을(를) 반환한다.
	 * @return contCnt
	 */
	public String getContCnt() {
		return contCnt;
	}

	/**
	 * 계약건수을(를) 설정한다.
	 * @param contCnt
	 */
	public void setContCnt(String contCnt) {
		this.contCnt = contCnt;
	}

	/**
	 * 월초보험료금액을(를) 반환한다.
	 * @return premAmt
	 */
	public String getPremAmt() {
		return premAmt;
	}

	/**
	 * 월초보험료금액을(를) 설정한다.
	 * @param premAmt
	 */
	public void setPremAmt(String premAmt) {
		this.premAmt = premAmt;
	}

	/**
	 * 가입금액을(를) 반환한다.
	 * @return sumAssuredAmt
	 */
	public String getSumAssuredAmt() {
		return sumAssuredAmt;
	}

	/**
	 * 가입금액을(를) 설정한다.
	 * @param sumAssuredAmt
	 */
	public void setSumAssuredAmt(String sumAssuredAmt) {
		this.sumAssuredAmt = sumAssuredAmt;
	}

	/**
	 * 유지개월을(를) 반환한다.
	 * @return persistMm
	 */
	public String getPersistMm() {
		return persistMm;
	}

	/**
	 * 유지개월을(를) 설정한다.
	 * @param persistMm
	 */
	public void setPersistMm(String persistMm) {
		this.persistMm = persistMm;
	}

	/**
	 * 실효해약여부을(를) 반환한다.
	 * @return lapseYn
	 */
	public String getLapseYn() {
		return lapseYn;
	}

	/**
	 * 실효해약여부을(를) 설정한다.
	 * @param lapseYn
	 */
	public void setLapseYn(String lapseYn) {
		this.lapseYn = lapseYn;
	}

	/**
	 * 계약명을(를) 반환한다.
	 * @return contNm
	 */
	public String getContNm() {
		return contNm;
	}

	/**
	 * 계약명을(를) 설정한다.
	 * @param contNm
	 */
	public void setContNm(String contNm) {
		this.contNm = contNm;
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
