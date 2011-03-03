package kr.co.nurilife.nbs.pd.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdRiderVO.java
 * @Description : 특약 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     윤태식         최초생성
 * @ 2014.05.28     박지영         CSR-2014-0193 운영 오류 수정
 * @ 2014.11.10     윤태식         CSR-2014-0046 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PdRiderVO extends CmmDefaultVO {

	private static final long serialVersionUID = 579680204279996335L;

	/** 특약코드 */
	private String riderCd;

	/** 특약명 */
	private String riderNm;

	/** 특약유형 */
	private String riderTypeCd;

	/** 최소가입금액 */
	private String minSumAssured;

	/** 최대가입금액 */
	private String maxSumAssured;

	/** 면책일수 */
	private String exemptDays;

	/** 판매여부 */
	private String saleYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getRiderCd() {
		return riderCd;
	}

	public void setRiderCd(String riderCd) {
		this.riderCd = riderCd;
	}

	public String getRiderNm() {
		return riderNm;
	}

	public void setRiderNm(String riderNm) {
		this.riderNm = riderNm;
	}

	public String getRiderTypeCd() {
		return riderTypeCd;
	}

	public void setRiderTypeCd(String riderTypeCd) {
		this.riderTypeCd = riderTypeCd;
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

	public String getExemptDays() {
		return exemptDays;
	}

	public void setExemptDays(String exemptDays) {
		this.exemptDays = exemptDays;
	}

	public String getSaleYn() {
		return saleYn;
	}

	public void setSaleYn(String saleYn) {
		this.saleYn = saleYn;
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
