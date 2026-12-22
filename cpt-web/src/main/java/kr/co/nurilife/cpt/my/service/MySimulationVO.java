package kr.co.nurilife.cpt.my.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MySimulationVO.java
 * @Description : 해약환급금조회 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     오지은         최초생성
 * @ 2019.08.15     박지영         CSR-2019-0023 운영 오류 수정
 * @ 2022.02.11     신미경         CSR-2022-0235 정렬순서 변경
 * @ 2022.11.17     임재현         CSR-2022-0260 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MySimulationVO extends CmmDefaultVO {

	private static final long serialVersionUID = 699069307865004563L;

	/** 조회번호 */
	private String simulNo;

	/** 계약번호 */
	private String contNo;

	/** 회원명 */
	private String memberNm;

	/** 기준일자 */
	private String baseDt;

	/** 기납입보험료금액 */
	private String paidPremAmt;

	/** 적립금액 */
	private String reserveAmt;

	/** 해약환급금액 */
	private String surrenderAmt;

	/** 대출원리금액 */
	private String loanAmt;

	/** 실수령금액 */
	private String netAmt;

	/** 환급률 */
	private String returnRate;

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
	 * 조회번호을(를) 반환한다.
	 * @return simulNo
	 */
	public String getSimulNo() {
		return simulNo;
	}

	/**
	 * 조회번호을(를) 설정한다.
	 * @param simulNo
	 */
	public void setSimulNo(String simulNo) {
		this.simulNo = simulNo;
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
	 * 기납입보험료금액을(를) 반환한다.
	 * @return paidPremAmt
	 */
	public String getPaidPremAmt() {
		return paidPremAmt;
	}

	/**
	 * 기납입보험료금액을(를) 설정한다.
	 * @param paidPremAmt
	 */
	public void setPaidPremAmt(String paidPremAmt) {
		this.paidPremAmt = paidPremAmt;
	}

	/**
	 * 적립금액을(를) 반환한다.
	 * @return reserveAmt
	 */
	public String getReserveAmt() {
		return reserveAmt;
	}

	/**
	 * 적립금액을(를) 설정한다.
	 * @param reserveAmt
	 */
	public void setReserveAmt(String reserveAmt) {
		this.reserveAmt = reserveAmt;
	}

	/**
	 * 해약환급금액을(를) 반환한다.
	 * @return surrenderAmt
	 */
	public String getSurrenderAmt() {
		return surrenderAmt;
	}

	/**
	 * 해약환급금액을(를) 설정한다.
	 * @param surrenderAmt
	 */
	public void setSurrenderAmt(String surrenderAmt) {
		this.surrenderAmt = surrenderAmt;
	}

	/**
	 * 대출원리금액을(를) 반환한다.
	 * @return loanAmt
	 */
	public String getLoanAmt() {
		return loanAmt;
	}

	/**
	 * 대출원리금액을(를) 설정한다.
	 * @param loanAmt
	 */
	public void setLoanAmt(String loanAmt) {
		this.loanAmt = loanAmt;
	}

	/**
	 * 실수령금액을(를) 반환한다.
	 * @return netAmt
	 */
	public String getNetAmt() {
		return netAmt;
	}

	/**
	 * 실수령금액을(를) 설정한다.
	 * @param netAmt
	 */
	public void setNetAmt(String netAmt) {
		this.netAmt = netAmt;
	}

	/**
	 * 환급률을(를) 반환한다.
	 * @return returnRate
	 */
	public String getReturnRate() {
		return returnRate;
	}

	/**
	 * 환급률을(를) 설정한다.
	 * @param returnRate
	 */
	public void setReturnRate(String returnRate) {
		this.returnRate = returnRate;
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
