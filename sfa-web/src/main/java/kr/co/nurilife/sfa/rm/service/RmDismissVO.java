package kr.co.nurilife.sfa.rm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmDismissVO.java
 * @Description : 해촉 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     김성훈         최초생성
 * @ 2018.05.08     이정민         CSR-2018-0437 화면 항목 변경
 * @ 2018.06.09     황보람         CSR-2018-0702 상품 개정 반영
 * @ 2021.01.19     임재현         CSR-2021-0424 금감원 지적사항 반영
 * @ 2023.10.09     오지은         CSR-2023-0449 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmDismissVO extends CmmDefaultVO {

	private static final long serialVersionUID = 410670028000552474L;

	/** 해촉번호 */
	private String dismissNo;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 신청일자 */
	private String requestDt;

	/** 해촉일자 */
	private String dismissDt;

	/** 해촉사유 */
	private String reasonCd;

	/** 잔여계약건수 */
	private String remainContCnt;

	/** 이관설계사 */
	private String transferAgentCd;

	/** 미지급수수료금액 */
	private String unpaidCommAmt;

	/** 반환금액 */
	private String returnAmt;

	/** 재위촉제한여부 */
	private String blackYn;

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
	 * 해촉번호을(를) 반환한다.
	 * @return dismissNo
	 */
	public String getDismissNo() {
		return dismissNo;
	}

	/**
	 * 해촉번호을(를) 설정한다.
	 * @param dismissNo
	 */
	public void setDismissNo(String dismissNo) {
		this.dismissNo = dismissNo;
	}

	/**
	 * 설계사코드을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 설계사코드을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 설계사명을(를) 반환한다.
	 * @return agentNm
	 */
	public String getAgentNm() {
		return agentNm;
	}

	/**
	 * 설계사명을(를) 설정한다.
	 * @param agentNm
	 */
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	/**
	 * 신청일자을(를) 반환한다.
	 * @return requestDt
	 */
	public String getRequestDt() {
		return requestDt;
	}

	/**
	 * 신청일자을(를) 설정한다.
	 * @param requestDt
	 */
	public void setRequestDt(String requestDt) {
		this.requestDt = requestDt;
	}

	/**
	 * 해촉일자을(를) 반환한다.
	 * @return dismissDt
	 */
	public String getDismissDt() {
		return dismissDt;
	}

	/**
	 * 해촉일자을(를) 설정한다.
	 * @param dismissDt
	 */
	public void setDismissDt(String dismissDt) {
		this.dismissDt = dismissDt;
	}

	/**
	 * 해촉사유을(를) 반환한다.
	 * @return reasonCd
	 */
	public String getReasonCd() {
		return reasonCd;
	}

	/**
	 * 해촉사유을(를) 설정한다.
	 * @param reasonCd
	 */
	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
	}

	/**
	 * 잔여계약건수을(를) 반환한다.
	 * @return remainContCnt
	 */
	public String getRemainContCnt() {
		return remainContCnt;
	}

	/**
	 * 잔여계약건수을(를) 설정한다.
	 * @param remainContCnt
	 */
	public void setRemainContCnt(String remainContCnt) {
		this.remainContCnt = remainContCnt;
	}

	/**
	 * 이관설계사을(를) 반환한다.
	 * @return transferAgentCd
	 */
	public String getTransferAgentCd() {
		return transferAgentCd;
	}

	/**
	 * 이관설계사을(를) 설정한다.
	 * @param transferAgentCd
	 */
	public void setTransferAgentCd(String transferAgentCd) {
		this.transferAgentCd = transferAgentCd;
	}

	/**
	 * 미지급수수료금액을(를) 반환한다.
	 * @return unpaidCommAmt
	 */
	public String getUnpaidCommAmt() {
		return unpaidCommAmt;
	}

	/**
	 * 미지급수수료금액을(를) 설정한다.
	 * @param unpaidCommAmt
	 */
	public void setUnpaidCommAmt(String unpaidCommAmt) {
		this.unpaidCommAmt = unpaidCommAmt;
	}

	/**
	 * 반환금액을(를) 반환한다.
	 * @return returnAmt
	 */
	public String getReturnAmt() {
		return returnAmt;
	}

	/**
	 * 반환금액을(를) 설정한다.
	 * @param returnAmt
	 */
	public void setReturnAmt(String returnAmt) {
		this.returnAmt = returnAmt;
	}

	/**
	 * 재위촉제한여부을(를) 반환한다.
	 * @return blackYn
	 */
	public String getBlackYn() {
		return blackYn;
	}

	/**
	 * 재위촉제한여부을(를) 설정한다.
	 * @param blackYn
	 */
	public void setBlackYn(String blackYn) {
		this.blackYn = blackYn;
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
