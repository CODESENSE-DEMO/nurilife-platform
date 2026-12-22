package kr.co.nurilife.sfa.ac.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcVisitVO.java
 * @Description : 방문활동 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     서준호         최초생성
 * @ 2017.04.15     윤태식         CSR-2017-0214 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcVisitVO extends CmmDefaultVO {

	private static final long serialVersionUID = 886694057696600510L;

	/** 방문번호 */
	private String visitNo;

	/** 설계사코드 */
	private String agentCd;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 방문일자 */
	private String visitDt;

	/** 방문시각 */
	private String visitTm;

	/** 방문목적 */
	private String visitPurposeCd;

	/** 방문장소명 */
	private String placeNm;

	/** 소요시간분 */
	private String durationMi;

	/** 차회방문일자 */
	private String nextVisitDt;

	/** 활동결과 */
	private String resultCd;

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
	 * 방문번호을(를) 반환한다.
	 * @return visitNo
	 */
	public String getVisitNo() {
		return visitNo;
	}

	/**
	 * 방문번호을(를) 설정한다.
	 * @param visitNo
	 */
	public void setVisitNo(String visitNo) {
		this.visitNo = visitNo;
	}

	/**
	 * 설계사코드을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 설계사코드을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 고객번호을(를) 반환한다.
	 * @return custNo
	 */
	public String getCustNo() {
		return custNo;
	}

	/**
	 * 고객번호을(를) 설정한다.
	 * @param custNo
	 */
	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	/**
	 * 고객명을(를) 반환한다.
	 * @return custNm
	 */
	public String getCustNm() {
		return custNm;
	}

	/**
	 * 고객명을(를) 설정한다.
	 * @param custNm
	 */
	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	/**
	 * 방문일자을(를) 반환한다.
	 * @return visitDt
	 */
	public String getVisitDt() {
		return visitDt;
	}

	/**
	 * 방문일자을(를) 설정한다.
	 * @param visitDt
	 */
	public void setVisitDt(String visitDt) {
		this.visitDt = visitDt;
	}

	/**
	 * 방문시각을(를) 반환한다.
	 * @return visitTm
	 */
	public String getVisitTm() {
		return visitTm;
	}

	/**
	 * 방문시각을(를) 설정한다.
	 * @param visitTm
	 */
	public void setVisitTm(String visitTm) {
		this.visitTm = visitTm;
	}

	/**
	 * 방문목적을(를) 반환한다.
	 * @return visitPurposeCd
	 */
	public String getVisitPurposeCd() {
		return visitPurposeCd;
	}

	/**
	 * 방문목적을(를) 설정한다.
	 * @param visitPurposeCd
	 */
	public void setVisitPurposeCd(String visitPurposeCd) {
		this.visitPurposeCd = visitPurposeCd;
	}

	/**
	 * 방문장소명을(를) 반환한다.
	 * @return placeNm
	 */
	public String getPlaceNm() {
		return placeNm;
	}

	/**
	 * 방문장소명을(를) 설정한다.
	 * @param placeNm
	 */
	public void setPlaceNm(String placeNm) {
		this.placeNm = placeNm;
	}

	/**
	 * 소요시간분을(를) 반환한다.
	 * @return durationMi
	 */
	public String getDurationMi() {
		return durationMi;
	}

	/**
	 * 소요시간분을(를) 설정한다.
	 * @param durationMi
	 */
	public void setDurationMi(String durationMi) {
		this.durationMi = durationMi;
	}

	/**
	 * 차회방문일자을(를) 반환한다.
	 * @return nextVisitDt
	 */
	public String getNextVisitDt() {
		return nextVisitDt;
	}

	/**
	 * 차회방문일자을(를) 설정한다.
	 * @param nextVisitDt
	 */
	public void setNextVisitDt(String nextVisitDt) {
		this.nextVisitDt = nextVisitDt;
	}

	/**
	 * 활동결과을(를) 반환한다.
	 * @return resultCd
	 */
	public String getResultCd() {
		return resultCd;
	}

	/**
	 * 활동결과을(를) 설정한다.
	 * @param resultCd
	 */
	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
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
