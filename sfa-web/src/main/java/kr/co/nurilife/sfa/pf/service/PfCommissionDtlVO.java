package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfCommissionDtlVO.java
 * @Description : 모집수수료 상세 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     최동욱         최초생성
 * @ 2016.01.09     신미경         CSR-2016-0250 성능 개선(인덱스 힌트 추가)
 * @ 2017.10.22     서준호         CSR-2017-0514 컬럼 추가에 따른 수정
 * @ 2023.03.07     한승우         CSR-2023-0458 페이징 오류 수정
 * @ 2023.03.16     김성훈         CSR-2023-0124 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfCommissionDtlVO extends CmmDefaultVO {

	private static final long serialVersionUID = 891708754127588087L;

	/** 수수료번호 */
	private String commNo;

	/** 상세순번 */
	private String dtlSeq;

	/** 설계사명 */
	private String agentNm;

	/** 기준보험료금액 */
	private String basePremAmt;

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
	 * 수수료번호을(를) 반환한다.
	 * @return commNo
	 */
	public String getCommNo() {
		return commNo;
	}

	/**
	 * 수수료번호을(를) 설정한다.
	 * @param commNo
	 */
	public void setCommNo(String commNo) {
		this.commNo = commNo;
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
	 * 설계사명을(를) 반환한다.
	 * @return agentNm
	 */
	public String getAgentNm() {
		return agentNm;
	}

	/**
	 * 설계사명을(를) 설정한다.
	 * @param agentNm
	 */
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	/**
	 * 기준보험료금액을(를) 반환한다.
	 * @return basePremAmt
	 */
	public String getBasePremAmt() {
		return basePremAmt;
	}

	/**
	 * 기준보험료금액을(를) 설정한다.
	 * @param basePremAmt
	 */
	public void setBasePremAmt(String basePremAmt) {
		this.basePremAmt = basePremAmt;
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
