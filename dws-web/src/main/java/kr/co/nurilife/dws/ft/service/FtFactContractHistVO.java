package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractHistVO.java
 * @Description : 계약팩트 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     황보람         최초생성
 * @ 2021.05.20     최동욱         CSR-2021-0620 운영 오류 수정
 * @ 2023.08.07     장혜린         CSR-2023-0331 권한 체크 추가
 * @ 2024.03.02     강민호         CSR-2024-0138 검색조건 기본값 변경
 * @ 2024.05.19     이정민         CSR-2024-0755 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactContractHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 706909545139176689L;

	/** 팩트번호 */
	private String factContNo;

	/** 이력순번 */
	private String histSeq;

	/** 계약명 */
	private String contNm;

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
	 * @return factContNo
	 */
	public String getFactContNo() {
		return factContNo;
	}

	/**
	 * 팩트번호을(를) 설정한다.
	 * @param factContNo
	 */
	public void setFactContNo(String factContNo) {
		this.factContNo = factContNo;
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
	 * 계약명을(를) 반환한다.
	 * @return contNm
	 */
	public String getContNm() {
		return contNm;
	}

	/**
	 * 계약명을(를) 설정한다.
	 * @param contNm
	 */
	public void setContNm(String contNm) {
		this.contNm = contNm;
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
