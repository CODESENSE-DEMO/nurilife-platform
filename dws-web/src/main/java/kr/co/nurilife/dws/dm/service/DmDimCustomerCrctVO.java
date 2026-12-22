package kr.co.nurilife.dws.dm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimCustomerCrctVO.java
 * @Description : 고객차원 정정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     김성훈         최초생성
 * @ 2018.01.21     권혁진         CSR-2018-0290 개인정보 마스킹 적용
 * @ 2022.07.18     신미경         CSR-2022-0389 컬럼 추가에 따른 수정
 * @ 2024.02.16     한승우         CSR-2024-0289 차세대 전환 대응
 * @ 2024.04.22     황보람         CSR-2024-0789 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimCustomerCrctVO extends CmmDefaultVO {

	private static final long serialVersionUID = 100911952812160098L;

	/** 고객키 */
	private String custKey;

	/** 정정순번 */
	private String crctSeq;

	/** 고객명 */
	private String custNm;

	/** 연소득금액 */
	private String incomeAmt;

	/** 정정구분 */
	private String crctTypeCd;

	/** 정정항목명 */
	private String crctItemNm;

	/** 정정전내용 */
	private String befCrctCn;

	/** 정정후내용 */
	private String aftCrctCn;

	/** 정정전금액 */
	private String befCrctAmt;

	/** 정정후금액 */
	private String aftCrctAmt;

	/** 정정사유 */
	private String crctReasonCn;

	/** 정정자 */
	private String crctUserId;

	/** 정정일자 */
	private String crctDt;

	/** 승인여부 */
	private String aprvYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 고객키을(를) 반환한다.
	 * @return custKey
	 */
	public String getCustKey() {
		return custKey;
	}

	/**
	 * 고객키을(를) 설정한다.
	 * @param custKey
	 */
	public void setCustKey(String custKey) {
		this.custKey = custKey;
	}

	/**
	 * 정정순번을(를) 반환한다.
	 * @return crctSeq
	 */
	public String getCrctSeq() {
		return crctSeq;
	}

	/**
	 * 정정순번을(를) 설정한다.
	 * @param crctSeq
	 */
	public void setCrctSeq(String crctSeq) {
		this.crctSeq = crctSeq;
	}

	/**
	 * 고객명을(를) 반환한다.
	 * @return custNm
	 */
	public String getCustNm() {
		return custNm;
	}

	/**
	 * 고객명을(를) 설정한다.
	 * @param custNm
	 */
	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	/**
	 * 연소득금액을(를) 반환한다.
	 * @return incomeAmt
	 */
	public String getIncomeAmt() {
		return incomeAmt;
	}

	/**
	 * 연소득금액을(를) 설정한다.
	 * @param incomeAmt
	 */
	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	/**
	 * 정정구분을(를) 반환한다.
	 * @return crctTypeCd
	 */
	public String getCrctTypeCd() {
		return crctTypeCd;
	}

	/**
	 * 정정구분을(를) 설정한다.
	 * @param crctTypeCd
	 */
	public void setCrctTypeCd(String crctTypeCd) {
		this.crctTypeCd = crctTypeCd;
	}

	/**
	 * 정정항목명을(를) 반환한다.
	 * @return crctItemNm
	 */
	public String getCrctItemNm() {
		return crctItemNm;
	}

	/**
	 * 정정항목명을(를) 설정한다.
	 * @param crctItemNm
	 */
	public void setCrctItemNm(String crctItemNm) {
		this.crctItemNm = crctItemNm;
	}

	/**
	 * 정정전내용을(를) 반환한다.
	 * @return befCrctCn
	 */
	public String getBefCrctCn() {
		return befCrctCn;
	}

	/**
	 * 정정전내용을(를) 설정한다.
	 * @param befCrctCn
	 */
	public void setBefCrctCn(String befCrctCn) {
		this.befCrctCn = befCrctCn;
	}

	/**
	 * 정정후내용을(를) 반환한다.
	 * @return aftCrctCn
	 */
	public String getAftCrctCn() {
		return aftCrctCn;
	}

	/**
	 * 정정후내용을(를) 설정한다.
	 * @param aftCrctCn
	 */
	public void setAftCrctCn(String aftCrctCn) {
		this.aftCrctCn = aftCrctCn;
	}

	/**
	 * 정정전금액을(를) 반환한다.
	 * @return befCrctAmt
	 */
	public String getBefCrctAmt() {
		return befCrctAmt;
	}

	/**
	 * 정정전금액을(를) 설정한다.
	 * @param befCrctAmt
	 */
	public void setBefCrctAmt(String befCrctAmt) {
		this.befCrctAmt = befCrctAmt;
	}

	/**
	 * 정정후금액을(를) 반환한다.
	 * @return aftCrctAmt
	 */
	public String getAftCrctAmt() {
		return aftCrctAmt;
	}

	/**
	 * 정정후금액을(를) 설정한다.
	 * @param aftCrctAmt
	 */
	public void setAftCrctAmt(String aftCrctAmt) {
		this.aftCrctAmt = aftCrctAmt;
	}

	/**
	 * 정정사유을(를) 반환한다.
	 * @return crctReasonCn
	 */
	public String getCrctReasonCn() {
		return crctReasonCn;
	}

	/**
	 * 정정사유을(를) 설정한다.
	 * @param crctReasonCn
	 */
	public void setCrctReasonCn(String crctReasonCn) {
		this.crctReasonCn = crctReasonCn;
	}

	/**
	 * 정정자을(를) 반환한다.
	 * @return crctUserId
	 */
	public String getCrctUserId() {
		return crctUserId;
	}

	/**
	 * 정정자을(를) 설정한다.
	 * @param crctUserId
	 */
	public void setCrctUserId(String crctUserId) {
		this.crctUserId = crctUserId;
	}

	/**
	 * 정정일자을(를) 반환한다.
	 * @return crctDt
	 */
	public String getCrctDt() {
		return crctDt;
	}

	/**
	 * 정정일자을(를) 설정한다.
	 * @param crctDt
	 */
	public void setCrctDt(String crctDt) {
		this.crctDt = crctDt;
	}

	/**
	 * 승인여부을(를) 반환한다.
	 * @return aprvYn
	 */
	public String getAprvYn() {
		return aprvYn;
	}

	/**
	 * 승인여부을(를) 설정한다.
	 * @param aprvYn
	 */
	public void setAprvYn(String aprvYn) {
		this.aprvYn = aprvYn;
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
