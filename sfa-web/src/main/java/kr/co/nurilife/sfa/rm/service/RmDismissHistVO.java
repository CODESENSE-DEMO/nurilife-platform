package kr.co.nurilife.sfa.rm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmDismissHistVO.java
 * @Description : 해촉 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     김성훈         최초생성
 * @ 2016.07.15     서준호         CSR-2016-0104 성능 개선(인덱스 힌트 추가)
 * @ 2018.07.13     권혁진         CSR-2018-0768 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmDismissHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 761653226024823115L;

	/** 해촉번호 */
	private String dismissNo;

	/** 이력순번 */
	private String histSeq;

	/** 설계사명 */
	private String agentNm;

	/** 미지급수수료금액 */
	private String unpaidCommAmt;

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
