package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaRiderAddVO.java
 * @Description : 특약중도부가 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     신미경         최초생성
 * @ 2019.12.03     최동욱         CSR-2019-0773 조회조건 추가
 * @ 2023.03.28     신미경         CSR-2023-0894 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaRiderAddVO extends CmmDefaultVO {

	private static final long serialVersionUID = 689173648841669457L;

	/** 증권번호 */
	private String contNo;

	/** 부가순번 */
	private String addSeq;

	/** 특약코드 */
	private String riderCd;

	/** 특약가입금액 */
	private String riderSa;

	/** 특약보험료 */
	private String riderPremium;

	/** 심사결과 */
	private String uwResultCd;

	/** 적용일 */
	private String applyDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 증권번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 증권번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 부가순번을(를) 반환한다.
	 * @return addSeq
	 */
	public String getAddSeq() {
		return addSeq;
	}

	/**
	 * 부가순번을(를) 설정한다.
	 * @param addSeq
	 */
	public void setAddSeq(String addSeq) {
		this.addSeq = addSeq;
	}

	/**
	 * 특약코드을(를) 반환한다.
	 * @return riderCd
	 */
	public String getRiderCd() {
		return riderCd;
	}

	/**
	 * 특약코드을(를) 설정한다.
	 * @param riderCd
	 */
	public void setRiderCd(String riderCd) {
		this.riderCd = riderCd;
	}

	/**
	 * 특약가입금액을(를) 반환한다.
	 * @return riderSa
	 */
	public String getRiderSa() {
		return riderSa;
	}

	/**
	 * 특약가입금액을(를) 설정한다.
	 * @param riderSa
	 */
	public void setRiderSa(String riderSa) {
		this.riderSa = riderSa;
	}

	/**
	 * 특약보험료을(를) 반환한다.
	 * @return riderPremium
	 */
	public String getRiderPremium() {
		return riderPremium;
	}

	/**
	 * 특약보험료을(를) 설정한다.
	 * @param riderPremium
	 */
	public void setRiderPremium(String riderPremium) {
		this.riderPremium = riderPremium;
	}

	/**
	 * 심사결과을(를) 반환한다.
	 * @return uwResultCd
	 */
	public String getUwResultCd() {
		return uwResultCd;
	}

	/**
	 * 심사결과을(를) 설정한다.
	 * @param uwResultCd
	 */
	public void setUwResultCd(String uwResultCd) {
		this.uwResultCd = uwResultCd;
	}

	/**
	 * 적용일을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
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
