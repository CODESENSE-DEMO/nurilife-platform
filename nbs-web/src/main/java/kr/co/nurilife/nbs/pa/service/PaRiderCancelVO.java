package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaRiderCancelVO.java
 * @Description : 특약해지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.17     장혜린         최초생성
 * @ 2019.12.03     강민호         CSR-2019-0743 운영 오류 수정
 * @ 2022.08.01     최동욱         CSR-2022-0751 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaRiderCancelVO extends CmmDefaultVO {

	private static final long serialVersionUID = 907592951145451773L;

	/** 증권번호 */
	private String contNo;

	/** 해지순번 */
	private String cancelSeq;

	/** 특약코드 */
	private String riderCd;

	/** 해지환급금 */
	private String refundAmt;

	/** 해지사유 */
	private String cancelReasonCd;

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
	 * 해지순번을(를) 반환한다.
	 * @return cancelSeq
	 */
	public String getCancelSeq() {
		return cancelSeq;
	}

	/**
	 * 해지순번을(를) 설정한다.
	 * @param cancelSeq
	 */
	public void setCancelSeq(String cancelSeq) {
		this.cancelSeq = cancelSeq;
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
	 * 해지환급금을(를) 반환한다.
	 * @return refundAmt
	 */
	public String getRefundAmt() {
		return refundAmt;
	}

	/**
	 * 해지환급금을(를) 설정한다.
	 * @param refundAmt
	 */
	public void setRefundAmt(String refundAmt) {
		this.refundAmt = refundAmt;
	}

	/**
	 * 해지사유을(를) 반환한다.
	 * @return cancelReasonCd
	 */
	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	/**
	 * 해지사유을(를) 설정한다.
	 * @param cancelReasonCd
	 */
	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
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
