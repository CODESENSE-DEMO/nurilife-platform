package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetDaySumVO.java
 * @Description : 영업목표 일집계 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     최동욱         최초생성
 * @ 2019.03.24     황보람         CSR-2019-0771 화면 항목 변경
 * @ 2020.04.09     장혜린         CSR-2020-0348 불필요 로그 정리
 * @ 2021.08.11     서준호         CSR-2021-0786 금감원 지적사항 반영
 * @ 2023.10.01     서준호         CSR-2023-0594 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfTargetDaySumVO extends CmmDefaultVO {

	private static final long serialVersionUID = 582454776229842655L;

	/** 집계일자 */
	private String sumDt;

	/** 집계조직 */
	private String sumOrgCd;

	/** 목표유형 */
	private String targetTypeCd;

	/** 신규건수 */
	private String newCnt;

	/** 완료건수 */
	private String doneCnt;

	/** 취소건수 */
	private String cancelCnt;

	/** 합계건수 */
	private String sumCnt;

	/** 합계금액 */
	private String sumAmt;

	/** 전일건수 */
	private String befDayCnt;

	/** 전일금액 */
	private String befDayAmt;

	/** 월누계건수 */
	private String monAccumCnt;

	/** 월누계금액 */
	private String monAccumAmt;

	/** 작업실행번호 */
	private String jobRunNo;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 집계일자을(를) 반환한다.
	 * @return sumDt
	 */
	public String getSumDt() {
		return sumDt;
	}

	/**
	 * 집계일자을(를) 설정한다.
	 * @param sumDt
	 */
	public void setSumDt(String sumDt) {
		this.sumDt = sumDt;
	}

	/**
	 * 집계조직을(를) 반환한다.
	 * @return sumOrgCd
	 */
	public String getSumOrgCd() {
		return sumOrgCd;
	}

	/**
	 * 집계조직을(를) 설정한다.
	 * @param sumOrgCd
	 */
	public void setSumOrgCd(String sumOrgCd) {
		this.sumOrgCd = sumOrgCd;
	}

	/**
	 * 목표유형을(를) 반환한다.
	 * @return targetTypeCd
	 */
	public String getTargetTypeCd() {
		return targetTypeCd;
	}

	/**
	 * 목표유형을(를) 설정한다.
	 * @param targetTypeCd
	 */
	public void setTargetTypeCd(String targetTypeCd) {
		this.targetTypeCd = targetTypeCd;
	}

	/**
	 * 신규건수을(를) 반환한다.
	 * @return newCnt
	 */
	public String getNewCnt() {
		return newCnt;
	}

	/**
	 * 신규건수을(를) 설정한다.
	 * @param newCnt
	 */
	public void setNewCnt(String newCnt) {
		this.newCnt = newCnt;
	}

	/**
	 * 완료건수을(를) 반환한다.
	 * @return doneCnt
	 */
	public String getDoneCnt() {
		return doneCnt;
	}

	/**
	 * 완료건수을(를) 설정한다.
	 * @param doneCnt
	 */
	public void setDoneCnt(String doneCnt) {
		this.doneCnt = doneCnt;
	}

	/**
	 * 취소건수을(를) 반환한다.
	 * @return cancelCnt
	 */
	public String getCancelCnt() {
		return cancelCnt;
	}

	/**
	 * 취소건수을(를) 설정한다.
	 * @param cancelCnt
	 */
	public void setCancelCnt(String cancelCnt) {
		this.cancelCnt = cancelCnt;
	}

	/**
	 * 합계건수을(를) 반환한다.
	 * @return sumCnt
	 */
	public String getSumCnt() {
		return sumCnt;
	}

	/**
	 * 합계건수을(를) 설정한다.
	 * @param sumCnt
	 */
	public void setSumCnt(String sumCnt) {
		this.sumCnt = sumCnt;
	}

	/**
	 * 합계금액을(를) 반환한다.
	 * @return sumAmt
	 */
	public String getSumAmt() {
		return sumAmt;
	}

	/**
	 * 합계금액을(를) 설정한다.
	 * @param sumAmt
	 */
	public void setSumAmt(String sumAmt) {
		this.sumAmt = sumAmt;
	}

	/**
	 * 전일건수을(를) 반환한다.
	 * @return befDayCnt
	 */
	public String getBefDayCnt() {
		return befDayCnt;
	}

	/**
	 * 전일건수을(를) 설정한다.
	 * @param befDayCnt
	 */
	public void setBefDayCnt(String befDayCnt) {
		this.befDayCnt = befDayCnt;
	}

	/**
	 * 전일금액을(를) 반환한다.
	 * @return befDayAmt
	 */
	public String getBefDayAmt() {
		return befDayAmt;
	}

	/**
	 * 전일금액을(를) 설정한다.
	 * @param befDayAmt
	 */
	public void setBefDayAmt(String befDayAmt) {
		this.befDayAmt = befDayAmt;
	}

	/**
	 * 월누계건수을(를) 반환한다.
	 * @return monAccumCnt
	 */
	public String getMonAccumCnt() {
		return monAccumCnt;
	}

	/**
	 * 월누계건수을(를) 설정한다.
	 * @param monAccumCnt
	 */
	public void setMonAccumCnt(String monAccumCnt) {
		this.monAccumCnt = monAccumCnt;
	}

	/**
	 * 월누계금액을(를) 반환한다.
	 * @return monAccumAmt
	 */
	public String getMonAccumAmt() {
		return monAccumAmt;
	}

	/**
	 * 월누계금액을(를) 설정한다.
	 * @param monAccumAmt
	 */
	public void setMonAccumAmt(String monAccumAmt) {
		this.monAccumAmt = monAccumAmt;
	}

	/**
	 * 작업실행번호을(를) 반환한다.
	 * @return jobRunNo
	 */
	public String getJobRunNo() {
		return jobRunNo;
	}

	/**
	 * 작업실행번호을(를) 설정한다.
	 * @param jobRunNo
	 */
	public void setJobRunNo(String jobRunNo) {
		this.jobRunNo = jobRunNo;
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
