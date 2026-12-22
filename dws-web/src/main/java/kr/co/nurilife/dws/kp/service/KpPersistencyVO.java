package kr.co.nurilife.dws.kp.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpPersistencyVO.java
 * @Description : 유지율지표 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     정수진         최초생성
 * @ 2023.06.23     서준호         CSR-2023-0370 차세대 전환 대응
 * @ 2024.10.24     최동욱         CSR-2024-0892 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class KpPersistencyVO extends CmmDefaultVO {

	private static final long serialVersionUID = 250877905981899722L;

	/** 산출번호 */
	private String persistNo;

	/** 산출명 */
	private String persistNm;

	/** 기준년월 */
	private String baseYm;

	/** 산출일자 */
	private String baseDt;

	/** 회차개월 */
	private String termMm;

	/** 대상건수 */
	private String startCnt;

	/** 유지건수 */
	private String keepCnt;

	/** 대상보험료금액 */
	private String startAmt;

	/** 유지보험료금액 */
	private String keepAmt;

	/** 유지율 */
	private String persistRate;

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
	 * 산출번호을(를) 반환한다.
	 * @return persistNo
	 */
	public String getPersistNo() {
		return persistNo;
	}

	/**
	 * 산출번호을(를) 설정한다.
	 * @param persistNo
	 */
	public void setPersistNo(String persistNo) {
		this.persistNo = persistNo;
	}

	/**
	 * 산출명을(를) 반환한다.
	 * @return persistNm
	 */
	public String getPersistNm() {
		return persistNm;
	}

	/**
	 * 산출명을(를) 설정한다.
	 * @param persistNm
	 */
	public void setPersistNm(String persistNm) {
		this.persistNm = persistNm;
	}

	/**
	 * 기준년월을(를) 반환한다.
	 * @return baseYm
	 */
	public String getBaseYm() {
		return baseYm;
	}

	/**
	 * 기준년월을(를) 설정한다.
	 * @param baseYm
	 */
	public void setBaseYm(String baseYm) {
		this.baseYm = baseYm;
	}

	/**
	 * 산출일자을(를) 반환한다.
	 * @return baseDt
	 */
	public String getBaseDt() {
		return baseDt;
	}

	/**
	 * 산출일자을(를) 설정한다.
	 * @param baseDt
	 */
	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
	}

	/**
	 * 회차개월을(를) 반환한다.
	 * @return termMm
	 */
	public String getTermMm() {
		return termMm;
	}

	/**
	 * 회차개월을(를) 설정한다.
	 * @param termMm
	 */
	public void setTermMm(String termMm) {
		this.termMm = termMm;
	}

	/**
	 * 대상건수을(를) 반환한다.
	 * @return startCnt
	 */
	public String getStartCnt() {
		return startCnt;
	}

	/**
	 * 대상건수을(를) 설정한다.
	 * @param startCnt
	 */
	public void setStartCnt(String startCnt) {
		this.startCnt = startCnt;
	}

	/**
	 * 유지건수을(를) 반환한다.
	 * @return keepCnt
	 */
	public String getKeepCnt() {
		return keepCnt;
	}

	/**
	 * 유지건수을(를) 설정한다.
	 * @param keepCnt
	 */
	public void setKeepCnt(String keepCnt) {
		this.keepCnt = keepCnt;
	}

	/**
	 * 대상보험료금액을(를) 반환한다.
	 * @return startAmt
	 */
	public String getStartAmt() {
		return startAmt;
	}

	/**
	 * 대상보험료금액을(를) 설정한다.
	 * @param startAmt
	 */
	public void setStartAmt(String startAmt) {
		this.startAmt = startAmt;
	}

	/**
	 * 유지보험료금액을(를) 반환한다.
	 * @return keepAmt
	 */
	public String getKeepAmt() {
		return keepAmt;
	}

	/**
	 * 유지보험료금액을(를) 설정한다.
	 * @param keepAmt
	 */
	public void setKeepAmt(String keepAmt) {
		this.keepAmt = keepAmt;
	}

	/**
	 * 유지율을(를) 반환한다.
	 * @return persistRate
	 */
	public String getPersistRate() {
		return persistRate;
	}

	/**
	 * 유지율을(를) 설정한다.
	 * @param persistRate
	 */
	public void setPersistRate(String persistRate) {
		this.persistRate = persistRate;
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
