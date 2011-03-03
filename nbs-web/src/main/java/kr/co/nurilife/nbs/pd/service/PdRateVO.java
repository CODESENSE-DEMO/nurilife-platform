package kr.co.nurilife.nbs.pd.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdRateVO.java
 * @Description : 보험료율 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     한승우         최초생성
 * @ 2018.12.18     김성훈         CSR-2018-0115 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PdRateVO extends CmmDefaultVO {

	private static final long serialVersionUID = 573835133190466773L;

	/** 상품코드 */
	private String prodCd;

	/** 성별 */
	private String sexCd;

	/** 보험나이 */
	private String insAge;

	/** 납입기간 */
	private String payTermYy;

	/** 보험기간 */
	private String insTermYy;

	/** 요율 */
	private String rate;

	/** 적용시작일 */
	private String applyStartDt;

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

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getInsAge() {
		return insAge;
	}

	public void setInsAge(String insAge) {
		this.insAge = insAge;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getApplyStartDt() {
		return applyStartDt;
	}

	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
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
