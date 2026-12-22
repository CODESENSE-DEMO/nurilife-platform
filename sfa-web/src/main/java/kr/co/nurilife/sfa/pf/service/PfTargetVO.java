package kr.co.nurilife.sfa.pf.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetVO.java
 * @Description : 영업목표 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     임재현         최초생성
 * @ 2023.09.10     서준호         CSR-2023-0466 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfTargetVO extends CmmDefaultVO {

	private static final long serialVersionUID = 262907901893740981L;

	/** 목표번호 */
	private String targetNo;

	/** 목표년월 */
	private String targetYm;

	/** 조직코드 */
	private String orgCd;

	/** 조직명 */
	private String orgNm;

	/** 목표유형 */
	private String targetTypeCd;

	/** 목표건수 */
	private String targetCnt;

	/** 목표금액 */
	private String targetAmt;

	/** 실적건수 */
	private String resultCnt;

	/** 실적금액 */
	private String resultAmt;

	/** 기준일자 */
	private String baseDt;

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
	 * 목표번호을(를) 반환한다.
	 * @return targetNo
	 */
	public String getTargetNo() {
		return targetNo;
	}

	/**
	 * 목표번호을(를) 설정한다.
	 * @param targetNo
	 */
	public void setTargetNo(String targetNo) {
		this.targetNo = targetNo;
	}

	/**
	 * 목표년월을(를) 반환한다.
	 * @return targetYm
	 */
	public String getTargetYm() {
		return targetYm;
	}

	/**
	 * 목표년월을(를) 설정한다.
	 * @param targetYm
	 */
	public void setTargetYm(String targetYm) {
		this.targetYm = targetYm;
	}

	/**
	 * 조직코드을(를) 반환한다.
	 * @return orgCd
	 */
	public String getOrgCd() {
		return orgCd;
	}

	/**
	 * 조직코드을(를) 설정한다.
	 * @param orgCd
	 */
	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	/**
	 * 조직명을(를) 반환한다.
	 * @return orgNm
	 */
	public String getOrgNm() {
		return orgNm;
	}

	/**
	 * 조직명을(를) 설정한다.
	 * @param orgNm
	 */
	public void setOrgNm(String orgNm) {
		this.orgNm = orgNm;
	}

	/**
	 * 목표유형을(를) 반환한다.
	 * @return targetTypeCd
	 */
	public String getTargetTypeCd() {
		return targetTypeCd;
	}

	/**
	 * 목표유형을(를) 설정한다.
	 * @param targetTypeCd
	 */
	public void setTargetTypeCd(String targetTypeCd) {
		this.targetTypeCd = targetTypeCd;
	}

	/**
	 * 목표건수을(를) 반환한다.
	 * @return targetCnt
	 */
	public String getTargetCnt() {
		return targetCnt;
	}

	/**
	 * 목표건수을(를) 설정한다.
	 * @param targetCnt
	 */
	public void setTargetCnt(String targetCnt) {
		this.targetCnt = targetCnt;
	}

	/**
	 * 목표금액을(를) 반환한다.
	 * @return targetAmt
	 */
	public String getTargetAmt() {
		return targetAmt;
	}

	/**
	 * 목표금액을(를) 설정한다.
	 * @param targetAmt
	 */
	public void setTargetAmt(String targetAmt) {
		this.targetAmt = targetAmt;
	}

	/**
	 * 실적건수을(를) 반환한다.
	 * @return resultCnt
	 */
	public String getResultCnt() {
		return resultCnt;
	}

	/**
	 * 실적건수을(를) 설정한다.
	 * @param resultCnt
	 */
	public void setResultCnt(String resultCnt) {
		this.resultCnt = resultCnt;
	}

	/**
	 * 실적금액을(를) 반환한다.
	 * @return resultAmt
	 */
	public String getResultAmt() {
		return resultAmt;
	}

	/**
	 * 실적금액을(를) 설정한다.
	 * @param resultAmt
	 */
	public void setResultAmt(String resultAmt) {
		this.resultAmt = resultAmt;
	}

	/**
	 * 기준일자을(를) 반환한다.
	 * @return baseDt
	 */
	public String getBaseDt() {
		return baseDt;
	}

	/**
	 * 기준일자을(를) 설정한다.
	 * @param baseDt
	 */
	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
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
