package kr.co.nurilife.dws.rp.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpSubscriptionVO.java
 * @Description : 보고서구독 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     이정민         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RpSubscriptionVO extends CmmDefaultVO {

	private static final long serialVersionUID = 374545837854720131L;

	/** 구독번호 */
	private String subscNo;

	/** 보고서번호 */
	private String reportNo;

	/** 구독자ID */
	private String userId;

	/** 구독자명 */
	private String userNm;

	/** 수신채널 */
	private String channelCd;

	/** 시작일자 */
	private String startDt;

	/** 종료일자 */
	private String endDt;

	/** 발송시각 */
	private String sendTm;

	/** 파일형식 */
	private String formatCd;

	/** 발송횟수 */
	private String sendCnt;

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
	 * 구독번호을(를) 반환한다.
	 * @return subscNo
	 */
	public String getSubscNo() {
		return subscNo;
	}

	/**
	 * 구독번호을(를) 설정한다.
	 * @param subscNo
	 */
	public void setSubscNo(String subscNo) {
		this.subscNo = subscNo;
	}

	/**
	 * 보고서번호을(를) 반환한다.
	 * @return reportNo
	 */
	public String getReportNo() {
		return reportNo;
	}

	/**
	 * 보고서번호을(를) 설정한다.
	 * @param reportNo
	 */
	public void setReportNo(String reportNo) {
		this.reportNo = reportNo;
	}

	/**
	 * 구독자ID을(를) 반환한다.
	 * @return userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * 구독자ID을(를) 설정한다.
	 * @param userId
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * 구독자명을(를) 반환한다.
	 * @return userNm
	 */
	public String getUserNm() {
		return userNm;
	}

	/**
	 * 구독자명을(를) 설정한다.
	 * @param userNm
	 */
	public void setUserNm(String userNm) {
		this.userNm = userNm;
	}

	/**
	 * 수신채널을(를) 반환한다.
	 * @return channelCd
	 */
	public String getChannelCd() {
		return channelCd;
	}

	/**
	 * 수신채널을(를) 설정한다.
	 * @param channelCd
	 */
	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	/**
	 * 시작일자을(를) 반환한다.
	 * @return startDt
	 */
	public String getStartDt() {
		return startDt;
	}

	/**
	 * 시작일자을(를) 설정한다.
	 * @param startDt
	 */
	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	/**
	 * 종료일자을(를) 반환한다.
	 * @return endDt
	 */
	public String getEndDt() {
		return endDt;
	}

	/**
	 * 종료일자을(를) 설정한다.
	 * @param endDt
	 */
	public void setEndDt(String endDt) {
		this.endDt = endDt;
	}

	/**
	 * 발송시각을(를) 반환한다.
	 * @return sendTm
	 */
	public String getSendTm() {
		return sendTm;
	}

	/**
	 * 발송시각을(를) 설정한다.
	 * @param sendTm
	 */
	public void setSendTm(String sendTm) {
		this.sendTm = sendTm;
	}

	/**
	 * 파일형식을(를) 반환한다.
	 * @return formatCd
	 */
	public String getFormatCd() {
		return formatCd;
	}

	/**
	 * 파일형식을(를) 설정한다.
	 * @param formatCd
	 */
	public void setFormatCd(String formatCd) {
		this.formatCd = formatCd;
	}

	/**
	 * 발송횟수을(를) 반환한다.
	 * @return sendCnt
	 */
	public String getSendCnt() {
		return sendCnt;
	}

	/**
	 * 발송횟수을(를) 설정한다.
	 * @param sendCnt
	 */
	public void setSendCnt(String sendCnt) {
		this.sendCnt = sendCnt;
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
