package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetMonClsVO.java
 * @Description : 영업목표 월마감 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     한승우         최초생성
 * @ 2020.03.12     임재현         CSR-2020-0149 금감원 지적사항 반영
 * @ 2020.11.07     윤태식         CSR-2020-0071 차세대 전환 대응
 * @ 2021.07.03     장혜린         CSR-2021-0625 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfTargetMonClsVO extends CmmDefaultVO {

	private static final long serialVersionUID = 614831557755733318L;

	/** 마감년월 */
	private String closeYm;

	/** 마감조직 */
	private String closeOrgCd;

	/** 목표유형 */
	private String targetTypeCd;

	/** 기초건수 */
	private String openCnt;

	/** 기초금액 */
	private String openAmt;

	/** 증가금액 */
	private String incAmt;

	/** 감소금액 */
	private String decAmt;

	/** 기말건수 */
	private String closeCnt;

	/** 기말금액 */
	private String closeAmt;

	/** 마감자 */
	private String closeUserId;

	/** 마감일자 */
	private String closeDt;

	/** 마감여부 */
	private String closeYn;

	/** 재마감횟수 */
	private String reopenCnt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 마감년월을(를) 반환한다.
	 * @return closeYm
	 */
	public String getCloseYm() {
		return closeYm;
	}

	/**
	 * 마감년월을(를) 설정한다.
	 * @param closeYm
	 */
	public void setCloseYm(String closeYm) {
		this.closeYm = closeYm;
	}

	/**
	 * 마감조직을(를) 반환한다.
	 * @return closeOrgCd
	 */
	public String getCloseOrgCd() {
		return closeOrgCd;
	}

	/**
	 * 마감조직을(를) 설정한다.
	 * @param closeOrgCd
	 */
	public void setCloseOrgCd(String closeOrgCd) {
		this.closeOrgCd = closeOrgCd;
	}

	/**
	 * 목표유형을(를) 반환한다.
	 * @return targetTypeCd
	 */
	public String getTargetTypeCd() {
		return targetTypeCd;
	}

	/**
	 * 목표유형을(를) 설정한다.
	 * @param targetTypeCd
	 */
	public void setTargetTypeCd(String targetTypeCd) {
		this.targetTypeCd = targetTypeCd;
	}

	/**
	 * 기초건수을(를) 반환한다.
	 * @return openCnt
	 */
	public String getOpenCnt() {
		return openCnt;
	}

	/**
	 * 기초건수을(를) 설정한다.
	 * @param openCnt
	 */
	public void setOpenCnt(String openCnt) {
		this.openCnt = openCnt;
	}

	/**
	 * 기초금액을(를) 반환한다.
	 * @return openAmt
	 */
	public String getOpenAmt() {
		return openAmt;
	}

	/**
	 * 기초금액을(를) 설정한다.
	 * @param openAmt
	 */
	public void setOpenAmt(String openAmt) {
		this.openAmt = openAmt;
	}

	/**
	 * 증가금액을(를) 반환한다.
	 * @return incAmt
	 */
	public String getIncAmt() {
		return incAmt;
	}

	/**
	 * 증가금액을(를) 설정한다.
	 * @param incAmt
	 */
	public void setIncAmt(String incAmt) {
		this.incAmt = incAmt;
	}

	/**
	 * 감소금액을(를) 반환한다.
	 * @return decAmt
	 */
	public String getDecAmt() {
		return decAmt;
	}

	/**
	 * 감소금액을(를) 설정한다.
	 * @param decAmt
	 */
	public void setDecAmt(String decAmt) {
		this.decAmt = decAmt;
	}

	/**
	 * 기말건수을(를) 반환한다.
	 * @return closeCnt
	 */
	public String getCloseCnt() {
		return closeCnt;
	}

	/**
	 * 기말건수을(를) 설정한다.
	 * @param closeCnt
	 */
	public void setCloseCnt(String closeCnt) {
		this.closeCnt = closeCnt;
	}

	/**
	 * 기말금액을(를) 반환한다.
	 * @return closeAmt
	 */
	public String getCloseAmt() {
		return closeAmt;
	}

	/**
	 * 기말금액을(를) 설정한다.
	 * @param closeAmt
	 */
	public void setCloseAmt(String closeAmt) {
		this.closeAmt = closeAmt;
	}

	/**
	 * 마감자을(를) 반환한다.
	 * @return closeUserId
	 */
	public String getCloseUserId() {
		return closeUserId;
	}

	/**
	 * 마감자을(를) 설정한다.
	 * @param closeUserId
	 */
	public void setCloseUserId(String closeUserId) {
		this.closeUserId = closeUserId;
	}

	/**
	 * 마감일자을(를) 반환한다.
	 * @return closeDt
	 */
	public String getCloseDt() {
		return closeDt;
	}

	/**
	 * 마감일자을(를) 설정한다.
	 * @param closeDt
	 */
	public void setCloseDt(String closeDt) {
		this.closeDt = closeDt;
	}

	/**
	 * 마감여부을(를) 반환한다.
	 * @return closeYn
	 */
	public String getCloseYn() {
		return closeYn;
	}

	/**
	 * 마감여부을(를) 설정한다.
	 * @param closeYn
	 */
	public void setCloseYn(String closeYn) {
		this.closeYn = closeYn;
	}

	/**
	 * 재마감횟수을(를) 반환한다.
	 * @return reopenCnt
	 */
	public String getReopenCnt() {
		return reopenCnt;
	}

	/**
	 * 재마감횟수을(를) 설정한다.
	 * @param reopenCnt
	 */
	public void setReopenCnt(String reopenCnt) {
		this.reopenCnt = reopenCnt;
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
