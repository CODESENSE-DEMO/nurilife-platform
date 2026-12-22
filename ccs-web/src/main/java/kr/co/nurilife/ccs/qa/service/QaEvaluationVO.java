package kr.co.nurilife.ccs.qa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationVO.java
 * @Description : 상담품질평가 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     이정민         최초생성
 * @ 2017.02.27     신미경         CSR-2017-0608 성능 개선(인덱스 힌트 추가)
 * @ 2017.03.06     신미경         CSR-2017-0005 신규 상품 대응
 * @ 2022.05.15     박지영         CSR-2022-0219 조회조건 추가
 * @ 2024.10.16     임재현         CSR-2024-0573 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaEvaluationVO extends CmmDefaultVO {

	private static final long serialVersionUID = 465183189043586600L;

	/** 평가번호 */
	private String evalNo;

	/** 평가년월 */
	private String evalYm;

	/** 상담원ID */
	private String agentId;

	/** 상담원명 */
	private String agentNm;

	/** 콜번호 */
	private String callNo;

	/** 평가일자 */
	private String evalDt;

	/** 총점 */
	private String scoreTot;

	/** 스크립트점수 */
	private String scoreScript;

	/** 친절도점수 */
	private String scoreKind;

	/** 업무지식점수 */
	private String scoreSkill;

	/** 평가자ID */
	private String evaluatorId;

	/** 이의신청여부 */
	private String objectionYn;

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

	public String getEvalNo() {
		return evalNo;
	}

	public void setEvalNo(String evalNo) {
		this.evalNo = evalNo;
	}

	public String getEvalYm() {
		return evalYm;
	}

	public void setEvalYm(String evalYm) {
		this.evalYm = evalYm;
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

	public String getCallNo() {
		return callNo;
	}

	public void setCallNo(String callNo) {
		this.callNo = callNo;
	}

	public String getEvalDt() {
		return evalDt;
	}

	public void setEvalDt(String evalDt) {
		this.evalDt = evalDt;
	}

	public String getScoreTot() {
		return scoreTot;
	}

	public void setScoreTot(String scoreTot) {
		this.scoreTot = scoreTot;
	}

	public String getScoreScript() {
		return scoreScript;
	}

	public void setScoreScript(String scoreScript) {
		this.scoreScript = scoreScript;
	}

	public String getScoreKind() {
		return scoreKind;
	}

	public void setScoreKind(String scoreKind) {
		this.scoreKind = scoreKind;
	}

	public String getScoreSkill() {
		return scoreSkill;
	}

	public void setScoreSkill(String scoreSkill) {
		this.scoreSkill = scoreSkill;
	}

	public String getEvaluatorId() {
		return evaluatorId;
	}

	public void setEvaluatorId(String evaluatorId) {
		this.evaluatorId = evaluatorId;
	}

	public String getObjectionYn() {
		return objectionYn;
	}

	public void setObjectionYn(String objectionYn) {
		this.objectionYn = objectionYn;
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
