package kr.co.nurilife.dws.dq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityResultVO.java
 * @Description : 품질점검결과 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     장혜린         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DqQualityResultVO extends CmmDefaultVO {

	private static final long serialVersionUID = 122545152698999916L;

	/** 점검번호 */
	private String dqResultNo;

	/** 규칙번호 */
	private String dqRuleNo;

	/** 점검명 */
	private String checkNm;

	/** 점검일자 */
	private String checkDt;

	/** 전체건수 */
	private String totalCnt;

	/** 오류건수 */
	private String errorCnt;

	/** 오류율 */
	private String errorRate;

	/** 소요초 */
	private String elapsedSec;

	/** 통과여부 */
	private String passYn;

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
	 * 점검번호을(를) 반환한다.
	 * @return dqResultNo
	 */
	public String getDqResultNo() {
		return dqResultNo;
	}

	/**
	 * 점검번호을(를) 설정한다.
	 * @param dqResultNo
	 */
	public void setDqResultNo(String dqResultNo) {
		this.dqResultNo = dqResultNo;
	}

	/**
	 * 규칙번호을(를) 반환한다.
	 * @return dqRuleNo
	 */
	public String getDqRuleNo() {
		return dqRuleNo;
	}

	/**
	 * 규칙번호을(를) 설정한다.
	 * @param dqRuleNo
	 */
	public void setDqRuleNo(String dqRuleNo) {
		this.dqRuleNo = dqRuleNo;
	}

	/**
	 * 점검명을(를) 반환한다.
	 * @return checkNm
	 */
	public String getCheckNm() {
		return checkNm;
	}

	/**
	 * 점검명을(를) 설정한다.
	 * @param checkNm
	 */
	public void setCheckNm(String checkNm) {
		this.checkNm = checkNm;
	}

	/**
	 * 점검일자을(를) 반환한다.
	 * @return checkDt
	 */
	public String getCheckDt() {
		return checkDt;
	}

	/**
	 * 점검일자을(를) 설정한다.
	 * @param checkDt
	 */
	public void setCheckDt(String checkDt) {
		this.checkDt = checkDt;
	}

	/**
	 * 전체건수을(를) 반환한다.
	 * @return totalCnt
	 */
	public String getTotalCnt() {
		return totalCnt;
	}

	/**
	 * 전체건수을(를) 설정한다.
	 * @param totalCnt
	 */
	public void setTotalCnt(String totalCnt) {
		this.totalCnt = totalCnt;
	}

	/**
	 * 오류건수을(를) 반환한다.
	 * @return errorCnt
	 */
	public String getErrorCnt() {
		return errorCnt;
	}

	/**
	 * 오류건수을(를) 설정한다.
	 * @param errorCnt
	 */
	public void setErrorCnt(String errorCnt) {
		this.errorCnt = errorCnt;
	}

	/**
	 * 오류율을(를) 반환한다.
	 * @return errorRate
	 */
	public String getErrorRate() {
		return errorRate;
	}

	/**
	 * 오류율을(를) 설정한다.
	 * @param errorRate
	 */
	public void setErrorRate(String errorRate) {
		this.errorRate = errorRate;
	}

	/**
	 * 소요초을(를) 반환한다.
	 * @return elapsedSec
	 */
	public String getElapsedSec() {
		return elapsedSec;
	}

	/**
	 * 소요초을(를) 설정한다.
	 * @param elapsedSec
	 */
	public void setElapsedSec(String elapsedSec) {
		this.elapsedSec = elapsedSec;
	}

	/**
	 * 통과여부을(를) 반환한다.
	 * @return passYn
	 */
	public String getPassYn() {
		return passYn;
	}

	/**
	 * 통과여부을(를) 설정한다.
	 * @param passYn
	 */
	public void setPassYn(String passYn) {
		this.passYn = passYn;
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
