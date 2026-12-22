package kr.co.nurilife.sfa.rm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferErrVO.java
 * @Description : 계약이관 오류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     권혁진         최초생성
 * @ 2021.02.21     이정민         CSR-2021-0606 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmContTransferErrVO extends CmmDefaultVO {

	private static final long serialVersionUID = 254821280710777616L;

	/** 이관번호 */
	private String contTransferNo;

	/** 오류순번 */
	private String errSeq;

	/** 이관명 */
	private String transferNm;

	/** 이관보험료금액 */
	private String premAmt;

	/** 오류코드 */
	private String errCd;

	/** 오류단계 */
	private String errStepCd;

	/** 오류명 */
	private String errNm;

	/** 오류내용 */
	private String errCn;

	/** 발생일시 */
	private String errDt;

	/** 재시도횟수 */
	private String retryCnt;

	/** 조치여부 */
	private String resolveYn;

	/** 조치자 */
	private String resolveUserId;

	/** 조치내용 */
	private String resolveCn;

	/** 조치일자 */
	private String resolveDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 이관번호을(를) 반환한다.
	 * @return contTransferNo
	 */
	public String getContTransferNo() {
		return contTransferNo;
	}

	/**
	 * 이관번호을(를) 설정한다.
	 * @param contTransferNo
	 */
	public void setContTransferNo(String contTransferNo) {
		this.contTransferNo = contTransferNo;
	}

	/**
	 * 오류순번을(를) 반환한다.
	 * @return errSeq
	 */
	public String getErrSeq() {
		return errSeq;
	}

	/**
	 * 오류순번을(를) 설정한다.
	 * @param errSeq
	 */
	public void setErrSeq(String errSeq) {
		this.errSeq = errSeq;
	}

	/**
	 * 이관명을(를) 반환한다.
	 * @return transferNm
	 */
	public String getTransferNm() {
		return transferNm;
	}

	/**
	 * 이관명을(를) 설정한다.
	 * @param transferNm
	 */
	public void setTransferNm(String transferNm) {
		this.transferNm = transferNm;
	}

	/**
	 * 이관보험료금액을(를) 반환한다.
	 * @return premAmt
	 */
	public String getPremAmt() {
		return premAmt;
	}

	/**
	 * 이관보험료금액을(를) 설정한다.
	 * @param premAmt
	 */
	public void setPremAmt(String premAmt) {
		this.premAmt = premAmt;
	}

	/**
	 * 오류코드을(를) 반환한다.
	 * @return errCd
	 */
	public String getErrCd() {
		return errCd;
	}

	/**
	 * 오류코드을(를) 설정한다.
	 * @param errCd
	 */
	public void setErrCd(String errCd) {
		this.errCd = errCd;
	}

	/**
	 * 오류단계을(를) 반환한다.
	 * @return errStepCd
	 */
	public String getErrStepCd() {
		return errStepCd;
	}

	/**
	 * 오류단계을(를) 설정한다.
	 * @param errStepCd
	 */
	public void setErrStepCd(String errStepCd) {
		this.errStepCd = errStepCd;
	}

	/**
	 * 오류명을(를) 반환한다.
	 * @return errNm
	 */
	public String getErrNm() {
		return errNm;
	}

	/**
	 * 오류명을(를) 설정한다.
	 * @param errNm
	 */
	public void setErrNm(String errNm) {
		this.errNm = errNm;
	}

	/**
	 * 오류내용을(를) 반환한다.
	 * @return errCn
	 */
	public String getErrCn() {
		return errCn;
	}

	/**
	 * 오류내용을(를) 설정한다.
	 * @param errCn
	 */
	public void setErrCn(String errCn) {
		this.errCn = errCn;
	}

	/**
	 * 발생일시을(를) 반환한다.
	 * @return errDt
	 */
	public String getErrDt() {
		return errDt;
	}

	/**
	 * 발생일시을(를) 설정한다.
	 * @param errDt
	 */
	public void setErrDt(String errDt) {
		this.errDt = errDt;
	}

	/**
	 * 재시도횟수을(를) 반환한다.
	 * @return retryCnt
	 */
	public String getRetryCnt() {
		return retryCnt;
	}

	/**
	 * 재시도횟수을(를) 설정한다.
	 * @param retryCnt
	 */
	public void setRetryCnt(String retryCnt) {
		this.retryCnt = retryCnt;
	}

	/**
	 * 조치여부을(를) 반환한다.
	 * @return resolveYn
	 */
	public String getResolveYn() {
		return resolveYn;
	}

	/**
	 * 조치여부을(를) 설정한다.
	 * @param resolveYn
	 */
	public void setResolveYn(String resolveYn) {
		this.resolveYn = resolveYn;
	}

	/**
	 * 조치자을(를) 반환한다.
	 * @return resolveUserId
	 */
	public String getResolveUserId() {
		return resolveUserId;
	}

	/**
	 * 조치자을(를) 설정한다.
	 * @param resolveUserId
	 */
	public void setResolveUserId(String resolveUserId) {
		this.resolveUserId = resolveUserId;
	}

	/**
	 * 조치내용을(를) 반환한다.
	 * @return resolveCn
	 */
	public String getResolveCn() {
		return resolveCn;
	}

	/**
	 * 조치내용을(를) 설정한다.
	 * @param resolveCn
	 */
	public void setResolveCn(String resolveCn) {
		this.resolveCn = resolveCn;
	}

	/**
	 * 조치일자을(를) 반환한다.
	 * @return resolveDt
	 */
	public String getResolveDt() {
		return resolveDt;
	}

	/**
	 * 조치일자을(를) 설정한다.
	 * @param resolveDt
	 */
	public void setResolveDt(String resolveDt) {
		this.resolveDt = resolveDt;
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
