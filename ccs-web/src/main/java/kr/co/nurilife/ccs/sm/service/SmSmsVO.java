package kr.co.nurilife.ccs.sm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmSmsVO.java
 * @Description : 문자발송 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     신미경         최초생성
 * @ 2015.08.09     신미경         CSR-2015-0156 예외처리 보완
 * @ 2020.11.14     최동욱         CSR-2020-0511 조회조건 추가
 * @ 2023.10.26     신미경         CSR-2023-0471 상품 개정 반영
 * @ 2024.09.25     한승우         CSR-2024-0626 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SmSmsVO extends CmmDefaultVO {

	private static final long serialVersionUID = 828755878119746872L;

	/** 발송번호 */
	private String smsNo;

	/** 발송일자 */
	private String sendDt;

	/** 발송시각 */
	private String sendTm;

	/** 수신번호 */
	private String recvTelNo;

	/** 고객명 */
	private String custNm;

	/** 템플릿코드 */
	private String templateCd;

	/** 메시지내용 */
	private String msgCn;

	/** 메시지유형 */
	private String msgTypeCd;

	/** 건당금액 */
	private String unitAmt;

	/** 발송결과 */
	private String resultCd;

	/** 광고여부 */
	private String adYn;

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

	public String getSmsNo() {
		return smsNo;
	}

	public void setSmsNo(String smsNo) {
		this.smsNo = smsNo;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getSendTm() {
		return sendTm;
	}

	public void setSendTm(String sendTm) {
		this.sendTm = sendTm;
	}

	public String getRecvTelNo() {
		return recvTelNo;
	}

	public void setRecvTelNo(String recvTelNo) {
		this.recvTelNo = recvTelNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getMsgCn() {
		return msgCn;
	}

	public void setMsgCn(String msgCn) {
		this.msgCn = msgCn;
	}

	public String getMsgTypeCd() {
		return msgTypeCd;
	}

	public void setMsgTypeCd(String msgTypeCd) {
		this.msgTypeCd = msgTypeCd;
	}

	public String getUnitAmt() {
		return unitAmt;
	}

	public void setUnitAmt(String unitAmt) {
		this.unitAmt = unitAmt;
	}

	public String getResultCd() {
		return resultCd;
	}

	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
	}

	public String getAdYn() {
		return adYn;
	}

	public void setAdYn(String adYn) {
		this.adYn = adYn;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
