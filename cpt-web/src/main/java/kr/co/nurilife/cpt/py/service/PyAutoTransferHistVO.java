package kr.co.nurilife.cpt.py.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyAutoTransferHistVO.java
 * @Description : 자동이체신청 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     장혜린         최초생성
 * @ 2019.08.05     임재현         CSR-2019-0113 정렬순서 변경
 * @ 2020.03.25     권혁진         CSR-2020-0707 정렬순서 변경
 * @ 2020.07.11     박지영         CSR-2020-0507 개인정보 마스킹 적용
 * @ 2023.02.04     최동욱         CSR-2023-0258 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyAutoTransferHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 520077982144413044L;

	/** 이체신청번호 */
	private String autoTransferNo;

	/** 이력순번 */
	private String histSeq;

	/** 예금주명 */
	private String depositorNm;

	/** 신청일자 */
	private String reqDt;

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
	 * 이체신청번호을(를) 반환한다.
	 * @return autoTransferNo
	 */
	public String getAutoTransferNo() {
		return autoTransferNo;
	}

	/**
	 * 이체신청번호을(를) 설정한다.
	 * @param autoTransferNo
	 */
	public void setAutoTransferNo(String autoTransferNo) {
		this.autoTransferNo = autoTransferNo;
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
	 * 예금주명을(를) 반환한다.
	 * @return depositorNm
	 */
	public String getDepositorNm() {
		return depositorNm;
	}

	/**
	 * 예금주명을(를) 설정한다.
	 * @param depositorNm
	 */
	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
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
