package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaDividendVO.java
 * @Description : 배당 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     박지영         최초생성
 * @ 2023.07.14     강민호         CSR-2023-0555 검색조건 기본값 변경
 * @ 2023.12.15     장혜린         CSR-2023-0538 금감원 지적사항 반영
 * @ 2024.10.10     서준호         CSR-2024-0332 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaDividendVO extends CmmDefaultVO {

	private static final long serialVersionUID = 324284544614549265L;

	/** 증권번호 */
	private String contNo;

	/** 배당년도 */
	private String divYy;

	/** 배당유형 */
	private String divTypeCd;

	/** 배당금 */
	private String divAmt;

	/** 적립여부 */
	private String accumYn;

	/** 지급일 */
	private String payDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 증권번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 증권번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 배당년도을(를) 반환한다.
	 * @return divYy
	 */
	public String getDivYy() {
		return divYy;
	}

	/**
	 * 배당년도을(를) 설정한다.
	 * @param divYy
	 */
	public void setDivYy(String divYy) {
		this.divYy = divYy;
	}

	/**
	 * 배당유형을(를) 반환한다.
	 * @return divTypeCd
	 */
	public String getDivTypeCd() {
		return divTypeCd;
	}

	/**
	 * 배당유형을(를) 설정한다.
	 * @param divTypeCd
	 */
	public void setDivTypeCd(String divTypeCd) {
		this.divTypeCd = divTypeCd;
	}

	/**
	 * 배당금을(를) 반환한다.
	 * @return divAmt
	 */
	public String getDivAmt() {
		return divAmt;
	}

	/**
	 * 배당금을(를) 설정한다.
	 * @param divAmt
	 */
	public void setDivAmt(String divAmt) {
		this.divAmt = divAmt;
	}

	/**
	 * 적립여부을(를) 반환한다.
	 * @return accumYn
	 */
	public String getAccumYn() {
		return accumYn;
	}

	/**
	 * 적립여부을(를) 설정한다.
	 * @param accumYn
	 */
	public void setAccumYn(String accumYn) {
		this.accumYn = accumYn;
	}

	/**
	 * 지급일을(를) 반환한다.
	 * @return payDt
	 */
	public String getPayDt() {
		return payDt;
	}

	/**
	 * 지급일을(를) 설정한다.
	 * @param payDt
	 */
	public void setPayDt(String payDt) {
		this.payDt = payDt;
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
