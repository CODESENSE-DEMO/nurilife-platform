package kr.co.nurilife.sfa.cm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmEventVO.java
 * @Description : 고객이벤트 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     장혜린         최초생성
 * @ 2021.07.20     정수진         CSR-2021-0809 정렬순서 변경
 * @ 2023.06.03     정수진         CSR-2023-0550 조회조건 추가
 * @ 2024.05.11     윤태식         CSR-2024-0099 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmEventVO extends CmmDefaultVO {

	private static final long serialVersionUID = 118201895992203159L;

	/** 이벤트번호 */
	private String eventNo;

	/** 이벤트명 */
	private String eventNm;

	/** 시작일자 */
	private String startDt;

	/** 종료일자 */
	private String endDt;

	/** 당첨자수 */
	private String winnerCnt;

	/** 경품명 */
	private String giftNm;

	/** 경품금액 */
	private String giftAmt;

	/** 응모자수 */
	private String applyCnt;

	/** 발표일자 */
	private String announceDt;

	/** 제세공과금대상여부 */
	private String taxYn;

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
	 * 이벤트번호을(를) 반환한다.
	 * @return eventNo
	 */
	public String getEventNo() {
		return eventNo;
	}

	/**
	 * 이벤트번호을(를) 설정한다.
	 * @param eventNo
	 */
	public void setEventNo(String eventNo) {
		this.eventNo = eventNo;
	}

	/**
	 * 이벤트명을(를) 반환한다.
	 * @return eventNm
	 */
	public String getEventNm() {
		return eventNm;
	}

	/**
	 * 이벤트명을(를) 설정한다.
	 * @param eventNm
	 */
	public void setEventNm(String eventNm) {
		this.eventNm = eventNm;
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
	 * 당첨자수을(를) 반환한다.
	 * @return winnerCnt
	 */
	public String getWinnerCnt() {
		return winnerCnt;
	}

	/**
	 * 당첨자수을(를) 설정한다.
	 * @param winnerCnt
	 */
	public void setWinnerCnt(String winnerCnt) {
		this.winnerCnt = winnerCnt;
	}

	/**
	 * 경품명을(를) 반환한다.
	 * @return giftNm
	 */
	public String getGiftNm() {
		return giftNm;
	}

	/**
	 * 경품명을(를) 설정한다.
	 * @param giftNm
	 */
	public void setGiftNm(String giftNm) {
		this.giftNm = giftNm;
	}

	/**
	 * 경품금액을(를) 반환한다.
	 * @return giftAmt
	 */
	public String getGiftAmt() {
		return giftAmt;
	}

	/**
	 * 경품금액을(를) 설정한다.
	 * @param giftAmt
	 */
	public void setGiftAmt(String giftAmt) {
		this.giftAmt = giftAmt;
	}

	/**
	 * 응모자수을(를) 반환한다.
	 * @return applyCnt
	 */
	public String getApplyCnt() {
		return applyCnt;
	}

	/**
	 * 응모자수을(를) 설정한다.
	 * @param applyCnt
	 */
	public void setApplyCnt(String applyCnt) {
		this.applyCnt = applyCnt;
	}

	/**
	 * 발표일자을(를) 반환한다.
	 * @return announceDt
	 */
	public String getAnnounceDt() {
		return announceDt;
	}

	/**
	 * 발표일자을(를) 설정한다.
	 * @param announceDt
	 */
	public void setAnnounceDt(String announceDt) {
		this.announceDt = announceDt;
	}

	/**
	 * 제세공과금대상여부을(를) 반환한다.
	 * @return taxYn
	 */
	public String getTaxYn() {
		return taxYn;
	}

	/**
	 * 제세공과금대상여부을(를) 설정한다.
	 * @param taxYn
	 */
	public void setTaxYn(String taxYn) {
		this.taxYn = taxYn;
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
