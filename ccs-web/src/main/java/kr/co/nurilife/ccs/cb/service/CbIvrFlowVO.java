package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowVO.java
 * @Description : ARS시나리오 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     윤태식         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbIvrFlowVO extends CmmDefaultVO {

	private static final long serialVersionUID = 108677866466366287L;

	/** 시나리오번호 */
	private String ivrFlowNo;

	/** 시나리오명 */
	private String ivrFlowNm;

	/** 버전 */
	private String versionNo;

	/** 적용시작일자 */
	private String applyStartDt;

	/** 적용종료일자 */
	private String applyEndDt;

	/** 노드수 */
	private String nodeCnt;

	/** 제한시간초 */
	private String timeoutSec;

	/** 최대재시도횟수 */
	private String maxRetryCnt;

	/** 휴일적용여부 */
	private String holidayYn;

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

	public String getIvrFlowNo() {
		return ivrFlowNo;
	}

	public void setIvrFlowNo(String ivrFlowNo) {
		this.ivrFlowNo = ivrFlowNo;
	}

	public String getIvrFlowNm() {
		return ivrFlowNm;
	}

	public void setIvrFlowNm(String ivrFlowNm) {
		this.ivrFlowNm = ivrFlowNm;
	}

	public String getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}

	public String getApplyStartDt() {
		return applyStartDt;
	}

	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
	}

	public String getApplyEndDt() {
		return applyEndDt;
	}

	public void setApplyEndDt(String applyEndDt) {
		this.applyEndDt = applyEndDt;
	}

	public String getNodeCnt() {
		return nodeCnt;
	}

	public void setNodeCnt(String nodeCnt) {
		this.nodeCnt = nodeCnt;
	}

	public String getTimeoutSec() {
		return timeoutSec;
	}

	public void setTimeoutSec(String timeoutSec) {
		this.timeoutSec = timeoutSec;
	}

	public String getMaxRetryCnt() {
		return maxRetryCnt;
	}

	public void setMaxRetryCnt(String maxRetryCnt) {
		this.maxRetryCnt = maxRetryCnt;
	}

	public String getHolidayYn() {
		return holidayYn;
	}

	public void setHolidayYn(String holidayYn) {
		this.holidayYn = holidayYn;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
	}

	public String getRegId() {
		return regId;
	}

	public void setRegId(String regId) {
		this.regId = regId;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getUpdId() {
		return updId;
	}

	public void setUpdId(String updId) {
		this.updId = updId;
	}

	public String getUpdDt() {
		return updDt;
	}

	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
