package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactAgentHistVO.java
 * @Description : 설계사실적팩트 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     윤태식         최초생성
 * @ 2020.03.14     신미경         CSR-2020-0520 예외처리 보완
 * @ 2022.07.08     최동욱         CSR-2022-0043 페이징 오류 수정
 * @ 2024.04.12     권혁진         CSR-2024-0867 조회조건 추가
 * @ 2024.07.05     한승우         CSR-2024-0491 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactAgentHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 628582179710926037L;

	/** 팩트번호 */
	private String factAgentNo;

	/** 이력순번 */
	private String histSeq;

	/** 설계사명 */
	private String agentNm;

	/** 월초보험료금액 */
	private String premAmt;

	/** 변경구분 */
	private String chgTypeCd;

	/** 변경전상태 */
	private String befStatCd;

	/** 변경후상태 */
	private String aftStatCd;

	/** 변경전값 */
	private String befValueCn;

	/** 변경후값 */
	private String aftValueCn;

	/** 변경사유 */
	private String chgReasonCn;

	/** 변경자 */
	private String chgUserId;

	/** 변경일시 */
	private String chgDt;

	/** 변경IP */
	private String chgIp;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 팩트번호을(를) 반환한다.
	 * @return factAgentNo
	 */
	public String getFactAgentNo() {
		return factAgentNo;
	}

	/**
	 * 팩트번호을(를) 설정한다.
	 * @param factAgentNo
	 */
	public void setFactAgentNo(String factAgentNo) {
		this.factAgentNo = factAgentNo;
	}

	/**
	 * 이력순번을(를) 반환한다.
	 * @return histSeq
	 */
	public String getHistSeq() {
		return histSeq;
	}

	/**
	 * 이력순번을(를) 설정한다.
	 * @param histSeq
	 */
	public void setHistSeq(String histSeq) {
		this.histSeq = histSeq;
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
	 * 월초보험료금액을(를) 반환한다.
	 * @return premAmt
	 */
	public String getPremAmt() {
		return premAmt;
	}

	/**
	 * 월초보험료금액을(를) 설정한다.
	 * @param premAmt
	 */
	public void setPremAmt(String premAmt) {
		this.premAmt = premAmt;
	}

	/**
	 * 변경구분을(를) 반환한다.
	 * @return chgTypeCd
	 */
	public String getChgTypeCd() {
		return chgTypeCd;
	}

	/**
	 * 변경구분을(를) 설정한다.
	 * @param chgTypeCd
	 */
	public void setChgTypeCd(String chgTypeCd) {
		this.chgTypeCd = chgTypeCd;
	}

	/**
	 * 변경전상태을(를) 반환한다.
	 * @return befStatCd
	 */
	public String getBefStatCd() {
		return befStatCd;
	}

	/**
	 * 변경전상태을(를) 설정한다.
	 * @param befStatCd
	 */
	public void setBefStatCd(String befStatCd) {
		this.befStatCd = befStatCd;
	}

	/**
	 * 변경후상태을(를) 반환한다.
	 * @return aftStatCd
	 */
	public String getAftStatCd() {
		return aftStatCd;
	}

	/**
	 * 변경후상태을(를) 설정한다.
	 * @param aftStatCd
	 */
	public void setAftStatCd(String aftStatCd) {
		this.aftStatCd = aftStatCd;
	}

	/**
	 * 변경전값을(를) 반환한다.
	 * @return befValueCn
	 */
	public String getBefValueCn() {
		return befValueCn;
	}

	/**
	 * 변경전값을(를) 설정한다.
	 * @param befValueCn
	 */
	public void setBefValueCn(String befValueCn) {
		this.befValueCn = befValueCn;
	}

	/**
	 * 변경후값을(를) 반환한다.
	 * @return aftValueCn
	 */
	public String getAftValueCn() {
		return aftValueCn;
	}

	/**
	 * 변경후값을(를) 설정한다.
	 * @param aftValueCn
	 */
	public void setAftValueCn(String aftValueCn) {
		this.aftValueCn = aftValueCn;
	}

	/**
	 * 변경사유을(를) 반환한다.
	 * @return chgReasonCn
	 */
	public String getChgReasonCn() {
		return chgReasonCn;
	}

	/**
	 * 변경사유을(를) 설정한다.
	 * @param chgReasonCn
	 */
	public void setChgReasonCn(String chgReasonCn) {
		this.chgReasonCn = chgReasonCn;
	}

	/**
	 * 변경자을(를) 반환한다.
	 * @return chgUserId
	 */
	public String getChgUserId() {
		return chgUserId;
	}

	/**
	 * 변경자을(를) 설정한다.
	 * @param chgUserId
	 */
	public void setChgUserId(String chgUserId) {
		this.chgUserId = chgUserId;
	}

	/**
	 * 변경일시을(를) 반환한다.
	 * @return chgDt
	 */
	public String getChgDt() {
		return chgDt;
	}

	/**
	 * 변경일시을(를) 설정한다.
	 * @param chgDt
	 */
	public void setChgDt(String chgDt) {
		this.chgDt = chgDt;
	}

	/**
	 * 변경IP을(를) 반환한다.
	 * @return chgIp
	 */
	public String getChgIp() {
		return chgIp;
	}

	/**
	 * 변경IP을(를) 설정한다.
	 * @param chgIp
	 */
	public void setChgIp(String chgIp) {
		this.chgIp = chgIp;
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
