package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactPremiumVO.java
 * @Description : 수입보험료팩트 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     조은비         최초생성
 * @ 2024.04.10     권혁진         CSR-2024-0818 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactPremiumVO extends CmmDefaultVO {

	private static final long serialVersionUID = 156339709065923521L;

	/** 팩트번호 */
	private String factPremNo;

	/** 기준일자 */
	private String baseDt;

	/** 상품키 */
	private String prodKey;

	/** 채널 */
	private String channelCd;

	/** 보험료구분명 */
	private String premNm;

	/** 초회보험료금액 */
	private String firstPremAmt;

	/** 계속보험료금액 */
	private String contPremAmt;

	/** 미수보험료금액 */
	private String unpaidAmt;

	/** 납입건수 */
	private String payCnt;

	/** 조정여부 */
	private String adjustYn;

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
	 * @return factPremNo
	 */
	public String getFactPremNo() {
		return factPremNo;
	}

	/**
	 * 팩트번호을(를) 설정한다.
	 * @param factPremNo
	 */
	public void setFactPremNo(String factPremNo) {
		this.factPremNo = factPremNo;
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
	 * 채널을(를) 반환한다.
	 * @return channelCd
	 */
	public String getChannelCd() {
		return channelCd;
	}

	/**
	 * 채널을(를) 설정한다.
	 * @param channelCd
	 */
	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	/**
	 * 보험료구분명을(를) 반환한다.
	 * @return premNm
	 */
	public String getPremNm() {
		return premNm;
	}

	/**
	 * 보험료구분명을(를) 설정한다.
	 * @param premNm
	 */
	public void setPremNm(String premNm) {
		this.premNm = premNm;
	}

	/**
	 * 초회보험료금액을(를) 반환한다.
	 * @return firstPremAmt
	 */
	public String getFirstPremAmt() {
		return firstPremAmt;
	}

	/**
	 * 초회보험료금액을(를) 설정한다.
	 * @param firstPremAmt
	 */
	public void setFirstPremAmt(String firstPremAmt) {
		this.firstPremAmt = firstPremAmt;
	}

	/**
	 * 계속보험료금액을(를) 반환한다.
	 * @return contPremAmt
	 */
	public String getContPremAmt() {
		return contPremAmt;
	}

	/**
	 * 계속보험료금액을(를) 설정한다.
	 * @param contPremAmt
	 */
	public void setContPremAmt(String contPremAmt) {
		this.contPremAmt = contPremAmt;
	}

	/**
	 * 미수보험료금액을(를) 반환한다.
	 * @return unpaidAmt
	 */
	public String getUnpaidAmt() {
		return unpaidAmt;
	}

	/**
	 * 미수보험료금액을(를) 설정한다.
	 * @param unpaidAmt
	 */
	public void setUnpaidAmt(String unpaidAmt) {
		this.unpaidAmt = unpaidAmt;
	}

	/**
	 * 납입건수을(를) 반환한다.
	 * @return payCnt
	 */
	public String getPayCnt() {
		return payCnt;
	}

	/**
	 * 납입건수을(를) 설정한다.
	 * @param payCnt
	 */
	public void setPayCnt(String payCnt) {
		this.payCnt = payCnt;
	}

	/**
	 * 조정여부을(를) 반환한다.
	 * @return adjustYn
	 */
	public String getAdjustYn() {
		return adjustYn;
	}

	/**
	 * 조정여부을(를) 설정한다.
	 * @param adjustYn
	 */
	public void setAdjustYn(String adjustYn) {
		this.adjustYn = adjustYn;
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
