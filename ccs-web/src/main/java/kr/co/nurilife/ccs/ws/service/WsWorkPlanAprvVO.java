package kr.co.nurilife.ccs.ws.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanAprvVO.java
 * @Description : 근무계획 결재 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     권혁진         최초생성
 * @ 2016.01.15     임재현         CSR-2016-0733 운영 오류 수정
 * @ 2016.09.17     강민호         CSR-2016-0386 성능 개선(인덱스 힌트 추가)
 * @ 2018.07.06     윤태식         CSR-2018-0052 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsWorkPlanAprvVO extends CmmDefaultVO {

	private static final long serialVersionUID = 431848088184113394L;

	/** 근무계획번호 */
	private String workPlanNo;

	/** 결재순번 */
	private String aprvSeq;

	/** 상담원명 */
	private String agentNm;

	/** 근무일자 */
	private String workDt;

	/** 결재단계 */
	private String aprvStepCd;

	/** 결재자 */
	private String aprvUserId;

	/** 결재자명 */
	private String aprvUserNm;

	/** 요청자 */
	private String reqUserId;

	/** 요청일자 */
	private String reqDt;

	/** 결재일시 */
	private String aprvDt;

	/** 결재상태 */
	private String aprvStatCd;

	/** 결재의견 */
	private String aprvOpinionCn;

	/** 대결여부 */
	private String deputyYn;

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

	public String getAprvSeq() {
		return aprvSeq;
	}

	public void setAprvSeq(String aprvSeq) {
		this.aprvSeq = aprvSeq;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getWorkDt() {
		return workDt;
	}

	public void setWorkDt(String workDt) {
		this.workDt = workDt;
	}

	public String getAprvStepCd() {
		return aprvStepCd;
	}

	public void setAprvStepCd(String aprvStepCd) {
		this.aprvStepCd = aprvStepCd;
	}

	public String getAprvUserId() {
		return aprvUserId;
	}

	public void setAprvUserId(String aprvUserId) {
		this.aprvUserId = aprvUserId;
	}

	public String getAprvUserNm() {
		return aprvUserNm;
	}

	public void setAprvUserNm(String aprvUserNm) {
		this.aprvUserNm = aprvUserNm;
	}

	public String getReqUserId() {
		return reqUserId;
	}

	public void setReqUserId(String reqUserId) {
		this.reqUserId = reqUserId;
	}

	public String getReqDt() {
		return reqDt;
	}

	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	public String getAprvDt() {
		return aprvDt;
	}

	public void setAprvDt(String aprvDt) {
		this.aprvDt = aprvDt;
	}

	public String getAprvStatCd() {
		return aprvStatCd;
	}

	public void setAprvStatCd(String aprvStatCd) {
		this.aprvStatCd = aprvStatCd;
	}

	public String getAprvOpinionCn() {
		return aprvOpinionCn;
	}

	public void setAprvOpinionCn(String aprvOpinionCn) {
		this.aprvOpinionCn = aprvOpinionCn;
	}

	public String getDeputyYn() {
		return deputyYn;
	}

	public void setDeputyYn(String deputyYn) {
		this.deputyYn = deputyYn;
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
