package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwJudgeHistVO.java
 * @Description : 심사이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     이정민         최초생성
 * @ 2019.10.17     윤태식         CSR-2019-0171 페이징 오류 수정
 * @ 2022.02.09     윤태식         CSR-2022-0333 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwJudgeHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 531498739418724233L;

	/** 청약번호 */
	private String contNo;

	/** 심사순번 */
	private String judgeSeq;

	/** 심사결과 */
	private String resultCd;

	/** 심사등급 */
	private String gradeCd;

	/** 할증률 */
	private String extraRate;

	/** 심사사유 */
	private String reasonCn;

	/** 자동심사여부 */
	private String autoJudgeYn;

	/** 심사자 */
	private String judgeUserId;

	/** 심사일시 */
	private String judgeDt;

	/** 룰버전 */
	private String ruleVer;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getJudgeSeq() {
		return judgeSeq;
	}

	public void setJudgeSeq(String judgeSeq) {
		this.judgeSeq = judgeSeq;
	}

	public String getResultCd() {
		return resultCd;
	}

	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
	}

	public String getGradeCd() {
		return gradeCd;
	}

	public void setGradeCd(String gradeCd) {
		this.gradeCd = gradeCd;
	}

	public String getExtraRate() {
		return extraRate;
	}

	public void setExtraRate(String extraRate) {
		this.extraRate = extraRate;
	}

	public String getReasonCn() {
		return reasonCn;
	}

	public void setReasonCn(String reasonCn) {
		this.reasonCn = reasonCn;
	}

	public String getAutoJudgeYn() {
		return autoJudgeYn;
	}

	public void setAutoJudgeYn(String autoJudgeYn) {
		this.autoJudgeYn = autoJudgeYn;
	}

	public String getJudgeUserId() {
		return judgeUserId;
	}

	public void setJudgeUserId(String judgeUserId) {
		this.judgeUserId = judgeUserId;
	}

	public String getJudgeDt() {
		return judgeDt;
	}

	public void setJudgeDt(String judgeDt) {
		this.judgeDt = judgeDt;
	}

	public String getRuleVer() {
		return ruleVer;
	}

	public void setRuleVer(String ruleVer) {
		this.ruleVer = ruleVer;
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
