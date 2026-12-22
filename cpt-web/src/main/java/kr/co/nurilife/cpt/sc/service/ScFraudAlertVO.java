package kr.co.nurilife.cpt.sc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScFraudAlertVO.java
 * @Description : 이상거래탐지 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     권혁진         최초생성
 * @ 2022.09.03     이정민         CSR-2022-0107 성능 개선(인덱스 힌트 추가)
 * @ 2023.08.25     오지은         CSR-2023-0583 상품 개정 반영
 * @ 2024.04.22     신미경         CSR-2024-0230 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ScFraudAlertVO extends CmmDefaultVO {

	private static final long serialVersionUID = 286573793351745748L;

	/** 탐지번호 */
	private String alertNo;

	/** 회원번호 */
	private String memberNo;

	/** 회원명 */
	private String memberNm;

	/** 탐지일자 */
	private String detectDt;

	/** 탐지규칙 */
	private String ruleCd;

	/** 위험점수 */
	private String riskScore;

	/** 거래금액 */
	private String tranAmt;

	/** 접속IP */
	private String accessIp;

	/** 차단여부 */
	private String blockYn;

	/** 해제일자 */
	private String releaseDt;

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
	 * 탐지번호을(를) 반환한다.
	 * @return alertNo
	 */
	public String getAlertNo() {
		return alertNo;
	}

	/**
	 * 탐지번호을(를) 설정한다.
	 * @param alertNo
	 */
	public void setAlertNo(String alertNo) {
		this.alertNo = alertNo;
	}

	/**
	 * 회원번호을(를) 반환한다.
	 * @return memberNo
	 */
	public String getMemberNo() {
		return memberNo;
	}

	/**
	 * 회원번호을(를) 설정한다.
	 * @param memberNo
	 */
	public void setMemberNo(String memberNo) {
		this.memberNo = memberNo;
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
	 * 탐지일자을(를) 반환한다.
	 * @return detectDt
	 */
	public String getDetectDt() {
		return detectDt;
	}

	/**
	 * 탐지일자을(를) 설정한다.
	 * @param detectDt
	 */
	public void setDetectDt(String detectDt) {
		this.detectDt = detectDt;
	}

	/**
	 * 탐지규칙을(를) 반환한다.
	 * @return ruleCd
	 */
	public String getRuleCd() {
		return ruleCd;
	}

	/**
	 * 탐지규칙을(를) 설정한다.
	 * @param ruleCd
	 */
	public void setRuleCd(String ruleCd) {
		this.ruleCd = ruleCd;
	}

	/**
	 * 위험점수을(를) 반환한다.
	 * @return riskScore
	 */
	public String getRiskScore() {
		return riskScore;
	}

	/**
	 * 위험점수을(를) 설정한다.
	 * @param riskScore
	 */
	public void setRiskScore(String riskScore) {
		this.riskScore = riskScore;
	}

	/**
	 * 거래금액을(를) 반환한다.
	 * @return tranAmt
	 */
	public String getTranAmt() {
		return tranAmt;
	}

	/**
	 * 거래금액을(를) 설정한다.
	 * @param tranAmt
	 */
	public void setTranAmt(String tranAmt) {
		this.tranAmt = tranAmt;
	}

	/**
	 * 접속IP을(를) 반환한다.
	 * @return accessIp
	 */
	public String getAccessIp() {
		return accessIp;
	}

	/**
	 * 접속IP을(를) 설정한다.
	 * @param accessIp
	 */
	public void setAccessIp(String accessIp) {
		this.accessIp = accessIp;
	}

	/**
	 * 차단여부을(를) 반환한다.
	 * @return blockYn
	 */
	public String getBlockYn() {
		return blockYn;
	}

	/**
	 * 차단여부을(를) 설정한다.
	 * @param blockYn
	 */
	public void setBlockYn(String blockYn) {
		this.blockYn = blockYn;
	}

	/**
	 * 해제일자을(를) 반환한다.
	 * @return releaseDt
	 */
	public String getReleaseDt() {
		return releaseDt;
	}

	/**
	 * 해제일자을(를) 설정한다.
	 * @param releaseDt
	 */
	public void setReleaseDt(String releaseDt) {
		this.releaseDt = releaseDt;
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
