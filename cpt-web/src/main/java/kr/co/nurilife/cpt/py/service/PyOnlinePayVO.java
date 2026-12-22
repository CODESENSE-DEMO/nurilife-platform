package kr.co.nurilife.cpt.py.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyOnlinePayVO.java
 * @Description : 온라인납입 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     이정민         최초생성
 * @ 2022.01.02     오지은         CSR-2022-0193 운영 오류 수정
 * @ 2023.03.05     한승우         CSR-2023-0870 개인정보 마스킹 적용
 * @ 2023.09.01     정수진         CSR-2023-0700 불필요 로그 정리
 * @ 2024.09.02     정수진         CSR-2024-0069 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyOnlinePayVO extends CmmDefaultVO {

	private static final long serialVersionUID = 861698254121702279L;

	/** 납입번호 */
	private String onlinePayNo;

	/** 계약번호 */
	private String contNo;

	/** 회원명 */
	private String memberNm;

	/** 납입일자 */
	private String payDt;

	/** 납입수단 */
	private String payMethodCd;

	/** 납입회차 */
	private String payTimes;

	/** 보험료금액 */
	private String premAmt;

	/** 할인금액 */
	private String discAmt;

	/** 결제금액 */
	private String payAmt;

	/** PG거래번호 */
	private String pgTranNo;

	/** 취소여부 */
	private String cancelYn;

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
	 * 납입번호을(를) 반환한다.
	 * @return onlinePayNo
	 */
	public String getOnlinePayNo() {
		return onlinePayNo;
	}

	/**
	 * 납입번호을(를) 설정한다.
	 * @param onlinePayNo
	 */
	public void setOnlinePayNo(String onlinePayNo) {
		this.onlinePayNo = onlinePayNo;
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
	 * 납입일자을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 납입일자을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	/**
	 * 납입수단을(를) 반환한다.
	 * @return payMethodCd
	 */
	public String getPayMethodCd() {
		return payMethodCd;
	}

	/**
	 * 납입수단을(를) 설정한다.
	 * @param payMethodCd
	 */
	public void setPayMethodCd(String payMethodCd) {
		this.payMethodCd = payMethodCd;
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
	 * 보험료금액을(를) 반환한다.
	 * @return premAmt
	 */
	public String getPremAmt() {
		return premAmt;
	}

	/**
	 * 보험료금액을(를) 설정한다.
	 * @param premAmt
	 */
	public void setPremAmt(String premAmt) {
		this.premAmt = premAmt;
	}

	/**
	 * 할인금액을(를) 반환한다.
	 * @return discAmt
	 */
	public String getDiscAmt() {
		return discAmt;
	}

	/**
	 * 할인금액을(를) 설정한다.
	 * @param discAmt
	 */
	public void setDiscAmt(String discAmt) {
		this.discAmt = discAmt;
	}

	/**
	 * 결제금액을(를) 반환한다.
	 * @return payAmt
	 */
	public String getPayAmt() {
		return payAmt;
	}

	/**
	 * 결제금액을(를) 설정한다.
	 * @param payAmt
	 */
	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	/**
	 * PG거래번호을(를) 반환한다.
	 * @return pgTranNo
	 */
	public String getPgTranNo() {
		return pgTranNo;
	}

	/**
	 * PG거래번호을(를) 설정한다.
	 * @param pgTranNo
	 */
	public void setPgTranNo(String pgTranNo) {
		this.pgTranNo = pgTranNo;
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
