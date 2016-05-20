package kr.co.nurilife.nbs.rc.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : RcRefundVO.java
 * @Description : 환급 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     한승우         최초생성
 * @ 2024.06.20     서준호         CSR-2024-0878 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RcRefundVO extends CmmDefaultVO {

	private static final long serialVersionUID = 557380580729451918L;

	/** 청약번호 */
	private String contNo;

	/** 환급순번 */
	private String refundSeq;

	/** 환급유형 */
	private String refundTypeCd;

	/** 환급금액 */
	private String refundAmt;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 환급일 */
	private String refundDt;

	/** 상태 */
	private String statCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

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
	 * 환급순번을(를) 반환한다.
	 * @return refundSeq
	 */
	public String getRefundSeq() {
		return refundSeq;
	}

	/**
	 * 환급순번을(를) 설정한다.
	 * @param refundSeq
	 */
	public void setRefundSeq(String refundSeq) {
		this.refundSeq = refundSeq;
	}

	/**
	 * 환급유형을(를) 반환한다.
	 * @return refundTypeCd
	 */
	public String getRefundTypeCd() {
		return refundTypeCd;
	}

	/**
	 * 환급유형을(를) 설정한다.
	 * @param refundTypeCd
	 */
	public void setRefundTypeCd(String refundTypeCd) {
		this.refundTypeCd = refundTypeCd;
	}

	/**
	 * 환급금액을(를) 반환한다.
	 * @return refundAmt
	 */
	public String getRefundAmt() {
		return refundAmt;
	}

	/**
	 * 환급금액을(를) 설정한다.
	 * @param refundAmt
	 */
	public void setRefundAmt(String refundAmt) {
		this.refundAmt = refundAmt;
	}

	/**
	 * 은행코드을(를) 반환한다.
	 * @return bankCd
	 */
	public String getBankCd() {
		return bankCd;
	}

	/**
	 * 은행코드을(를) 설정한다.
	 * @param bankCd
	 */
	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	/**
	 * 계좌번호을(를) 반환한다.
	 * @return acctNo
	 */
	public String getAcctNo() {
		return acctNo;
	}

	/**
	 * 계좌번호을(를) 설정한다.
	 * @param acctNo
	 */
	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	/**
	 * 환급일을(를) 반환한다.
	 * @return refundDt
	 */
	public String getRefundDt() {
		return refundDt;
	}

	/**
	 * 환급일을(를) 설정한다.
	 * @param refundDt
	 */
	public void setRefundDt(String refundDt) {
		this.refundDt = refundDt;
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
