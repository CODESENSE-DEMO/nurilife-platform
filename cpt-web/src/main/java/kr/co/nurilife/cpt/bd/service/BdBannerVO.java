package kr.co.nurilife.cpt.bd.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdBannerVO.java
 * @Description : 배너 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     이정민         최초생성
 * @ 2019.01.27     박지영         CSR-2019-0319 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BdBannerVO extends CmmDefaultVO {

	private static final long serialVersionUID = 459673830927520805L;

	/** 배너번호 */
	private String bannerNo;

	/** 배너명 */
	private String bannerNm;

	/** 게시위치 */
	private String positionCd;

	/** 이미지파일명 */
	private String imgFileNm;

	/** 연결주소 */
	private String linkUrl;

	/** 시작일자 */
	private String startDt;

	/** 종료일자 */
	private String endDt;

	/** 클릭수 */
	private String clickCnt;

	/** 노출수 */
	private String exposeCnt;

	/** 새창여부 */
	private String newWindowYn;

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
	 * 배너번호을(를) 반환한다.
	 * @return bannerNo
	 */
	public String getBannerNo() {
		return bannerNo;
	}

	/**
	 * 배너번호을(를) 설정한다.
	 * @param bannerNo
	 */
	public void setBannerNo(String bannerNo) {
		this.bannerNo = bannerNo;
	}

	/**
	 * 배너명을(를) 반환한다.
	 * @return bannerNm
	 */
	public String getBannerNm() {
		return bannerNm;
	}

	/**
	 * 배너명을(를) 설정한다.
	 * @param bannerNm
	 */
	public void setBannerNm(String bannerNm) {
		this.bannerNm = bannerNm;
	}

	/**
	 * 게시위치을(를) 반환한다.
	 * @return positionCd
	 */
	public String getPositionCd() {
		return positionCd;
	}

	/**
	 * 게시위치을(를) 설정한다.
	 * @param positionCd
	 */
	public void setPositionCd(String positionCd) {
		this.positionCd = positionCd;
	}

	/**
	 * 이미지파일명을(를) 반환한다.
	 * @return imgFileNm
	 */
	public String getImgFileNm() {
		return imgFileNm;
	}

	/**
	 * 이미지파일명을(를) 설정한다.
	 * @param imgFileNm
	 */
	public void setImgFileNm(String imgFileNm) {
		this.imgFileNm = imgFileNm;
	}

	/**
	 * 연결주소을(를) 반환한다.
	 * @return linkUrl
	 */
	public String getLinkUrl() {
		return linkUrl;
	}

	/**
	 * 연결주소을(를) 설정한다.
	 * @param linkUrl
	 */
	public void setLinkUrl(String linkUrl) {
		this.linkUrl = linkUrl;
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
	 * 클릭수을(를) 반환한다.
	 * @return clickCnt
	 */
	public String getClickCnt() {
		return clickCnt;
	}

	/**
	 * 클릭수을(를) 설정한다.
	 * @param clickCnt
	 */
	public void setClickCnt(String clickCnt) {
		this.clickCnt = clickCnt;
	}

	/**
	 * 노출수을(를) 반환한다.
	 * @return exposeCnt
	 */
	public String getExposeCnt() {
		return exposeCnt;
	}

	/**
	 * 노출수을(를) 설정한다.
	 * @param exposeCnt
	 */
	public void setExposeCnt(String exposeCnt) {
		this.exposeCnt = exposeCnt;
	}

	/**
	 * 새창여부을(를) 반환한다.
	 * @return newWindowYn
	 */
	public String getNewWindowYn() {
		return newWindowYn;
	}

	/**
	 * 새창여부을(를) 설정한다.
	 * @param newWindowYn
	 */
	public void setNewWindowYn(String newWindowYn) {
		this.newWindowYn = newWindowYn;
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
