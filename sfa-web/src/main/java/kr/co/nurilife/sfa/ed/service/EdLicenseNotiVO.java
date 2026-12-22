package kr.co.nurilife.sfa.ed.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdLicenseNotiVO.java
 * @Description : 판매자격 통지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     강민호         최초생성
 * @ 2017.09.21     권혁진         CSR-2017-0867 검색조건 기본값 변경
 * @ 2024.09.14     윤태식         CSR-2024-0392 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdLicenseNotiVO extends CmmDefaultVO {

	private static final long serialVersionUID = 382878524079461694L;

	/** 자격번호 */
	private String licenseNo;

	/** 통지순번 */
	private String notiSeq;

	/** 설계사명 */
	private String agentNm;

	/** 취득일자 */
	private String acquireDt;

	/** 통지채널 */
	private String notiChannelCd;

	/** 통지유형 */
	private String notiTypeCd;

	/** 수신자 */
	private String recvUserId;

	/** 수신자명 */
	private String recvNm;

	/** 수신주소 */
	private String recvAddr;

	/** 통지제목 */
	private String notiTitleNm;

	/** 통지내용 */
	private String notiCn;

	/** 발송일시 */
	private String sendDt;

	/** 확인여부 */
	private String readYn;

	/** 발송결과 */
	private String sendResultCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 자격번호을(를) 반환한다.
	 * @return licenseNo
	 */
	public String getLicenseNo() {
		return licenseNo;
	}

	/**
	 * 자격번호을(를) 설정한다.
	 * @param licenseNo
	 */
	public void setLicenseNo(String licenseNo) {
		this.licenseNo = licenseNo;
	}

	/**
	 * 통지순번을(를) 반환한다.
	 * @return notiSeq
	 */
	public String getNotiSeq() {
		return notiSeq;
	}

	/**
	 * 통지순번을(를) 설정한다.
	 * @param notiSeq
	 */
	public void setNotiSeq(String notiSeq) {
		this.notiSeq = notiSeq;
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
	 * 취득일자을(를) 반환한다.
	 * @return acquireDt
	 */
	public String getAcquireDt() {
		return acquireDt;
	}

	/**
	 * 취득일자을(를) 설정한다.
	 * @param acquireDt
	 */
	public void setAcquireDt(String acquireDt) {
		this.acquireDt = acquireDt;
	}

	/**
	 * 통지채널을(를) 반환한다.
	 * @return notiChannelCd
	 */
	public String getNotiChannelCd() {
		return notiChannelCd;
	}

	/**
	 * 통지채널을(를) 설정한다.
	 * @param notiChannelCd
	 */
	public void setNotiChannelCd(String notiChannelCd) {
		this.notiChannelCd = notiChannelCd;
	}

	/**
	 * 통지유형을(를) 반환한다.
	 * @return notiTypeCd
	 */
	public String getNotiTypeCd() {
		return notiTypeCd;
	}

	/**
	 * 통지유형을(를) 설정한다.
	 * @param notiTypeCd
	 */
	public void setNotiTypeCd(String notiTypeCd) {
		this.notiTypeCd = notiTypeCd;
	}

	/**
	 * 수신자을(를) 반환한다.
	 * @return recvUserId
	 */
	public String getRecvUserId() {
		return recvUserId;
	}

	/**
	 * 수신자을(를) 설정한다.
	 * @param recvUserId
	 */
	public void setRecvUserId(String recvUserId) {
		this.recvUserId = recvUserId;
	}

	/**
	 * 수신자명을(를) 반환한다.
	 * @return recvNm
	 */
	public String getRecvNm() {
		return recvNm;
	}

	/**
	 * 수신자명을(를) 설정한다.
	 * @param recvNm
	 */
	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	/**
	 * 수신주소을(를) 반환한다.
	 * @return recvAddr
	 */
	public String getRecvAddr() {
		return recvAddr;
	}

	/**
	 * 수신주소을(를) 설정한다.
	 * @param recvAddr
	 */
	public void setRecvAddr(String recvAddr) {
		this.recvAddr = recvAddr;
	}

	/**
	 * 통지제목을(를) 반환한다.
	 * @return notiTitleNm
	 */
	public String getNotiTitleNm() {
		return notiTitleNm;
	}

	/**
	 * 통지제목을(를) 설정한다.
	 * @param notiTitleNm
	 */
	public void setNotiTitleNm(String notiTitleNm) {
		this.notiTitleNm = notiTitleNm;
	}

	/**
	 * 통지내용을(를) 반환한다.
	 * @return notiCn
	 */
	public String getNotiCn() {
		return notiCn;
	}

	/**
	 * 통지내용을(를) 설정한다.
	 * @param notiCn
	 */
	public void setNotiCn(String notiCn) {
		this.notiCn = notiCn;
	}

	/**
	 * 발송일시을(를) 반환한다.
	 * @return sendDt
	 */
	public String getSendDt() {
		return sendDt;
	}

	/**
	 * 발송일시을(를) 설정한다.
	 * @param sendDt
	 */
	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	/**
	 * 확인여부을(를) 반환한다.
	 * @return readYn
	 */
	public String getReadYn() {
		return readYn;
	}

	/**
	 * 확인여부을(를) 설정한다.
	 * @param readYn
	 */
	public void setReadYn(String readYn) {
		this.readYn = readYn;
	}

	/**
	 * 발송결과을(를) 반환한다.
	 * @return sendResultCd
	 */
	public String getSendResultCd() {
		return sendResultCd;
	}

	/**
	 * 발송결과을(를) 설정한다.
	 * @param sendResultCd
	 */
	public void setSendResultCd(String sendResultCd) {
		this.sendResultCd = sendResultCd;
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
