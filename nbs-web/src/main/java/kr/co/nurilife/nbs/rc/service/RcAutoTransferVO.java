package kr.co.nurilife.nbs.rc.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : RcAutoTransferVO.java
 * @Description : 자동이체 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.25     이정민         최초생성
 * @ 2024.02.12     박지영         CSR-2024-0235 권한 체크 추가
 * @ 2024.02.23     권혁진         CSR-2024-0557 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RcAutoTransferVO extends CmmDefaultVO {

	private static final long serialVersionUID = 343157156980547398L;

	/** 청약번호 */
	private String contNo;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 예금주 */
	private String depositorNm;

	/** 이체일 */
	private String transferDd;

	/** 동의일 */
	private String agreeDt;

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
	 * 예금주을(를) 반환한다.
	 * @return depositorNm
	 */
	public String getDepositorNm() {
		return depositorNm;
	}

	/**
	 * 예금주을(를) 설정한다.
	 * @param depositorNm
	 */
	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	/**
	 * 이체일을(를) 반환한다.
	 * @return transferDd
	 */
	public String getTransferDd() {
		return transferDd;
	}

	/**
	 * 이체일을(를) 설정한다.
	 * @param transferDd
	 */
	public void setTransferDd(String transferDd) {
		this.transferDd = transferDd;
	}

	/**
	 * 동의일을(를) 반환한다.
	 * @return agreeDt
	 */
	public String getAgreeDt() {
		return agreeDt;
	}

	/**
	 * 동의일을(를) 설정한다.
	 * @param agreeDt
	 */
	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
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
