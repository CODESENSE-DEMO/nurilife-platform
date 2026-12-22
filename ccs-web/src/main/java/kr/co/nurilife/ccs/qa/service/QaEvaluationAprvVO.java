package kr.co.nurilife.ccs.qa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationAprvVO.java
 * @Description : 상담품질평가 결재 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     황보람         최초생성
 * @ 2016.10.11     강민호         CSR-2016-0886 예외처리 보완
 * @ 2023.12.13     한승우         CSR-2023-0445 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaEvaluationAprvVO extends CmmDefaultVO {

	private static final long serialVersionUID = 549927010599091505L;

	/** 평가번호 */
	private String evalNo;

	/** 결재순번 */
	private String aprvSeq;

	/** 상담원명 */
	private String agentNm;

	/** 평가일자 */
	private String evalDt;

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

	public String getEvalNo() {
		return evalNo;
	}

	public void setEvalNo(String evalNo) {
		this.evalNo = evalNo;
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

	public String getEvalDt() {
		return evalDt;
	}

	public void setEvalDt(String evalDt) {
		this.evalDt = evalDt;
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
