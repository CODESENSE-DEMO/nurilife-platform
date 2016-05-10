package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaRevivalVO.java
 * @Description : 부활 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.01     오지은         최초생성
 * @ 2022.02.26     오지은         CSR-2022-0334 검색조건 기본값 변경
 * @ 2024.10.04     오지은         CSR-2024-0523 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaRevivalVO extends CmmDefaultVO {

	private static final long serialVersionUID = 282960006371995554L;

	/** 증권번호 */
	private String contNo;

	/** 실효일 */
	private String lapseDt;

	/** 부활신청일 */
	private String reqDt;

	/** 미납회차 */
	private String unpaidCnt;

	/** 미납보험료 */
	private String unpaidPremium;

	/** 연체이자 */
	private String interestAmt;

	/** 부활심사결과 */
	private String uwResultCd;

	/** 부활일 */
	private String revivalDt;

	/** 처리상태 */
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
	 * 실효일을(를) 반환한다.
	 * @return lapseDt
	 */
	public String getLapseDt() {
		return lapseDt;
	}

	/**
	 * 실효일을(를) 설정한다.
	 * @param lapseDt
	 */
	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	/**
	 * 부활신청일을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 부활신청일을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 미납회차을(를) 반환한다.
	 * @return unpaidCnt
	 */
	public String getUnpaidCnt() {
		return unpaidCnt;
	}

	/**
	 * 미납회차을(를) 설정한다.
	 * @param unpaidCnt
	 */
	public void setUnpaidCnt(String unpaidCnt) {
		this.unpaidCnt = unpaidCnt;
	}

	/**
	 * 미납보험료을(를) 반환한다.
	 * @return unpaidPremium
	 */
	public String getUnpaidPremium() {
		return unpaidPremium;
	}

	/**
	 * 미납보험료을(를) 설정한다.
	 * @param unpaidPremium
	 */
	public void setUnpaidPremium(String unpaidPremium) {
		this.unpaidPremium = unpaidPremium;
	}

	/**
	 * 연체이자을(를) 반환한다.
	 * @return interestAmt
	 */
	public String getInterestAmt() {
		return interestAmt;
	}

	/**
	 * 연체이자을(를) 설정한다.
	 * @param interestAmt
	 */
	public void setInterestAmt(String interestAmt) {
		this.interestAmt = interestAmt;
	}

	/**
	 * 부활심사결과을(를) 반환한다.
	 * @return uwResultCd
	 */
	public String getUwResultCd() {
		return uwResultCd;
	}

	/**
	 * 부활심사결과을(를) 설정한다.
	 * @param uwResultCd
	 */
	public void setUwResultCd(String uwResultCd) {
		this.uwResultCd = uwResultCd;
	}

	/**
	 * 부활일을(를) 반환한다.
	 * @return revivalDt
	 */
	public String getRevivalDt() {
		return revivalDt;
	}

	/**
	 * 부활일을(를) 설정한다.
	 * @param revivalDt
	 */
	public void setRevivalDt(String revivalDt) {
		this.revivalDt = revivalDt;
	}

	/**
	 * 처리상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 처리상태을(를) 설정한다.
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
