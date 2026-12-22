package kr.co.nurilife.ccs.ws.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanVO.java
 * @Description : 근무계획 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     김성훈         최초생성
 * @ 2015.02.16     박지영         CSR-2015-0300 예외처리 보완
 * @ 2020.05.28     장혜린         CSR-2020-0507 컬럼 추가에 따른 수정
 * @ 2024.05.24     장혜린         CSR-2024-0092 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsWorkPlanVO extends CmmDefaultVO {

	private static final long serialVersionUID = 701166137968772029L;

	/** 근무계획번호 */
	private String workPlanNo;

	/** 근무일자 */
	private String workDt;

	/** 상담원ID */
	private String agentId;

	/** 상담원명 */
	private String agentNm;

	/** 상담팀 */
	private String teamCd;

	/** 근무조 */
	private String shiftCd;

	/** 시작시각 */
	private String startTm;

	/** 종료시각 */
	private String endTm;

	/** 휴게시간분 */
	private String breakMi;

	/** 연장근무여부 */
	private String overtimeYn;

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

	public String getWorkPlanNo() {
		return workPlanNo;
	}

	public void setWorkPlanNo(String workPlanNo) {
		this.workPlanNo = workPlanNo;
	}

	public String getWorkDt() {
		return workDt;
	}

	public void setWorkDt(String workDt) {
		this.workDt = workDt;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getTeamCd() {
		return teamCd;
	}

	public void setTeamCd(String teamCd) {
		this.teamCd = teamCd;
	}

	public String getShiftCd() {
		return shiftCd;
	}

	public void setShiftCd(String shiftCd) {
		this.shiftCd = shiftCd;
	}

	public String getStartTm() {
		return startTm;
	}

	public void setStartTm(String startTm) {
		this.startTm = startTm;
	}

	public String getEndTm() {
		return endTm;
	}

	public void setEndTm(String endTm) {
		this.endTm = endTm;
	}

	public String getBreakMi() {
		return breakMi;
	}

	public void setBreakMi(String breakMi) {
		this.breakMi = breakMi;
	}

	public String getOvertimeYn() {
		return overtimeYn;
	}

	public void setOvertimeYn(String overtimeYn) {
		this.overtimeYn = overtimeYn;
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
