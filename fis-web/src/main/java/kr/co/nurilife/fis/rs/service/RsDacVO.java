package kr.co.nurilife.fis.rs.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacVO.java
 * @Description : 이연신계약비 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     권혁진         최초생성
 * @ 2013.10.02     한승우         CSR-2013-0564 조회조건 추가
 * @ 2015.10.01     임재현         CSR-2015-0464 차세대 전환 대응
 * @ 2016.06.07     최동욱         CSR-2016-0520 페이징 오류 수정
 * @ 2024.01.07     신미경         CSR-2024-0591 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsDacVO extends CmmDefaultVO {

	private static final long serialVersionUID = 577389976438753509L;

	/** 이연번호 */
	private String dacNo;

	/** 계약년월 */
	private String contYm;

	/** 상품코드 */
	private String prodCd;

	/** 이연금액 */
	private String deferAmt;

	/** 상각금액 */
	private String amortAmt;

	/** 미상각금액 */
	private String remainAmt;

	/** 상각개월수 */
	private String amortMm;

	/** 상각시작일자 */
	private String startDt;

	/** 해약일시상각여부 */
	private String lapseYn;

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

	public String getDacNo() {
		return dacNo;
	}

	public void setDacNo(String dacNo) {
		this.dacNo = dacNo;
	}

	public String getContYm() {
		return contYm;
	}

	public void setContYm(String contYm) {
		this.contYm = contYm;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getDeferAmt() {
		return deferAmt;
	}

	public void setDeferAmt(String deferAmt) {
		this.deferAmt = deferAmt;
	}

	public String getAmortAmt() {
		return amortAmt;
	}

	public void setAmortAmt(String amortAmt) {
		this.amortAmt = amortAmt;
	}

	public String getRemainAmt() {
		return remainAmt;
	}

	public void setRemainAmt(String remainAmt) {
		this.remainAmt = remainAmt;
	}

	public String getAmortMm() {
		return amortMm;
	}

	public void setAmortMm(String amortMm) {
		this.amortMm = amortMm;
	}

	public String getStartDt() {
		return startDt;
	}

	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	public String getLapseYn() {
		return lapseYn;
	}

	public void setLapseYn(String lapseYn) {
		this.lapseYn = lapseYn;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
	}

	public String getRegId() {
		return regId;
	}

	public void setRegId(String regId) {
		this.regId = regId;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getUpdId() {
		return updId;
	}

	public void setUpdId(String updId) {
		this.updId = updId;
	}

	public String getUpdDt() {
		return updDt;
	}

	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
