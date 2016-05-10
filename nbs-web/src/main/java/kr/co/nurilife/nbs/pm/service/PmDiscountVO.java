package kr.co.nurilife.nbs.pm.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PmDiscountVO.java
 * @Description : 할인 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.23     신미경         최초생성
 * @ 2017.01.02     김성훈         CSR-2017-0554 개인정보 마스킹 적용
 * @ 2017.09.18     최동욱         CSR-2017-0828 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PmDiscountVO extends CmmDefaultVO {

	private static final long serialVersionUID = 427210379153467334L;

	/** 상품코드 */
	private String prodCd;

	/** 할인코드 */
	private String discCd;

	/** 할인명 */
	private String discNm;

	/** 할인유형 */
	private String discTypeCd;

	/** 할인율 */
	private String discRate;

	/** 조건최소금액 */
	private String condMinAmt;

	/** 적용시작일 */
	private String applyStartDt;

	/** 적용종료일 */
	private String applyEndDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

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
	 * 할인코드을(를) 반환한다.
	 * @return discCd
	 */
	public String getDiscCd() {
		return discCd;
	}

	/**
	 * 할인코드을(를) 설정한다.
	 * @param discCd
	 */
	public void setDiscCd(String discCd) {
		this.discCd = discCd;
	}

	/**
	 * 할인명을(를) 반환한다.
	 * @return discNm
	 */
	public String getDiscNm() {
		return discNm;
	}

	/**
	 * 할인명을(를) 설정한다.
	 * @param discNm
	 */
	public void setDiscNm(String discNm) {
		this.discNm = discNm;
	}

	/**
	 * 할인유형을(를) 반환한다.
	 * @return discTypeCd
	 */
	public String getDiscTypeCd() {
		return discTypeCd;
	}

	/**
	 * 할인유형을(를) 설정한다.
	 * @param discTypeCd
	 */
	public void setDiscTypeCd(String discTypeCd) {
		this.discTypeCd = discTypeCd;
	}

	/**
	 * 할인율을(를) 반환한다.
	 * @return discRate
	 */
	public String getDiscRate() {
		return discRate;
	}

	/**
	 * 할인율을(를) 설정한다.
	 * @param discRate
	 */
	public void setDiscRate(String discRate) {
		this.discRate = discRate;
	}

	/**
	 * 조건최소금액을(를) 반환한다.
	 * @return condMinAmt
	 */
	public String getCondMinAmt() {
		return condMinAmt;
	}

	/**
	 * 조건최소금액을(를) 설정한다.
	 * @param condMinAmt
	 */
	public void setCondMinAmt(String condMinAmt) {
		this.condMinAmt = condMinAmt;
	}

	/**
	 * 적용시작일을(를) 반환한다.
	 * @return applyStartDt
	 */
	public String getApplyStartDt() {
		return applyStartDt;
	}

	/**
	 * 적용시작일을(를) 설정한다.
	 * @param applyStartDt
	 */
	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
	}

	/**
	 * 적용종료일을(를) 반환한다.
	 * @return applyEndDt
	 */
	public String getApplyEndDt() {
		return applyEndDt;
	}

	/**
	 * 적용종료일을(를) 설정한다.
	 * @param applyEndDt
	 */
	public void setApplyEndDt(String applyEndDt) {
		this.applyEndDt = applyEndDt;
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
