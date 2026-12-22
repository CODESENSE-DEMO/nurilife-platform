package kr.co.nurilife.cpt.py.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyAutoTransferVO.java
 * @Description : 자동이체신청 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     윤태식         최초생성
 * @ 2019.06.20     임재현         CSR-2019-0103 페이징 오류 수정
 * @ 2022.11.11     이정민         CSR-2022-0393 조회조건 추가
 * @ 2022.11.12     황보람         CSR-2022-0101 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyAutoTransferVO extends CmmDefaultVO {

	private static final long serialVersionUID = 986875987282301842L;

	/** 이체신청번호 */
	private String autoTransferNo;

	/** 계약번호 */
	private String contNo;

	/** 예금주명 */
	private String depositorNm;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 이체일 */
	private String transferDay;

	/** 신청일자 */
	private String reqDt;

	/** 적용일자 */
	private String applyDt;

	/** 동의자료등록여부 */
	private String agreeFileYn;

	/** 등록결과 */
	private String resultCd;

	/** 상태 */
	private String statCd;

	/** 처리자 */
	private String procUserId;

	/** 비고 */
	private String rmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 이체신청번호을(를) 반환한다.
	 * @return autoTransferNo
	 */
	public String getAutoTransferNo() {
		return autoTransferNo;
	}

	/**
	 * 이체신청번호을(를) 설정한다.
	 * @param autoTransferNo
	 */
	public void setAutoTransferNo(String autoTransferNo) {
		this.autoTransferNo = autoTransferNo;
	}

	/**
	 * 계약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 계약번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 예금주명을(를) 반환한다.
	 * @return depositorNm
	 */
	public String getDepositorNm() {
		return depositorNm;
	}

	/**
	 * 예금주명을(를) 설정한다.
	 * @param depositorNm
	 */
	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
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
	 * 이체일을(를) 반환한다.
	 * @return transferDay
	 */
	public String getTransferDay() {
		return transferDay;
	}

	/**
	 * 이체일을(를) 설정한다.
	 * @param transferDay
	 */
	public void setTransferDay(String transferDay) {
		this.transferDay = transferDay;
	}

	/**
	 * 신청일자을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 신청일자을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 적용일자을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일자을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 동의자료등록여부을(를) 반환한다.
	 * @return agreeFileYn
	 */
	public String getAgreeFileYn() {
		return agreeFileYn;
	}

	/**
	 * 동의자료등록여부을(를) 설정한다.
	 * @param agreeFileYn
	 */
	public void setAgreeFileYn(String agreeFileYn) {
		this.agreeFileYn = agreeFileYn;
	}

	/**
	 * 등록결과을(를) 반환한다.
	 * @return resultCd
	 */
	public String getResultCd() {
		return resultCd;
	}

	/**
	 * 등록결과을(를) 설정한다.
	 * @param resultCd
	 */
	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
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
	 * 처리자을(를) 반환한다.
	 * @return procUserId
	 */
	public String getProcUserId() {
		return procUserId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param procUserId
	 */
	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	/**
	 * 비고을(를) 반환한다.
	 * @return rmkCn
	 */
	public String getRmkCn() {
		return rmkCn;
	}

	/**
	 * 비고을(를) 설정한다.
	 * @param rmkCn
	 */
	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
