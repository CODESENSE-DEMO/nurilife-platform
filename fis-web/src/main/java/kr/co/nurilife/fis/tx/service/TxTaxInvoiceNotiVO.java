package kr.co.nurilife.fis.tx.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceNotiVO.java
 * @Description : 세금계산서 통지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     강민호         최초생성
 * @ 2016.06.15     서준호         CSR-2016-0706 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxTaxInvoiceNotiVO extends CmmDefaultVO {

	private static final long serialVersionUID = 590257621468355025L;

	/** 계산서번호 */
	private String invoiceNo;

	/** 통지순번 */
	private String notiSeq;

	/** 매입자명 */
	private String buyerNm;

	/** 공급금액 */
	private String supplyAmt;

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

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getNotiSeq() {
		return notiSeq;
	}

	public void setNotiSeq(String notiSeq) {
		this.notiSeq = notiSeq;
	}

	public String getBuyerNm() {
		return buyerNm;
	}

	public void setBuyerNm(String buyerNm) {
		this.buyerNm = buyerNm;
	}

	public String getSupplyAmt() {
		return supplyAmt;
	}

	public void setSupplyAmt(String supplyAmt) {
		this.supplyAmt = supplyAmt;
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
