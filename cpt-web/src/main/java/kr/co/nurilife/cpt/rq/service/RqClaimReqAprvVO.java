package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqClaimReqAprvVO.java
 * @Description : 보험금청구 결재 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     김성훈         최초생성
 * @ 2019.04.09     최동욱         CSR-2019-0362 개인정보 마스킹 적용
 * @ 2019.10.27     임재현         CSR-2019-0022 운영 오류 수정
 * @ 2021.02.08     오지은         CSR-2021-0717 불필요 로그 정리
 * @ 2022.06.02     신미경         CSR-2022-0103 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqClaimReqAprvVO extends CmmDefaultVO {

	private static final long serialVersionUID = 969004832839703596L;

	/** 청구번호 */
	private String claimReqNo;

	/** 결재순번 */
	private String aprvSeq;

	/** 피보험자명 */
	private String insuredNm;

	/** 청구금액 */
	private String claimAmt;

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
	 * 청구번호을(를) 반환한다.
	 * @return claimReqNo
	 */
	public String getClaimReqNo() {
		return claimReqNo;
	}

	/**
	 * 청구번호을(를) 설정한다.
	 * @param claimReqNo
	 */
	public void setClaimReqNo(String claimReqNo) {
		this.claimReqNo = claimReqNo;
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
	 * 피보험자명을(를) 반환한다.
	 * @return insuredNm
	 */
	public String getInsuredNm() {
		return insuredNm;
	}

	/**
	 * 피보험자명을(를) 설정한다.
	 * @param insuredNm
	 */
	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	/**
	 * 청구금액을(를) 반환한다.
	 * @return claimAmt
	 */
	public String getClaimAmt() {
		return claimAmt;
	}

	/**
	 * 청구금액을(를) 설정한다.
	 * @param claimAmt
	 */
	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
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
