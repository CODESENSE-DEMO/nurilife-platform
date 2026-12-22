package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactAgentVO.java
 * @Description : 설계사실적팩트 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     박지영         최초생성
 * @ 2018.01.08     강민호         CSR-2018-0627 컬럼 추가에 따른 수정
 * @ 2018.12.22     임재현         CSR-2018-0056 정렬순서 변경
 * @ 2024.02.22     김성훈         CSR-2024-0096 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactAgentVO extends CmmDefaultVO {

	private static final long serialVersionUID = 418564183538669604L;

	/** 팩트번호 */
	private String factAgentNo;

	/** 기준일자 */
	private String baseDt;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 조직키 */
	private String orgKey;

	/** 신계약건수 */
	private String newContCnt;

	/** 월초보험료금액 */
	private String premAmt;

	/** 수수료금액 */
	private String commAmt;

	/** 유지율 */
	private String persistRate;

	/** 가동여부 */
	private String activeYn;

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
	 * 팩트번호을(를) 반환한다.
	 * @return factAgentNo
	 */
	public String getFactAgentNo() {
		return factAgentNo;
	}

	/**
	 * 팩트번호을(를) 설정한다.
	 * @param factAgentNo
	 */
	public void setFactAgentNo(String factAgentNo) {
		this.factAgentNo = factAgentNo;
	}

	/**
	 * 기준일자을(를) 반환한다.
	 * @return baseDt
	 */
	public String getBaseDt() {
		return baseDt;
	}

	/**
	 * 기준일자을(를) 설정한다.
	 * @param baseDt
	 */
	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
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
	 * 조직키을(를) 반환한다.
	 * @return orgKey
	 */
	public String getOrgKey() {
		return orgKey;
	}

	/**
	 * 조직키을(를) 설정한다.
	 * @param orgKey
	 */
	public void setOrgKey(String orgKey) {
		this.orgKey = orgKey;
	}

	/**
	 * 신계약건수을(를) 반환한다.
	 * @return newContCnt
	 */
	public String getNewContCnt() {
		return newContCnt;
	}

	/**
	 * 신계약건수을(를) 설정한다.
	 * @param newContCnt
	 */
	public void setNewContCnt(String newContCnt) {
		this.newContCnt = newContCnt;
	}

	/**
	 * 월초보험료금액을(를) 반환한다.
	 * @return premAmt
	 */
	public String getPremAmt() {
		return premAmt;
	}

	/**
	 * 월초보험료금액을(를) 설정한다.
	 * @param premAmt
	 */
	public void setPremAmt(String premAmt) {
		this.premAmt = premAmt;
	}

	/**
	 * 수수료금액을(를) 반환한다.
	 * @return commAmt
	 */
	public String getCommAmt() {
		return commAmt;
	}

	/**
	 * 수수료금액을(를) 설정한다.
	 * @param commAmt
	 */
	public void setCommAmt(String commAmt) {
		this.commAmt = commAmt;
	}

	/**
	 * 유지율을(를) 반환한다.
	 * @return persistRate
	 */
	public String getPersistRate() {
		return persistRate;
	}

	/**
	 * 유지율을(를) 설정한다.
	 * @param persistRate
	 */
	public void setPersistRate(String persistRate) {
		this.persistRate = persistRate;
	}

	/**
	 * 가동여부을(를) 반환한다.
	 * @return activeYn
	 */
	public String getActiveYn() {
		return activeYn;
	}

	/**
	 * 가동여부을(를) 설정한다.
	 * @param activeYn
	 */
	public void setActiveYn(String activeYn) {
		this.activeYn = activeYn;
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
