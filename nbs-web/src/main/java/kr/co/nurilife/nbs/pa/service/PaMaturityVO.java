package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaMaturityVO.java
 * @Description : 만기 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.01     한승우         최초생성
 * @ 2017.12.20     신미경         CSR-2017-0620 예외처리 보완
 * @ 2019.04.04     이정민         CSR-2019-0562 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaMaturityVO extends CmmDefaultVO {

	private static final long serialVersionUID = 276373470159925155L;

	/** 증권번호 */
	private String contNo;

	/** 만기일 */
	private String maturityDt;

	/** 만기환급금 */
	private String maturityAmt;

	/** 배당금 */
	private String dividendAmt;

	/** 세액 */
	private String taxAmt;

	/** 지급액 */
	private String payAmt;

	/** 안내일 */
	private String noticeDt;

	/** 지급일 */
	private String payDt;

	/** 상태 */
	private String statCd;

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
	 * 만기일을(를) 반환한다.
	 * @return maturityDt
	 */
	public String getMaturityDt() {
		return maturityDt;
	}

	/**
	 * 만기일을(를) 설정한다.
	 * @param maturityDt
	 */
	public void setMaturityDt(String maturityDt) {
		this.maturityDt = maturityDt;
	}

	/**
	 * 만기환급금을(를) 반환한다.
	 * @return maturityAmt
	 */
	public String getMaturityAmt() {
		return maturityAmt;
	}

	/**
	 * 만기환급금을(를) 설정한다.
	 * @param maturityAmt
	 */
	public void setMaturityAmt(String maturityAmt) {
		this.maturityAmt = maturityAmt;
	}

	/**
	 * 배당금을(를) 반환한다.
	 * @return dividendAmt
	 */
	public String getDividendAmt() {
		return dividendAmt;
	}

	/**
	 * 배당금을(를) 설정한다.
	 * @param dividendAmt
	 */
	public void setDividendAmt(String dividendAmt) {
		this.dividendAmt = dividendAmt;
	}

	/**
	 * 세액을(를) 반환한다.
	 * @return taxAmt
	 */
	public String getTaxAmt() {
		return taxAmt;
	}

	/**
	 * 세액을(를) 설정한다.
	 * @param taxAmt
	 */
	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
	}

	/**
	 * 지급액을(를) 반환한다.
	 * @return payAmt
	 */
	public String getPayAmt() {
		return payAmt;
	}

	/**
	 * 지급액을(를) 설정한다.
	 * @param payAmt
	 */
	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	/**
	 * 안내일을(를) 반환한다.
	 * @return noticeDt
	 */
	public String getNoticeDt() {
		return noticeDt;
	}

	/**
	 * 안내일을(를) 설정한다.
	 * @param noticeDt
	 */
	public void setNoticeDt(String noticeDt) {
		this.noticeDt = noticeDt;
	}

	/**
	 * 지급일을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 지급일을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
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
