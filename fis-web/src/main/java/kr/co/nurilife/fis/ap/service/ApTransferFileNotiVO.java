package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileNotiVO.java
 * @Description : 이체파일 통지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     서준호         최초생성
 * @ 2015.10.19     박지영         CSR-2015-0624 상품 개정 반영
 * @ 2022.05.12     박지영         CSR-2022-0886 컬럼 추가에 따른 수정
 * @ 2023.07.15     한승우         CSR-2023-0330 컬럼 추가에 따른 수정
 * @ 2024.12.07     조은비         CSR-2024-0073 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApTransferFileNotiVO extends CmmDefaultVO {

	private static final long serialVersionUID = 254230732896681357L;

	/** 이체번호 */
	private String transferNo;

	/** 통지순번 */
	private String notiSeq;

	/** 파일명 */
	private String fileNm;

	/** 총금액 */
	private String totAmt;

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

	public String getTransferNo() {
		return transferNo;
	}

	public void setTransferNo(String transferNo) {
		this.transferNo = transferNo;
	}

	public String getNotiSeq() {
		return notiSeq;
	}

	public void setNotiSeq(String notiSeq) {
		this.notiSeq = notiSeq;
	}

	public String getFileNm() {
		return fileNm;
	}

	public void setFileNm(String fileNm) {
		this.fileNm = fileNm;
	}

	public String getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(String totAmt) {
		this.totAmt = totAmt;
	}

	public String getNotiChannelCd() {
		return notiChannelCd;
	}

	public void setNotiChannelCd(String notiChannelCd) {
		this.notiChannelCd = notiChannelCd;
	}

	public String getNotiTypeCd() {
		return notiTypeCd;
	}

	public void setNotiTypeCd(String notiTypeCd) {
		this.notiTypeCd = notiTypeCd;
	}

	public String getRecvUserId() {
		return recvUserId;
	}

	public void setRecvUserId(String recvUserId) {
		this.recvUserId = recvUserId;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getRecvAddr() {
		return recvAddr;
	}

	public void setRecvAddr(String recvAddr) {
		this.recvAddr = recvAddr;
	}

	public String getNotiTitleNm() {
		return notiTitleNm;
	}

	public void setNotiTitleNm(String notiTitleNm) {
		this.notiTitleNm = notiTitleNm;
	}

	public String getNotiCn() {
		return notiCn;
	}

	public void setNotiCn(String notiCn) {
		this.notiCn = notiCn;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getReadYn() {
		return readYn;
	}

	public void setReadYn(String readYn) {
		this.readYn = readYn;
	}

	public String getSendResultCd() {
		return sendResultCd;
	}

	public void setSendResultCd(String sendResultCd) {
		this.sendResultCd = sendResultCd;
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
