package kr.co.nurilife.sfa.rm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmRecruitAprvVO.java
 * @Description : 위촉 결재 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     장혜린         최초생성
 * @ 2023.08.12     오지은         CSR-2023-0822 권한 체크 추가
 * @ 2024.03.02     임재현         CSR-2024-0241 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmRecruitAprvVO extends CmmDefaultVO {

	private static final long serialVersionUID = 912775492601000273L;

	/** 위촉번호 */
	private String recruitNo;

	/** 결재순번 */
	private String aprvSeq;

	/** 설계사명 */
	private String agentNm;

	/** 정착지원금액 */
	private String settleAmt;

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

	/**
	 * 위촉번호을(를) 반환한다.
	 * @return recruitNo
	 */
	public String getRecruitNo() {
		return recruitNo;
	}

	/**
	 * 위촉번호을(를) 설정한다.
	 * @param recruitNo
	 */
	public void setRecruitNo(String recruitNo) {
		this.recruitNo = recruitNo;
	}

	/**
	 * 결재순번을(를) 반환한다.
	 * @return aprvSeq
	 */
	public String getAprvSeq() {
		return aprvSeq;
	}

	/**
	 * 결재순번을(를) 설정한다.
	 * @param aprvSeq
	 */
	public void setAprvSeq(String aprvSeq) {
		this.aprvSeq = aprvSeq;
	}

	/**
	 * 설계사명을(를) 반환한다.
	 * @return agentNm
	 */
	public String getAgentNm() {
		return agentNm;
	}

	/**
	 * 설계사명을(를) 설정한다.
	 * @param agentNm
	 */
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	/**
	 * 정착지원금액을(를) 반환한다.
	 * @return settleAmt
	 */
	public String getSettleAmt() {
		return settleAmt;
	}

	/**
	 * 정착지원금액을(를) 설정한다.
	 * @param settleAmt
	 */
	public void setSettleAmt(String settleAmt) {
		this.settleAmt = settleAmt;
	}

	/**
	 * 결재단계을(를) 반환한다.
	 * @return aprvStepCd
	 */
	public String getAprvStepCd() {
		return aprvStepCd;
	}

	/**
	 * 결재단계을(를) 설정한다.
	 * @param aprvStepCd
	 */
	public void setAprvStepCd(String aprvStepCd) {
		this.aprvStepCd = aprvStepCd;
	}

	/**
	 * 결재자을(를) 반환한다.
	 * @return aprvUserId
	 */
	public String getAprvUserId() {
		return aprvUserId;
	}

	/**
	 * 결재자을(를) 설정한다.
	 * @param aprvUserId
	 */
	public void setAprvUserId(String aprvUserId) {
		this.aprvUserId = aprvUserId;
	}

	/**
	 * 결재자명을(를) 반환한다.
	 * @return aprvUserNm
	 */
	public String getAprvUserNm() {
		return aprvUserNm;
	}

	/**
	 * 결재자명을(를) 설정한다.
	 * @param aprvUserNm
	 */
	public void setAprvUserNm(String aprvUserNm) {
		this.aprvUserNm = aprvUserNm;
	}

	/**
	 * 요청자을(를) 반환한다.
	 * @return reqUserId
	 */
	public String getReqUserId() {
		return reqUserId;
	}

	/**
	 * 요청자을(를) 설정한다.
	 * @param reqUserId
	 */
	public void setReqUserId(String reqUserId) {
		this.reqUserId = reqUserId;
	}

	/**
	 * 요청일자을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 요청일자을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 결재일시을(를) 반환한다.
	 * @return aprvDt
	 */
	public String getAprvDt() {
		return aprvDt;
	}

	/**
	 * 결재일시을(를) 설정한다.
	 * @param aprvDt
	 */
	public void setAprvDt(String aprvDt) {
		this.aprvDt = aprvDt;
	}

	/**
	 * 결재상태을(를) 반환한다.
	 * @return aprvStatCd
	 */
	public String getAprvStatCd() {
		return aprvStatCd;
	}

	/**
	 * 결재상태을(를) 설정한다.
	 * @param aprvStatCd
	 */
	public void setAprvStatCd(String aprvStatCd) {
		this.aprvStatCd = aprvStatCd;
	}

	/**
	 * 결재의견을(를) 반환한다.
	 * @return aprvOpinionCn
	 */
	public String getAprvOpinionCn() {
		return aprvOpinionCn;
	}

	/**
	 * 결재의견을(를) 설정한다.
	 * @param aprvOpinionCn
	 */
	public void setAprvOpinionCn(String aprvOpinionCn) {
		this.aprvOpinionCn = aprvOpinionCn;
	}

	/**
	 * 대결여부을(를) 반환한다.
	 * @return deputyYn
	 */
	public String getDeputyYn() {
		return deputyYn;
	}

	/**
	 * 대결여부을(를) 설정한다.
	 * @param deputyYn
	 */
	public void setDeputyYn(String deputyYn) {
		this.deputyYn = deputyYn;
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
