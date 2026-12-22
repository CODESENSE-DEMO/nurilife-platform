package kr.co.nurilife.dws.dm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimProductVO.java
 * @Description : 상품차원 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     신미경         최초생성
 * @ 2018.10.18     한승우         CSR-2018-0808 정렬순서 변경
 * @ 2022.07.14     최동욱         CSR-2022-0843 차세대 전환 대응
 * @ 2023.03.07     정수진         CSR-2023-0048 화면 항목 변경
 * @ 2023.12.25     조은비         CSR-2023-0741 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimProductVO extends CmmDefaultVO {

	private static final long serialVersionUID = 720584030849383494L;

	/** 상품키 */
	private String prodKey;

	/** 상품코드 */
	private String prodCd;

	/** 상품명 */
	private String prodNm;

	/** 상품분류 */
	private String prodCatCd;

	/** 담보유형 */
	private String coverTypeCd;

	/** 판매시작일자 */
	private String saleStartDt;

	/** 판매종료일자 */
	private String saleEndDt;

	/** 기준보험료금액 */
	private String basePremAmt;

	/** 버전 */
	private String versionNo;

	/** 판매여부 */
	private String saleYn;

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
	 * 상품키을(를) 반환한다.
	 * @return prodKey
	 */
	public String getProdKey() {
		return prodKey;
	}

	/**
	 * 상품키을(를) 설정한다.
	 * @param prodKey
	 */
	public void setProdKey(String prodKey) {
		this.prodKey = prodKey;
	}

	/**
	 * 상품코드을(를) 반환한다.
	 * @return prodCd
	 */
	public String getProdCd() {
		return prodCd;
	}

	/**
	 * 상품코드을(를) 설정한다.
	 * @param prodCd
	 */
	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	/**
	 * 상품명을(를) 반환한다.
	 * @return prodNm
	 */
	public String getProdNm() {
		return prodNm;
	}

	/**
	 * 상품명을(를) 설정한다.
	 * @param prodNm
	 */
	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	/**
	 * 상품분류을(를) 반환한다.
	 * @return prodCatCd
	 */
	public String getProdCatCd() {
		return prodCatCd;
	}

	/**
	 * 상품분류을(를) 설정한다.
	 * @param prodCatCd
	 */
	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

	/**
	 * 담보유형을(를) 반환한다.
	 * @return coverTypeCd
	 */
	public String getCoverTypeCd() {
		return coverTypeCd;
	}

	/**
	 * 담보유형을(를) 설정한다.
	 * @param coverTypeCd
	 */
	public void setCoverTypeCd(String coverTypeCd) {
		this.coverTypeCd = coverTypeCd;
	}

	/**
	 * 판매시작일자을(를) 반환한다.
	 * @return saleStartDt
	 */
	public String getSaleStartDt() {
		return saleStartDt;
	}

	/**
	 * 판매시작일자을(를) 설정한다.
	 * @param saleStartDt
	 */
	public void setSaleStartDt(String saleStartDt) {
		this.saleStartDt = saleStartDt;
	}

	/**
	 * 판매종료일자을(를) 반환한다.
	 * @return saleEndDt
	 */
	public String getSaleEndDt() {
		return saleEndDt;
	}

	/**
	 * 판매종료일자을(를) 설정한다.
	 * @param saleEndDt
	 */
	public void setSaleEndDt(String saleEndDt) {
		this.saleEndDt = saleEndDt;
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
	 * 버전을(를) 반환한다.
	 * @return versionNo
	 */
	public String getVersionNo() {
		return versionNo;
	}

	/**
	 * 버전을(를) 설정한다.
	 * @param versionNo
	 */
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}

	/**
	 * 판매여부을(를) 반환한다.
	 * @return saleYn
	 */
	public String getSaleYn() {
		return saleYn;
	}

	/**
	 * 판매여부을(를) 설정한다.
	 * @param saleYn
	 */
	public void setSaleYn(String saleYn) {
		this.saleYn = saleYn;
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
