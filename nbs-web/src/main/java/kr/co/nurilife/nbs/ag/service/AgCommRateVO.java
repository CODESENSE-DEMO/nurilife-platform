package kr.co.nurilife.nbs.ag.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgCommRateVO.java
 * @Description : 수수료율 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.27     오지은         최초생성
 * @ 2017.07.02     최동욱         CSR-2017-0705 불필요 로그 정리
 * @ 2019.12.25     임재현         CSR-2019-0635 컬럼 추가에 따른 수정
 * @ 2021.05.21     정수진         CSR-2021-0441 화면 항목 변경
 * @ 2023.01.18     이정민         CSR-2023-0790 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AgCommRateVO extends CmmDefaultVO {

	private static final long serialVersionUID = 792095402461659278L;

	/** 상품분류 */
	private String prodCatCd;

	/** 채널 */
	private String channelCd;

	/** 수수료유형 */
	private String commTypeCd;

	/** 차년도 */
	private String yearSeq;

	/** 수수료율 */
	private String commRate;

	/** 적용시작일 */
	private String applyStartDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 상품분류을(를) 반환한다.
	 * @return prodCatCd
	 */
	public String getProdCatCd() {
		return prodCatCd;
	}

	/**
	 * 상품분류을(를) 설정한다.
	 * @param prodCatCd
	 */
	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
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
	 * 수수료유형을(를) 반환한다.
	 * @return commTypeCd
	 */
	public String getCommTypeCd() {
		return commTypeCd;
	}

	/**
	 * 수수료유형을(를) 설정한다.
	 * @param commTypeCd
	 */
	public void setCommTypeCd(String commTypeCd) {
		this.commTypeCd = commTypeCd;
	}

	/**
	 * 차년도을(를) 반환한다.
	 * @return yearSeq
	 */
	public String getYearSeq() {
		return yearSeq;
	}

	/**
	 * 차년도을(를) 설정한다.
	 * @param yearSeq
	 */
	public void setYearSeq(String yearSeq) {
		this.yearSeq = yearSeq;
	}

	/**
	 * 수수료율을(를) 반환한다.
	 * @return commRate
	 */
	public String getCommRate() {
		return commRate;
	}

	/**
	 * 수수료율을(를) 설정한다.
	 * @param commRate
	 */
	public void setCommRate(String commRate) {
		this.commRate = commRate;
	}

	/**
	 * 적용시작일을(를) 반환한다.
	 * @return applyStartDt
	 */
	public String getApplyStartDt() {
		return applyStartDt;
	}

	/**
	 * 적용시작일을(를) 설정한다.
	 * @param applyStartDt
	 */
	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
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
