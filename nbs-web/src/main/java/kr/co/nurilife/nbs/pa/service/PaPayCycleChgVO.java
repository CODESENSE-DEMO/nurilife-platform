package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaPayCycleChgVO.java
 * @Description : 납입주기변경 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.21     권혁진         최초생성
 * @ 2021.02.14     정수진         CSR-2021-0703 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaPayCycleChgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 921380180979124610L;

	/** 증권번호 */
	private String contNo;

	/** 변경순번 */
	private String chgSeq;

	/** 변경전주기 */
	private String befCycleCd;

	/** 변경후주기 */
	private String aftCycleCd;

	/** 변경전보험료 */
	private String befPremium;

	/** 변경후보험료 */
	private String aftPremium;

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
	 * 변경순번을(를) 반환한다.
	 * @return chgSeq
	 */
	public String getChgSeq() {
		return chgSeq;
	}

	/**
	 * 변경순번을(를) 설정한다.
	 * @param chgSeq
	 */
	public void setChgSeq(String chgSeq) {
		this.chgSeq = chgSeq;
	}

	/**
	 * 변경전주기을(를) 반환한다.
	 * @return befCycleCd
	 */
	public String getBefCycleCd() {
		return befCycleCd;
	}

	/**
	 * 변경전주기을(를) 설정한다.
	 * @param befCycleCd
	 */
	public void setBefCycleCd(String befCycleCd) {
		this.befCycleCd = befCycleCd;
	}

	/**
	 * 변경후주기을(를) 반환한다.
	 * @return aftCycleCd
	 */
	public String getAftCycleCd() {
		return aftCycleCd;
	}

	/**
	 * 변경후주기을(를) 설정한다.
	 * @param aftCycleCd
	 */
	public void setAftCycleCd(String aftCycleCd) {
		this.aftCycleCd = aftCycleCd;
	}

	/**
	 * 변경전보험료을(를) 반환한다.
	 * @return befPremium
	 */
	public String getBefPremium() {
		return befPremium;
	}

	/**
	 * 변경전보험료을(를) 설정한다.
	 * @param befPremium
	 */
	public void setBefPremium(String befPremium) {
		this.befPremium = befPremium;
	}

	/**
	 * 변경후보험료을(를) 반환한다.
	 * @return aftPremium
	 */
	public String getAftPremium() {
		return aftPremium;
	}

	/**
	 * 변경후보험료을(를) 설정한다.
	 * @param aftPremium
	 */
	public void setAftPremium(String aftPremium) {
		this.aftPremium = aftPremium;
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
