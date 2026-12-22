package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcRemedyMonClsVO.java
 * @Description : 개선과제 월마감 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     임재현         최초생성
 * @ 2015.01.02     서준호         CSR-2015-0386 상품 개정 반영
 * @ 2021.04.01     서준호         CSR-2021-0275 검색조건 기본값 변경
 * @ 2023.05.24     이정민         CSR-2023-0320 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcRemedyMonClsVO extends CmmDefaultVO {

	private static final long serialVersionUID = 729646994326646987L;

	/** 마감년월 */
	private String closeYm;

	/** 마감조직 */
	private String closeOrgCd;

	/** 집계구분 */
	private String sumGubunCd;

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

	public String getCloseYm() {
		return closeYm;
	}

	public void setCloseYm(String closeYm) {
		this.closeYm = closeYm;
	}

	public String getCloseOrgCd() {
		return closeOrgCd;
	}

	public void setCloseOrgCd(String closeOrgCd) {
		this.closeOrgCd = closeOrgCd;
	}

	public String getSumGubunCd() {
		return sumGubunCd;
	}

	public void setSumGubunCd(String sumGubunCd) {
		this.sumGubunCd = sumGubunCd;
	}

	public String getOpenCnt() {
		return openCnt;
	}

	public void setOpenCnt(String openCnt) {
		this.openCnt = openCnt;
	}

	public String getOpenAmt() {
		return openAmt;
	}

	public void setOpenAmt(String openAmt) {
		this.openAmt = openAmt;
	}

	public String getIncAmt() {
		return incAmt;
	}

	public void setIncAmt(String incAmt) {
		this.incAmt = incAmt;
	}

	public String getDecAmt() {
		return decAmt;
	}

	public void setDecAmt(String decAmt) {
		this.decAmt = decAmt;
	}

	public String getCloseCnt() {
		return closeCnt;
	}

	public void setCloseCnt(String closeCnt) {
		this.closeCnt = closeCnt;
	}

	public String getCloseAmt() {
		return closeAmt;
	}

	public void setCloseAmt(String closeAmt) {
		this.closeAmt = closeAmt;
	}

	public String getCloseUserId() {
		return closeUserId;
	}

	public void setCloseUserId(String closeUserId) {
		this.closeUserId = closeUserId;
	}

	public String getCloseDt() {
		return closeDt;
	}

	public void setCloseDt(String closeDt) {
		this.closeDt = closeDt;
	}

	public String getCloseYn() {
		return closeYn;
	}

	public void setCloseYn(String closeYn) {
		this.closeYn = closeYn;
	}

	public String getReopenCnt() {
		return reopenCnt;
	}

	public void setReopenCnt(String reopenCnt) {
		this.reopenCnt = reopenCnt;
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
