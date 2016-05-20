package kr.co.nurilife.nbs.rc.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : RcReceiptVO.java
 * @Description : 수납 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     장혜린         최초생성
 * @ 2018.10.01     최동욱         CSR-2018-0577 권한 체크 추가
 * @ 2018.12.02     최동욱         CSR-2018-0895 차세대 전환 대응
 * @ 2021.08.13     신미경         CSR-2021-0434 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RcReceiptVO extends CmmDefaultVO {

	private static final long serialVersionUID = 311076975107063477L;

	/** 청약번호 */
	private String contNo;

	/** 수납순번 */
	private String rcptSeq;

	/** 수납유형 */
	private String rcptTypeCd;

	/** 수납금액 */
	private String rcptAmt;

	/** 수납일 */
	private String rcptDt;

	/** 납입회차 */
	private String payTimes;

	/** 수납방법 */
	private String rcptMethodCd;

	/** 취소여부 */
	private String cancelYn;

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
	 * 수납순번을(를) 반환한다.
	 * @return rcptSeq
	 */
	public String getRcptSeq() {
		return rcptSeq;
	}

	/**
	 * 수납순번을(를) 설정한다.
	 * @param rcptSeq
	 */
	public void setRcptSeq(String rcptSeq) {
		this.rcptSeq = rcptSeq;
	}

	/**
	 * 수납유형을(를) 반환한다.
	 * @return rcptTypeCd
	 */
	public String getRcptTypeCd() {
		return rcptTypeCd;
	}

	/**
	 * 수납유형을(를) 설정한다.
	 * @param rcptTypeCd
	 */
	public void setRcptTypeCd(String rcptTypeCd) {
		this.rcptTypeCd = rcptTypeCd;
	}

	/**
	 * 수납금액을(를) 반환한다.
	 * @return rcptAmt
	 */
	public String getRcptAmt() {
		return rcptAmt;
	}

	/**
	 * 수납금액을(를) 설정한다.
	 * @param rcptAmt
	 */
	public void setRcptAmt(String rcptAmt) {
		this.rcptAmt = rcptAmt;
	}

	/**
	 * 수납일을(를) 반환한다.
	 * @return rcptDt
	 */
	public String getRcptDt() {
		return rcptDt;
	}

	/**
	 * 수납일을(를) 설정한다.
	 * @param rcptDt
	 */
	public void setRcptDt(String rcptDt) {
		this.rcptDt = rcptDt;
	}

	/**
	 * 납입회차을(를) 반환한다.
	 * @return payTimes
	 */
	public String getPayTimes() {
		return payTimes;
	}

	/**
	 * 납입회차을(를) 설정한다.
	 * @param payTimes
	 */
	public void setPayTimes(String payTimes) {
		this.payTimes = payTimes;
	}

	/**
	 * 수납방법을(를) 반환한다.
	 * @return rcptMethodCd
	 */
	public String getRcptMethodCd() {
		return rcptMethodCd;
	}

	/**
	 * 수납방법을(를) 설정한다.
	 * @param rcptMethodCd
	 */
	public void setRcptMethodCd(String rcptMethodCd) {
		this.rcptMethodCd = rcptMethodCd;
	}

	/**
	 * 취소여부을(를) 반환한다.
	 * @return cancelYn
	 */
	public String getCancelYn() {
		return cancelYn;
	}

	/**
	 * 취소여부을(를) 설정한다.
	 * @param cancelYn
	 */
	public void setCancelYn(String cancelYn) {
		this.cancelYn = cancelYn;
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
