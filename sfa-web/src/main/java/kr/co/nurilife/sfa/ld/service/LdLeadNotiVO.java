package kr.co.nurilife.sfa.ld.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdLeadNotiVO.java
 * @Description : 가망고객 통지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     황보람         최초생성
 * @ 2021.01.05     장혜린         CSR-2021-0477 정렬순서 변경
 * @ 2021.05.24     박지영         CSR-2021-0863 운영 오류 수정
 * @ 2022.09.09     신미경         CSR-2022-0878 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdLeadNotiVO extends CmmDefaultVO {

	private static final long serialVersionUID = 444068918770694743L;

	/** 가망고객번호 */
	private String leadNo;

	/** 통지순번 */
	private String notiSeq;

	/** 가망고객명 */
	private String leadNm;

	/** 예상보험료금액 */
	private String expectPremAmt;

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
	 * 가망고객번호을(를) 반환한다.
	 * @return leadNo
	 */
	public String getLeadNo() {
		return leadNo;
	}

	/**
	 * 가망고객번호을(를) 설정한다.
	 * @param leadNo
	 */
	public void setLeadNo(String leadNo) {
		this.leadNo = leadNo;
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
	 * 가망고객명을(를) 반환한다.
	 * @return leadNm
	 */
	public String getLeadNm() {
		return leadNm;
	}

	/**
	 * 가망고객명을(를) 설정한다.
	 * @param leadNm
	 */
	public void setLeadNm(String leadNm) {
		this.leadNm = leadNm;
	}

	/**
	 * 예상보험료금액을(를) 반환한다.
	 * @return expectPremAmt
	 */
	public String getExpectPremAmt() {
		return expectPremAmt;
	}

	/**
	 * 예상보험료금액을(를) 설정한다.
	 * @param expectPremAmt
	 */
	public void setExpectPremAmt(String expectPremAmt) {
		this.expectPremAmt = expectPremAmt;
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
