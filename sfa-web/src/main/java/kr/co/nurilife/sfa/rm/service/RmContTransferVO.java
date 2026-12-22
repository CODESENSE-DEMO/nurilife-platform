package kr.co.nurilife.sfa.rm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferVO.java
 * @Description : 계약이관 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     이정민         최초생성
 * @ 2017.09.09     황보람         CSR-2017-0875 금감원 지적사항 반영
 * @ 2024.01.14     조은비         CSR-2024-0639 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmContTransferVO extends CmmDefaultVO {

	private static final long serialVersionUID = 250032551761828951L;

	/** 이관번호 */
	private String contTransferNo;

	/** 이전설계사 */
	private String fromAgentCd;

	/** 인수설계사 */
	private String toAgentCd;

	/** 이관일자 */
	private String transferDt;

	/** 이관사유 */
	private String reasonCd;

	/** 이관계약건수 */
	private String contCnt;

	/** 이관보험료금액 */
	private String premAmt;

	/** 고객동의여부 */
	private String custAgreeYn;

	/** 안내일자 */
	private String noticeDt;

	/** 이관명 */
	private String transferNm;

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
	 * 이전설계사을(를) 반환한다.
	 * @return fromAgentCd
	 */
	public String getFromAgentCd() {
		return fromAgentCd;
	}

	/**
	 * 이전설계사을(를) 설정한다.
	 * @param fromAgentCd
	 */
	public void setFromAgentCd(String fromAgentCd) {
		this.fromAgentCd = fromAgentCd;
	}

	/**
	 * 인수설계사을(를) 반환한다.
	 * @return toAgentCd
	 */
	public String getToAgentCd() {
		return toAgentCd;
	}

	/**
	 * 인수설계사을(를) 설정한다.
	 * @param toAgentCd
	 */
	public void setToAgentCd(String toAgentCd) {
		this.toAgentCd = toAgentCd;
	}

	/**
	 * 이관일자을(를) 반환한다.
	 * @return transferDt
	 */
	public String getTransferDt() {
		return transferDt;
	}

	/**
	 * 이관일자을(를) 설정한다.
	 * @param transferDt
	 */
	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	/**
	 * 이관사유을(를) 반환한다.
	 * @return reasonCd
	 */
	public String getReasonCd() {
		return reasonCd;
	}

	/**
	 * 이관사유을(를) 설정한다.
	 * @param reasonCd
	 */
	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
	}

	/**
	 * 이관계약건수을(를) 반환한다.
	 * @return contCnt
	 */
	public String getContCnt() {
		return contCnt;
	}

	/**
	 * 이관계약건수을(를) 설정한다.
	 * @param contCnt
	 */
	public void setContCnt(String contCnt) {
		this.contCnt = contCnt;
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
	 * 고객동의여부을(를) 반환한다.
	 * @return custAgreeYn
	 */
	public String getCustAgreeYn() {
		return custAgreeYn;
	}

	/**
	 * 고객동의여부을(를) 설정한다.
	 * @param custAgreeYn
	 */
	public void setCustAgreeYn(String custAgreeYn) {
		this.custAgreeYn = custAgreeYn;
	}

	/**
	 * 안내일자을(를) 반환한다.
	 * @return noticeDt
	 */
	public String getNoticeDt() {
		return noticeDt;
	}

	/**
	 * 안내일자을(를) 설정한다.
	 * @param noticeDt
	 */
	public void setNoticeDt(String noticeDt) {
		this.noticeDt = noticeDt;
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
