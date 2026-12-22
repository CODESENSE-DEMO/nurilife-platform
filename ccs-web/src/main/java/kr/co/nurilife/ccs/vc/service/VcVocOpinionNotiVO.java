package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionNotiVO.java
 * @Description : 고객의소리 통지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     오지은         최초생성
 * @ 2015.04.03     황보람         CSR-2015-0698 운영 오류 수정
 * @ 2020.02.23     강민호         CSR-2020-0523 신규 상품 대응
 * @ 2021.10.25     김성훈         CSR-2021-0167 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcVocOpinionNotiVO extends CmmDefaultVO {

	private static final long serialVersionUID = 851204503011136573L;

	/** 의견번호 */
	private String vocNo;

	/** 통지순번 */
	private String notiSeq;

	/** 고객명 */
	private String custNm;

	/** 접수일자 */
	private String receiveDt;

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

	public String getVocNo() {
		return vocNo;
	}

	public void setVocNo(String vocNo) {
		this.vocNo = vocNo;
	}

	public String getNotiSeq() {
		return notiSeq;
	}

	public void setNotiSeq(String notiSeq) {
		this.notiSeq = notiSeq;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getReceiveDt() {
		return receiveDt;
	}

	public void setReceiveDt(String receiveDt) {
		this.receiveDt = receiveDt;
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
