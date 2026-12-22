package kr.co.nurilife.sfa.ed.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseDtlVO.java
 * @Description : 교육과정 상세 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     최동욱         최초생성
 * @ 2019.03.22     서준호         CSR-2019-0594 상품 개정 반영
 * @ 2020.11.08     서준호         CSR-2020-0293 검색조건 기본값 변경
 * @ 2021.11.21     조은비         CSR-2021-0327 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdCourseDtlVO extends CmmDefaultVO {

	private static final long serialVersionUID = 324105568839215950L;

	/** 과정번호 */
	private String courseNo;

	/** 상세순번 */
	private String dtlSeq;

	/** 과정명 */
	private String courseNm;

	/** 교육비금액 */
	private String costAmt;

	/** 항목코드 */
	private String itemCd;

	/** 항목명 */
	private String itemNm;

	/** 항목유형 */
	private String itemTypeCd;

	/** 수량 */
	private String itemQty;

	/** 단위금액 */
	private String unitAmt;

	/** 상세금액 */
	private String dtlAmt;

	/** 관리번호 */
	private String mgmtNo;

	/** 정렬순서 */
	private String sortOrdr;

	/** 상세비고 */
	private String dtlRmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 과정번호을(를) 반환한다.
	 * @return courseNo
	 */
	public String getCourseNo() {
		return courseNo;
	}

	/**
	 * 과정번호을(를) 설정한다.
	 * @param courseNo
	 */
	public void setCourseNo(String courseNo) {
		this.courseNo = courseNo;
	}

	/**
	 * 상세순번을(를) 반환한다.
	 * @return dtlSeq
	 */
	public String getDtlSeq() {
		return dtlSeq;
	}

	/**
	 * 상세순번을(를) 설정한다.
	 * @param dtlSeq
	 */
	public void setDtlSeq(String dtlSeq) {
		this.dtlSeq = dtlSeq;
	}

	/**
	 * 과정명을(를) 반환한다.
	 * @return courseNm
	 */
	public String getCourseNm() {
		return courseNm;
	}

	/**
	 * 과정명을(를) 설정한다.
	 * @param courseNm
	 */
	public void setCourseNm(String courseNm) {
		this.courseNm = courseNm;
	}

	/**
	 * 교육비금액을(를) 반환한다.
	 * @return costAmt
	 */
	public String getCostAmt() {
		return costAmt;
	}

	/**
	 * 교육비금액을(를) 설정한다.
	 * @param costAmt
	 */
	public void setCostAmt(String costAmt) {
		this.costAmt = costAmt;
	}

	/**
	 * 항목코드을(를) 반환한다.
	 * @return itemCd
	 */
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * 항목코드을(를) 설정한다.
	 * @param itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	/**
	 * 항목명을(를) 반환한다.
	 * @return itemNm
	 */
	public String getItemNm() {
		return itemNm;
	}

	/**
	 * 항목명을(를) 설정한다.
	 * @param itemNm
	 */
	public void setItemNm(String itemNm) {
		this.itemNm = itemNm;
	}

	/**
	 * 항목유형을(를) 반환한다.
	 * @return itemTypeCd
	 */
	public String getItemTypeCd() {
		return itemTypeCd;
	}

	/**
	 * 항목유형을(를) 설정한다.
	 * @param itemTypeCd
	 */
	public void setItemTypeCd(String itemTypeCd) {
		this.itemTypeCd = itemTypeCd;
	}

	/**
	 * 수량을(를) 반환한다.
	 * @return itemQty
	 */
	public String getItemQty() {
		return itemQty;
	}

	/**
	 * 수량을(를) 설정한다.
	 * @param itemQty
	 */
	public void setItemQty(String itemQty) {
		this.itemQty = itemQty;
	}

	/**
	 * 단위금액을(를) 반환한다.
	 * @return unitAmt
	 */
	public String getUnitAmt() {
		return unitAmt;
	}

	/**
	 * 단위금액을(를) 설정한다.
	 * @param unitAmt
	 */
	public void setUnitAmt(String unitAmt) {
		this.unitAmt = unitAmt;
	}

	/**
	 * 상세금액을(를) 반환한다.
	 * @return dtlAmt
	 */
	public String getDtlAmt() {
		return dtlAmt;
	}

	/**
	 * 상세금액을(를) 설정한다.
	 * @param dtlAmt
	 */
	public void setDtlAmt(String dtlAmt) {
		this.dtlAmt = dtlAmt;
	}

	/**
	 * 관리번호을(를) 반환한다.
	 * @return mgmtNo
	 */
	public String getMgmtNo() {
		return mgmtNo;
	}

	/**
	 * 관리번호을(를) 설정한다.
	 * @param mgmtNo
	 */
	public void setMgmtNo(String mgmtNo) {
		this.mgmtNo = mgmtNo;
	}

	/**
	 * 정렬순서을(를) 반환한다.
	 * @return sortOrdr
	 */
	public String getSortOrdr() {
		return sortOrdr;
	}

	/**
	 * 정렬순서을(를) 설정한다.
	 * @param sortOrdr
	 */
	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
	}

	/**
	 * 상세비고을(를) 반환한다.
	 * @return dtlRmkCn
	 */
	public String getDtlRmkCn() {
		return dtlRmkCn;
	}

	/**
	 * 상세비고을(를) 설정한다.
	 * @param dtlRmkCn
	 */
	public void setDtlRmkCn(String dtlRmkCn) {
		this.dtlRmkCn = dtlRmkCn;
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
