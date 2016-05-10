package kr.co.nurilife.nbs.pm.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PmCalcHistVO.java
 * @Description : 보험료계산이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     장혜린         최초생성
 * @ 2019.02.13     신미경         CSR-2019-0062 예외처리 보완
 * @ 2019.11.02     박지영         CSR-2019-0900 검색조건 기본값 변경
 * @ 2021.10.11     정수진         CSR-2021-0765 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PmCalcHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 213172336285321329L;

	/** 계산순번 */
	private String calcSeq;

	/** 청약번호 */
	private String contNo;

	/** 상품코드 */
	private String prodCd;

	/** 보험나이 */
	private String insAge;

	/** 성별 */
	private String sexCd;

	/** 가입금액 */
	private String sumAssured;

	/** 기본보험료 */
	private String basePremium;

	/** 할인액 */
	private String discAmt;

	/** 할증액 */
	private String extraAmt;

	/** 최종보험료 */
	private String finalPremium;

	/** 계산일시 */
	private String calcDt;

	/** 계산자 */
	private String calcUserId;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 계산순번을(를) 반환한다.
	 * @return calcSeq
	 */
	public String getCalcSeq() {
		return calcSeq;
	}

	/**
	 * 계산순번을(를) 설정한다.
	 * @param calcSeq
	 */
	public void setCalcSeq(String calcSeq) {
		this.calcSeq = calcSeq;
	}

	/**
	 * 청약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 청약번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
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
	 * 보험나이을(를) 반환한다.
	 * @return insAge
	 */
	public String getInsAge() {
		return insAge;
	}

	/**
	 * 보험나이을(를) 설정한다.
	 * @param insAge
	 */
	public void setInsAge(String insAge) {
		this.insAge = insAge;
	}

	/**
	 * 성별을(를) 반환한다.
	 * @return sexCd
	 */
	public String getSexCd() {
		return sexCd;
	}

	/**
	 * 성별을(를) 설정한다.
	 * @param sexCd
	 */
	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	/**
	 * 가입금액을(를) 반환한다.
	 * @return sumAssured
	 */
	public String getSumAssured() {
		return sumAssured;
	}

	/**
	 * 가입금액을(를) 설정한다.
	 * @param sumAssured
	 */
	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	/**
	 * 기본보험료을(를) 반환한다.
	 * @return basePremium
	 */
	public String getBasePremium() {
		return basePremium;
	}

	/**
	 * 기본보험료을(를) 설정한다.
	 * @param basePremium
	 */
	public void setBasePremium(String basePremium) {
		this.basePremium = basePremium;
	}

	/**
	 * 할인액을(를) 반환한다.
	 * @return discAmt
	 */
	public String getDiscAmt() {
		return discAmt;
	}

	/**
	 * 할인액을(를) 설정한다.
	 * @param discAmt
	 */
	public void setDiscAmt(String discAmt) {
		this.discAmt = discAmt;
	}

	/**
	 * 할증액을(를) 반환한다.
	 * @return extraAmt
	 */
	public String getExtraAmt() {
		return extraAmt;
	}

	/**
	 * 할증액을(를) 설정한다.
	 * @param extraAmt
	 */
	public void setExtraAmt(String extraAmt) {
		this.extraAmt = extraAmt;
	}

	/**
	 * 최종보험료을(를) 반환한다.
	 * @return finalPremium
	 */
	public String getFinalPremium() {
		return finalPremium;
	}

	/**
	 * 최종보험료을(를) 설정한다.
	 * @param finalPremium
	 */
	public void setFinalPremium(String finalPremium) {
		this.finalPremium = finalPremium;
	}

	/**
	 * 계산일시을(를) 반환한다.
	 * @return calcDt
	 */
	public String getCalcDt() {
		return calcDt;
	}

	/**
	 * 계산일시을(를) 설정한다.
	 * @param calcDt
	 */
	public void setCalcDt(String calcDt) {
		this.calcDt = calcDt;
	}

	/**
	 * 계산자을(를) 반환한다.
	 * @return calcUserId
	 */
	public String getCalcUserId() {
		return calcUserId;
	}

	/**
	 * 계산자을(를) 설정한다.
	 * @param calcUserId
	 */
	public void setCalcUserId(String calcUserId) {
		this.calcUserId = calcUserId;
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
