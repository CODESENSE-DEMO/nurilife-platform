package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqSurrenderReqVO.java
 * @Description : 해약신청 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     강민호         최초생성
 * @ 2021.02.13     임재현         CSR-2021-0860 정렬순서 변경
 * @ 2022.04.21     김성훈         CSR-2022-0483 예외처리 보완
 * @ 2023.11.27     김성훈         CSR-2023-0886 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqSurrenderReqVO extends CmmDefaultVO {

	private static final long serialVersionUID = 143326848771807491L;

	/** 해약신청번호 */
	private String surrReqNo;

	/** 계약번호 */
	private String contNo;

	/** 회원명 */
	private String memberNm;

	/** 신청일자 */
	private String reqDt;

	/** 해약구분 */
	private String surrTypeCd;

	/** 해약사유 */
	private String reasonCd;

	/** 환급금액 */
	private String surrenderAmt;

	/** 원천세금액 */
	private String taxAmt;

	/** 지급예정일자 */
	private String payDueDt;

	/** 유지권유동의여부 */
	private String retentionYn;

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
	 * 해약신청번호을(를) 반환한다.
	 * @return surrReqNo
	 */
	public String getSurrReqNo() {
		return surrReqNo;
	}

	/**
	 * 해약신청번호을(를) 설정한다.
	 * @param surrReqNo
	 */
	public void setSurrReqNo(String surrReqNo) {
		this.surrReqNo = surrReqNo;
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
	 * 회원명을(를) 반환한다.
	 * @return memberNm
	 */
	public String getMemberNm() {
		return memberNm;
	}

	/**
	 * 회원명을(를) 설정한다.
	 * @param memberNm
	 */
	public void setMemberNm(String memberNm) {
		this.memberNm = memberNm;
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
	 * 해약구분을(를) 반환한다.
	 * @return surrTypeCd
	 */
	public String getSurrTypeCd() {
		return surrTypeCd;
	}

	/**
	 * 해약구분을(를) 설정한다.
	 * @param surrTypeCd
	 */
	public void setSurrTypeCd(String surrTypeCd) {
		this.surrTypeCd = surrTypeCd;
	}

	/**
	 * 해약사유을(를) 반환한다.
	 * @return reasonCd
	 */
	public String getReasonCd() {
		return reasonCd;
	}

	/**
	 * 해약사유을(를) 설정한다.
	 * @param reasonCd
	 */
	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
	}

	/**
	 * 환급금액을(를) 반환한다.
	 * @return surrenderAmt
	 */
	public String getSurrenderAmt() {
		return surrenderAmt;
	}

	/**
	 * 환급금액을(를) 설정한다.
	 * @param surrenderAmt
	 */
	public void setSurrenderAmt(String surrenderAmt) {
		this.surrenderAmt = surrenderAmt;
	}

	/**
	 * 원천세금액을(를) 반환한다.
	 * @return taxAmt
	 */
	public String getTaxAmt() {
		return taxAmt;
	}

	/**
	 * 원천세금액을(를) 설정한다.
	 * @param taxAmt
	 */
	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
	}

	/**
	 * 지급예정일자을(를) 반환한다.
	 * @return payDueDt
	 */
	public String getPayDueDt() {
		return payDueDt;
	}

	/**
	 * 지급예정일자을(를) 설정한다.
	 * @param payDueDt
	 */
	public void setPayDueDt(String payDueDt) {
		this.payDueDt = payDueDt;
	}

	/**
	 * 유지권유동의여부을(를) 반환한다.
	 * @return retentionYn
	 */
	public String getRetentionYn() {
		return retentionYn;
	}

	/**
	 * 유지권유동의여부을(를) 설정한다.
	 * @param retentionYn
	 */
	public void setRetentionYn(String retentionYn) {
		this.retentionYn = retentionYn;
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
