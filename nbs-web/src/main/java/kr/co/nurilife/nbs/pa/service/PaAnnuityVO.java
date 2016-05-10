package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaAnnuityVO.java
 * @Description : 연금지급 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.15     한승우         최초생성
 * @ 2017.12.17     오지은         CSR-2017-0188 차세대 전환 대응
 * @ 2021.05.21     김성훈         CSR-2021-0463 불필요 로그 정리
 * @ 2023.07.07     윤태식         CSR-2023-0794 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaAnnuityVO extends CmmDefaultVO {

	private static final long serialVersionUID = 316123846568504048L;

	/** 증권번호 */
	private String contNo;

	/** 지급회차 */
	private String payTimes;

	/** 연금형태 */
	private String annuityTypeCd;

	/** 지급일 */
	private String payDt;

	/** 연금액 */
	private String payAmt;

	/** 세액 */
	private String taxAmt;

	/** 보증기간 */
	private String guarYy;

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
	 * 지급회차을(를) 반환한다.
	 * @return payTimes
	 */
	public String getPayTimes() {
		return payTimes;
	}

	/**
	 * 지급회차을(를) 설정한다.
	 * @param payTimes
	 */
	public void setPayTimes(String payTimes) {
		this.payTimes = payTimes;
	}

	/**
	 * 연금형태을(를) 반환한다.
	 * @return annuityTypeCd
	 */
	public String getAnnuityTypeCd() {
		return annuityTypeCd;
	}

	/**
	 * 연금형태을(를) 설정한다.
	 * @param annuityTypeCd
	 */
	public void setAnnuityTypeCd(String annuityTypeCd) {
		this.annuityTypeCd = annuityTypeCd;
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
	 * 연금액을(를) 반환한다.
	 * @return payAmt
	 */
	public String getPayAmt() {
		return payAmt;
	}

	/**
	 * 연금액을(를) 설정한다.
	 * @param payAmt
	 */
	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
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
	 * 보증기간을(를) 반환한다.
	 * @return guarYy
	 */
	public String getGuarYy() {
		return guarYy;
	}

	/**
	 * 보증기간을(를) 설정한다.
	 * @param guarYy
	 */
	public void setGuarYy(String guarYy) {
		this.guarYy = guarYy;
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
