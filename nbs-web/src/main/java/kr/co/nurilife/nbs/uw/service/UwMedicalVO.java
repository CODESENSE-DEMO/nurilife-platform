package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwMedicalVO.java
 * @Description : 건강검진 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.06     김성훈         최초생성
 * @ 2013.11.26     오지은         CSR-2013-0010 화면 항목 변경
 * @ 2016.10.16     박지영         CSR-2016-0266 예외처리 보완
 * @ 2018.04.15     서준호         CSR-2018-0532 예외처리 보완
 * @ 2022.08.03     윤태식         CSR-2022-0878 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwMedicalVO extends CmmDefaultVO {

	private static final long serialVersionUID = 134801452585591206L;

	/** 청약번호 */
	private String contNo;

	/** 검진순번 */
	private String medSeq;

	/** 검진기관 */
	private String hospitalNm;

	/** 검진일 */
	private String medDt;

	/** 수축기혈압 */
	private String sbp;

	/** 이완기혈압 */
	private String dbp;

	/** 공복혈당 */
	private String fbs;

	/** 총콜레스테롤 */
	private String totChol;

	/** AST */
	private String ast;

	/** ALT */
	private String alt;

	/** GGT */
	private String ggt;

	/** 당화혈색소 */
	private String hba1c;

	/** 소견 */
	private String resultCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getMedSeq() {
		return medSeq;
	}

	public void setMedSeq(String medSeq) {
		this.medSeq = medSeq;
	}

	public String getHospitalNm() {
		return hospitalNm;
	}

	public void setHospitalNm(String hospitalNm) {
		this.hospitalNm = hospitalNm;
	}

	public String getMedDt() {
		return medDt;
	}

	public void setMedDt(String medDt) {
		this.medDt = medDt;
	}

	public String getSbp() {
		return sbp;
	}

	public void setSbp(String sbp) {
		this.sbp = sbp;
	}

	public String getDbp() {
		return dbp;
	}

	public void setDbp(String dbp) {
		this.dbp = dbp;
	}

	public String getFbs() {
		return fbs;
	}

	public void setFbs(String fbs) {
		this.fbs = fbs;
	}

	public String getTotChol() {
		return totChol;
	}

	public void setTotChol(String totChol) {
		this.totChol = totChol;
	}

	public String getAst() {
		return ast;
	}

	public void setAst(String ast) {
		this.ast = ast;
	}

	public String getAlt() {
		return alt;
	}

	public void setAlt(String alt) {
		this.alt = alt;
	}

	public String getGgt() {
		return ggt;
	}

	public void setGgt(String ggt) {
		this.ggt = ggt;
	}

	public String getHba1c() {
		return hba1c;
	}

	public void setHba1c(String hba1c) {
		this.hba1c = hba1c;
	}

	public String getResultCn() {
		return resultCn;
	}

	public void setResultCn(String resultCn) {
		this.resultCn = resultCn;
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
