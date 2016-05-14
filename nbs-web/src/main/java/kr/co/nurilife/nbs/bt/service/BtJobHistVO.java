package kr.co.nurilife.nbs.bt.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : BtJobHistVO.java
 * @Description : 배치이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     황보람         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BtJobHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 244545668697996824L;

	/** 작업ID */
	private String jobId;

	/** 실행순번 */
	private String execSeq;

	/** 시작일시 */
	private String startDt;

	/** 종료일시 */
	private String endDt;

	/** 결과상태 */
	private String statCd;

	/** 처리건수 */
	private String procCnt;

	/** 오류건수 */
	private String errCnt;

	/** 오류메시지 */
	private String errMsg;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 작업ID을(를) 반환한다.
	 * @return jobId
	 */
	public String getJobId() {
		return jobId;
	}

	/**
	 * 작업ID을(를) 설정한다.
	 * @param jobId
	 */
	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	/**
	 * 실행순번을(를) 반환한다.
	 * @return execSeq
	 */
	public String getExecSeq() {
		return execSeq;
	}

	/**
	 * 실행순번을(를) 설정한다.
	 * @param execSeq
	 */
	public void setExecSeq(String execSeq) {
		this.execSeq = execSeq;
	}

	/**
	 * 시작일시을(를) 반환한다.
	 * @return startDt
	 */
	public String getStartDt() {
		return startDt;
	}

	/**
	 * 시작일시을(를) 설정한다.
	 * @param startDt
	 */
	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	/**
	 * 종료일시을(를) 반환한다.
	 * @return endDt
	 */
	public String getEndDt() {
		return endDt;
	}

	/**
	 * 종료일시을(를) 설정한다.
	 * @param endDt
	 */
	public void setEndDt(String endDt) {
		this.endDt = endDt;
	}

	/**
	 * 결과상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 결과상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 처리건수을(를) 반환한다.
	 * @return procCnt
	 */
	public String getProcCnt() {
		return procCnt;
	}

	/**
	 * 처리건수을(를) 설정한다.
	 * @param procCnt
	 */
	public void setProcCnt(String procCnt) {
		this.procCnt = procCnt;
	}

	/**
	 * 오류건수을(를) 반환한다.
	 * @return errCnt
	 */
	public String getErrCnt() {
		return errCnt;
	}

	/**
	 * 오류건수을(를) 설정한다.
	 * @param errCnt
	 */
	public void setErrCnt(String errCnt) {
		this.errCnt = errCnt;
	}

	/**
	 * 오류메시지을(를) 반환한다.
	 * @return errMsg
	 */
	public String getErrMsg() {
		return errMsg;
	}

	/**
	 * 오류메시지을(를) 설정한다.
	 * @param errMsg
	 */
	public void setErrMsg(String errMsg) {
		this.errMsg = errMsg;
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
