package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaAddrChgVO.java
 * @Description : 주소변경 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     장혜린         최초생성
 * @ 2017.06.13     오지은         CSR-2017-0510 예외처리 보완
 * @ 2019.03.16     권혁진         CSR-2019-0416 화면 항목 변경
 * @ 2023.09.25     이정민         CSR-2023-0128 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaAddrChgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 827176291991053141L;

	/** 고객번호 */
	private String custNo;

	/** 변경순번 */
	private String chgSeq;

	/** 변경전주소 */
	private String befAddr;

	/** 변경후주소 */
	private String aftAddr;

	/** 우편번호 */
	private String zip;

	/** 변경채널 */
	private String chgChannelCd;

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
	 * 고객번호을(를) 반환한다.
	 * @return custNo
	 */
	public String getCustNo() {
		return custNo;
	}

	/**
	 * 고객번호을(를) 설정한다.
	 * @param custNo
	 */
	public void setCustNo(String custNo) {
		this.custNo = custNo;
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
	 * 변경전주소을(를) 반환한다.
	 * @return befAddr
	 */
	public String getBefAddr() {
		return befAddr;
	}

	/**
	 * 변경전주소을(를) 설정한다.
	 * @param befAddr
	 */
	public void setBefAddr(String befAddr) {
		this.befAddr = befAddr;
	}

	/**
	 * 변경후주소을(를) 반환한다.
	 * @return aftAddr
	 */
	public String getAftAddr() {
		return aftAddr;
	}

	/**
	 * 변경후주소을(를) 설정한다.
	 * @param aftAddr
	 */
	public void setAftAddr(String aftAddr) {
		this.aftAddr = aftAddr;
	}

	/**
	 * 우편번호을(를) 반환한다.
	 * @return zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * 우편번호을(를) 설정한다.
	 * @param zip
	 */
	public void setZip(String zip) {
		this.zip = zip;
	}

	/**
	 * 변경채널을(를) 반환한다.
	 * @return chgChannelCd
	 */
	public String getChgChannelCd() {
		return chgChannelCd;
	}

	/**
	 * 변경채널을(를) 설정한다.
	 * @param chgChannelCd
	 */
	public void setChgChannelCd(String chgChannelCd) {
		this.chgChannelCd = chgChannelCd;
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
