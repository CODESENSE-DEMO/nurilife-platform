package kr.co.nurilife.dws.rp.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpRegulatoryVO.java
 * @Description : 감독보고 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     김성훈         최초생성
 * @ 2018.03.17     이정민         CSR-2018-0350 페이징 오류 수정
 * @ 2022.01.12     박지영         CSR-2022-0429 차세대 전환 대응
 * @ 2024.05.19     김성훈         CSR-2024-0018 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RpRegulatoryVO extends CmmDefaultVO {

	private static final long serialVersionUID = 562405145309480299L;

	/** 제출번호 */
	private String regReportNo;

	/** 보고서명 */
	private String regReportNm;

	/** 감독기관 */
	private String agencyCd;

	/** 기준년월 */
	private String baseYm;

	/** 제출기한일자 */
	private String dueDt;

	/** 제출일자 */
	private String submitDt;

	/** 항목수 */
	private String itemCnt;

	/** 합계금액 */
	private String totAmt;

	/** 재제출횟수 */
	private String resubmitCnt;

	/** 지연여부 */
	private String lateYn;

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
	 * 제출번호을(를) 반환한다.
	 * @return regReportNo
	 */
	public String getRegReportNo() {
		return regReportNo;
	}

	/**
	 * 제출번호을(를) 설정한다.
	 * @param regReportNo
	 */
	public void setRegReportNo(String regReportNo) {
		this.regReportNo = regReportNo;
	}

	/**
	 * 보고서명을(를) 반환한다.
	 * @return regReportNm
	 */
	public String getRegReportNm() {
		return regReportNm;
	}

	/**
	 * 보고서명을(를) 설정한다.
	 * @param regReportNm
	 */
	public void setRegReportNm(String regReportNm) {
		this.regReportNm = regReportNm;
	}

	/**
	 * 감독기관을(를) 반환한다.
	 * @return agencyCd
	 */
	public String getAgencyCd() {
		return agencyCd;
	}

	/**
	 * 감독기관을(를) 설정한다.
	 * @param agencyCd
	 */
	public void setAgencyCd(String agencyCd) {
		this.agencyCd = agencyCd;
	}

	/**
	 * 기준년월을(를) 반환한다.
	 * @return baseYm
	 */
	public String getBaseYm() {
		return baseYm;
	}

	/**
	 * 기준년월을(를) 설정한다.
	 * @param baseYm
	 */
	public void setBaseYm(String baseYm) {
		this.baseYm = baseYm;
	}

	/**
	 * 제출기한일자을(를) 반환한다.
	 * @return dueDt
	 */
	public String getDueDt() {
		return dueDt;
	}

	/**
	 * 제출기한일자을(를) 설정한다.
	 * @param dueDt
	 */
	public void setDueDt(String dueDt) {
		this.dueDt = dueDt;
	}

	/**
	 * 제출일자을(를) 반환한다.
	 * @return submitDt
	 */
	public String getSubmitDt() {
		return submitDt;
	}

	/**
	 * 제출일자을(를) 설정한다.
	 * @param submitDt
	 */
	public void setSubmitDt(String submitDt) {
		this.submitDt = submitDt;
	}

	/**
	 * 항목수을(를) 반환한다.
	 * @return itemCnt
	 */
	public String getItemCnt() {
		return itemCnt;
	}

	/**
	 * 항목수을(를) 설정한다.
	 * @param itemCnt
	 */
	public void setItemCnt(String itemCnt) {
		this.itemCnt = itemCnt;
	}

	/**
	 * 합계금액을(를) 반환한다.
	 * @return totAmt
	 */
	public String getTotAmt() {
		return totAmt;
	}

	/**
	 * 합계금액을(를) 설정한다.
	 * @param totAmt
	 */
	public void setTotAmt(String totAmt) {
		this.totAmt = totAmt;
	}

	/**
	 * 재제출횟수을(를) 반환한다.
	 * @return resubmitCnt
	 */
	public String getResubmitCnt() {
		return resubmitCnt;
	}

	/**
	 * 재제출횟수을(를) 설정한다.
	 * @param resubmitCnt
	 */
	public void setResubmitCnt(String resubmitCnt) {
		this.resubmitCnt = resubmitCnt;
	}

	/**
	 * 지연여부을(를) 반환한다.
	 * @return lateYn
	 */
	public String getLateYn() {
		return lateYn;
	}

	/**
	 * 지연여부을(를) 설정한다.
	 * @param lateYn
	 */
	public void setLateYn(String lateYn) {
		this.lateYn = lateYn;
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
