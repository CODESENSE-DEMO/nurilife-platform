package kr.co.nurilife.cpt.my.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyCertIssueVO.java
 * @Description : 증명서발급 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     오지은         최초생성
 * @ 2020.11.07     최동욱         CSR-2020-0330 컬럼 추가에 따른 수정
 * @ 2022.11.27     강민호         CSR-2022-0371 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MyCertIssueVO extends CmmDefaultVO {

	private static final long serialVersionUID = 602466242899974807L;

	/** 발급번호 */
	private String certNo;

	/** 계약번호 */
	private String contNo;

	/** 회원명 */
	private String memberNm;

	/** 증명서종류 */
	private String certTypeCd;

	/** 발급일자 */
	private String issueDt;

	/** 발급부수 */
	private String issueCnt;

	/** 유효기한일자 */
	private String expireDt;

	/** 제출처명 */
	private String submitOrgNm;

	/** 영문여부 */
	private String englishYn;

	/** 수수료금액 */
	private String feeAmt;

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
	 * 발급번호을(를) 반환한다.
	 * @return certNo
	 */
	public String getCertNo() {
		return certNo;
	}

	/**
	 * 발급번호을(를) 설정한다.
	 * @param certNo
	 */
	public void setCertNo(String certNo) {
		this.certNo = certNo;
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
	 * 증명서종류을(를) 반환한다.
	 * @return certTypeCd
	 */
	public String getCertTypeCd() {
		return certTypeCd;
	}

	/**
	 * 증명서종류을(를) 설정한다.
	 * @param certTypeCd
	 */
	public void setCertTypeCd(String certTypeCd) {
		this.certTypeCd = certTypeCd;
	}

	/**
	 * 발급일자을(를) 반환한다.
	 * @return issueDt
	 */
	public String getIssueDt() {
		return issueDt;
	}

	/**
	 * 발급일자을(를) 설정한다.
	 * @param issueDt
	 */
	public void setIssueDt(String issueDt) {
		this.issueDt = issueDt;
	}

	/**
	 * 발급부수을(를) 반환한다.
	 * @return issueCnt
	 */
	public String getIssueCnt() {
		return issueCnt;
	}

	/**
	 * 발급부수을(를) 설정한다.
	 * @param issueCnt
	 */
	public void setIssueCnt(String issueCnt) {
		this.issueCnt = issueCnt;
	}

	/**
	 * 유효기한일자을(를) 반환한다.
	 * @return expireDt
	 */
	public String getExpireDt() {
		return expireDt;
	}

	/**
	 * 유효기한일자을(를) 설정한다.
	 * @param expireDt
	 */
	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	/**
	 * 제출처명을(를) 반환한다.
	 * @return submitOrgNm
	 */
	public String getSubmitOrgNm() {
		return submitOrgNm;
	}

	/**
	 * 제출처명을(를) 설정한다.
	 * @param submitOrgNm
	 */
	public void setSubmitOrgNm(String submitOrgNm) {
		this.submitOrgNm = submitOrgNm;
	}

	/**
	 * 영문여부을(를) 반환한다.
	 * @return englishYn
	 */
	public String getEnglishYn() {
		return englishYn;
	}

	/**
	 * 영문여부을(를) 설정한다.
	 * @param englishYn
	 */
	public void setEnglishYn(String englishYn) {
		this.englishYn = englishYn;
	}

	/**
	 * 수수료금액을(를) 반환한다.
	 * @return feeAmt
	 */
	public String getFeeAmt() {
		return feeAmt;
	}

	/**
	 * 수수료금액을(를) 설정한다.
	 * @param feeAmt
	 */
	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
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
