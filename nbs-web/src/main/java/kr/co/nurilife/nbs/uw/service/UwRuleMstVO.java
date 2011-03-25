package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwRuleMstVO.java
 * @Description : 심사룰마스터 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.06     윤태식         최초생성
 * @ 2012.06.23     강민호         CSR-2012-0680 검색조건 기본값 변경
 * @ 2013.11.11     신미경         CSR-2013-0579 예외처리 보완
 * @ 2023.04.24     조은비         CSR-2023-0509 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwRuleMstVO extends CmmDefaultVO {

	private static final long serialVersionUID = 191918759815434198L;

	/** 룰버전 */
	private String ruleVer;

	/** 룰ID */
	private String ruleId;

	/** 룰명 */
	private String ruleNm;

	/** 적용상품분류 */
	private String prodCatCd;

	/** 룰유형 */
	private String ruleTypeCd;

	/** 파라미터1 */
	private String paramVal1;

	/** 파라미터2 */
	private String paramVal2;

	/** 사용여부 */
	private String useAt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getRuleVer() {
		return ruleVer;
	}

	public void setRuleVer(String ruleVer) {
		this.ruleVer = ruleVer;
	}

	public String getRuleId() {
		return ruleId;
	}

	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}

	public String getRuleNm() {
		return ruleNm;
	}

	public void setRuleNm(String ruleNm) {
		this.ruleNm = ruleNm;
	}

	public String getProdCatCd() {
		return prodCatCd;
	}

	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

	public String getRuleTypeCd() {
		return ruleTypeCd;
	}

	public void setRuleTypeCd(String ruleTypeCd) {
		this.ruleTypeCd = ruleTypeCd;
	}

	public String getParamVal1() {
		return paramVal1;
	}

	public void setParamVal1(String paramVal1) {
		this.paramVal1 = paramVal1;
	}

	public String getParamVal2() {
		return paramVal2;
	}

	public void setParamVal2(String paramVal2) {
		this.paramVal2 = paramVal2;
	}

	public String getUseAt() {
		return useAt;
	}

	public void setUseAt(String useAt) {
		this.useAt = useAt;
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
