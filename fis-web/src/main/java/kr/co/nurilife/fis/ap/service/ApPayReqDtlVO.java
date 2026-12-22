package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApPayReqDtlVO.java
 * @Description : 지급요청 상세 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     윤태식         최초생성
 * @ 2015.05.11     오지은         CSR-2015-0633 개인정보 마스킹 적용
 * @ 2015.09.21     윤태식         CSR-2015-0202 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApPayReqDtlVO extends CmmDefaultVO {

	private static final long serialVersionUID = 985128124345414052L;

	/** 지급요청번호 */
	private String payReqNo;

	/** 상세순번 */
	private String dtlSeq;

	/** 거래처명 */
	private String vendorNm;

	/** 공급가액 */
	private String supplyAmt;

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

	public String getPayReqNo() {
		return payReqNo;
	}

	public void setPayReqNo(String payReqNo) {
		this.payReqNo = payReqNo;
	}

	public String getDtlSeq() {
		return dtlSeq;
	}

	public void setDtlSeq(String dtlSeq) {
		this.dtlSeq = dtlSeq;
	}

	public String getVendorNm() {
		return vendorNm;
	}

	public void setVendorNm(String vendorNm) {
		this.vendorNm = vendorNm;
	}

	public String getSupplyAmt() {
		return supplyAmt;
	}

	public void setSupplyAmt(String supplyAmt) {
		this.supplyAmt = supplyAmt;
	}

	public String getItemCd() {
		return itemCd;
	}

	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	public String getItemNm() {
		return itemNm;
	}

	public void setItemNm(String itemNm) {
		this.itemNm = itemNm;
	}

	public String getItemTypeCd() {
		return itemTypeCd;
	}

	public void setItemTypeCd(String itemTypeCd) {
		this.itemTypeCd = itemTypeCd;
	}

	public String getItemQty() {
		return itemQty;
	}

	public void setItemQty(String itemQty) {
		this.itemQty = itemQty;
	}

	public String getUnitAmt() {
		return unitAmt;
	}

	public void setUnitAmt(String unitAmt) {
		this.unitAmt = unitAmt;
	}

	public String getDtlAmt() {
		return dtlAmt;
	}

	public void setDtlAmt(String dtlAmt) {
		this.dtlAmt = dtlAmt;
	}

	public String getMgmtNo() {
		return mgmtNo;
	}

	public void setMgmtNo(String mgmtNo) {
		this.mgmtNo = mgmtNo;
	}

	public String getSortOrdr() {
		return sortOrdr;
	}

	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
	}

	public String getDtlRmkCn() {
		return dtlRmkCn;
	}

	public void setDtlRmkCn(String dtlRmkCn) {
		this.dtlRmkCn = dtlRmkCn;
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
