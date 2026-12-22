package kr.co.nurilife.sfa.ac.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcCustNoteVO.java
 * @Description : 고객메모 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     윤태식         최초생성
 * @ 2016.01.06     정수진         CSR-2016-0329 불필요 로그 정리
 * @ 2018.10.18     이정민         CSR-2018-0018 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcCustNoteVO extends CmmDefaultVO {

	private static final long serialVersionUID = 798235279269451115L;

	/** 메모번호 */
	private String noteNo;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 작성설계사 */
	private String agentCd;

	/** 작성일자 */
	private String noteDt;

	/** 메모유형 */
	private String noteTypeCd;

	/** 메모내용 */
	private String noteCn;

	/** 중요여부 */
	private String importantYn;

	/** 후속조치일자 */
	private String followUpDt;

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
	 * 메모번호을(를) 반환한다.
	 * @return noteNo
	 */
	public String getNoteNo() {
		return noteNo;
	}

	/**
	 * 메모번호을(를) 설정한다.
	 * @param noteNo
	 */
	public void setNoteNo(String noteNo) {
		this.noteNo = noteNo;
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
	 * 작성설계사을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 작성설계사을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 작성일자을(를) 반환한다.
	 * @return noteDt
	 */
	public String getNoteDt() {
		return noteDt;
	}

	/**
	 * 작성일자을(를) 설정한다.
	 * @param noteDt
	 */
	public void setNoteDt(String noteDt) {
		this.noteDt = noteDt;
	}

	/**
	 * 메모유형을(를) 반환한다.
	 * @return noteTypeCd
	 */
	public String getNoteTypeCd() {
		return noteTypeCd;
	}

	/**
	 * 메모유형을(를) 설정한다.
	 * @param noteTypeCd
	 */
	public void setNoteTypeCd(String noteTypeCd) {
		this.noteTypeCd = noteTypeCd;
	}

	/**
	 * 메모내용을(를) 반환한다.
	 * @return noteCn
	 */
	public String getNoteCn() {
		return noteCn;
	}

	/**
	 * 메모내용을(를) 설정한다.
	 * @param noteCn
	 */
	public void setNoteCn(String noteCn) {
		this.noteCn = noteCn;
	}

	/**
	 * 중요여부을(를) 반환한다.
	 * @return importantYn
	 */
	public String getImportantYn() {
		return importantYn;
	}

	/**
	 * 중요여부을(를) 설정한다.
	 * @param importantYn
	 */
	public void setImportantYn(String importantYn) {
		this.importantYn = importantYn;
	}

	/**
	 * 후속조치일자을(를) 반환한다.
	 * @return followUpDt
	 */
	public String getFollowUpDt() {
		return followUpDt;
	}

	/**
	 * 후속조치일자을(를) 설정한다.
	 * @param followUpDt
	 */
	public void setFollowUpDt(String followUpDt) {
		this.followUpDt = followUpDt;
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
