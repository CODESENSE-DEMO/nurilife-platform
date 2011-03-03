package kr.co.nurilife.nbs.pd.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdProductVO.java
 * @Description : 상품 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.10     강민호         최초생성
 * @ 2012.06.05     신미경         CSR-2012-0811 정렬순서 변경
 * @ 2012.09.23     한승우         CSR-2012-0033 권한 체크 추가
 * @ 2015.12.08     황보람         CSR-2015-0857 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PdProductVO extends CmmDefaultVO {

	private static final long serialVersionUID = 139432541148595833L;

	/** 상품코드 */
	private String prodCd;

	/** 상품명 */
	private String prodNm;

	/** 상품분류 */
	private String prodCatCd;

	/** 최소가입나이 */
	private String minAge;

	/** 최대가입나이 */
	private String maxAge;

	/** 최소가입금액 */
	private String minSumAssured;

	/** 최대가입금액 */
	private String maxSumAssured;

	/** 판매시작일 */
	private String saleStartDt;

	/** 판매종료일 */
	private String saleEndDt;

	/** 판매여부 */
	private String saleYn;

	/** 간편심사여부 */
	private String simpleUwYn;

	/** 실손세대 */
	private String mrGenCd;

	/** 면책일수 */
	private String exemptDays;

	/** 감액기간일수 */
	private String reduceDays;

	/** 감액률 */
	private String reduceRate;

	/** 심사룰버전 */
	private String uwRuleVer;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getProdCatCd() {
		return prodCatCd;
	}

	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

	public String getMinAge() {
		return minAge;
	}

	public void setMinAge(String minAge) {
		this.minAge = minAge;
	}

	public String getMaxAge() {
		return maxAge;
	}

	public void setMaxAge(String maxAge) {
		this.maxAge = maxAge;
	}

	public String getMinSumAssured() {
		return minSumAssured;
	}

	public void setMinSumAssured(String minSumAssured) {
		this.minSumAssured = minSumAssured;
	}

	public String getMaxSumAssured() {
		return maxSumAssured;
	}

	public void setMaxSumAssured(String maxSumAssured) {
		this.maxSumAssured = maxSumAssured;
	}

	public String getSaleStartDt() {
		return saleStartDt;
	}

	public void setSaleStartDt(String saleStartDt) {
		this.saleStartDt = saleStartDt;
	}

	public String getSaleEndDt() {
		return saleEndDt;
	}

	public void setSaleEndDt(String saleEndDt) {
		this.saleEndDt = saleEndDt;
	}

	public String getSaleYn() {
		return saleYn;
	}

	public void setSaleYn(String saleYn) {
		this.saleYn = saleYn;
	}

	public String getSimpleUwYn() {
		return simpleUwYn;
	}

	public void setSimpleUwYn(String simpleUwYn) {
		this.simpleUwYn = simpleUwYn;
	}

	public String getMrGenCd() {
		return mrGenCd;
	}

	public void setMrGenCd(String mrGenCd) {
		this.mrGenCd = mrGenCd;
	}

	public String getExemptDays() {
		return exemptDays;
	}

	public void setExemptDays(String exemptDays) {
		this.exemptDays = exemptDays;
	}

	public String getReduceDays() {
		return reduceDays;
	}

	public void setReduceDays(String reduceDays) {
		this.reduceDays = reduceDays;
	}

	public String getReduceRate() {
		return reduceRate;
	}

	public void setReduceRate(String reduceRate) {
		this.reduceRate = reduceRate;
	}

	public String getUwRuleVer() {
		return uwRuleVer;
	}

	public void setUwRuleVer(String uwRuleVer) {
		this.uwRuleVer = uwRuleVer;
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
