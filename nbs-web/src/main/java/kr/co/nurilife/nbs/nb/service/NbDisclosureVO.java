package kr.co.nurilife.nbs.nb.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbDisclosureVO.java
 * @Description : 고지사항 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     정수진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbDisclosureVO extends CmmDefaultVO {

	private static final long serialVersionUID = 668509488153674184L;

	/** 청약번호 */
	private String contNo;

	/** 고지순번 */
	private String discSeq;

	/** 고지항목 */
	private String discItemCd;

	/** 해당여부 */
	private String answerYn;

	/** 질병코드 */
	private String diseaseCd;

	/** 질병명 */
	private String diseaseNm;

	/** 진단일 */
	private String diagDt;

	/** 치료종료일 */
	private String treatEndDt;

	/** 입원일수 */
	private String hospitalDays;

	/** 수술여부 */
	private String surgeryYn;

	/** 투약여부 */
	private String medicineYn;

	/** 재발여부 */
	private String recurYn;

	/** 상세내용 */
	private String detailCn;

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

	public String getDiscSeq() {
		return discSeq;
	}

	public void setDiscSeq(String discSeq) {
		this.discSeq = discSeq;
	}

	public String getDiscItemCd() {
		return discItemCd;
	}

	public void setDiscItemCd(String discItemCd) {
		this.discItemCd = discItemCd;
	}

	public String getAnswerYn() {
		return answerYn;
	}

	public void setAnswerYn(String answerYn) {
		this.answerYn = answerYn;
	}

	public String getDiseaseCd() {
		return diseaseCd;
	}

	public void setDiseaseCd(String diseaseCd) {
		this.diseaseCd = diseaseCd;
	}

	public String getDiseaseNm() {
		return diseaseNm;
	}

	public void setDiseaseNm(String diseaseNm) {
		this.diseaseNm = diseaseNm;
	}

	public String getDiagDt() {
		return diagDt;
	}

	public void setDiagDt(String diagDt) {
		this.diagDt = diagDt;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
	}

	public String getHospitalDays() {
		return hospitalDays;
	}

	public void setHospitalDays(String hospitalDays) {
		this.hospitalDays = hospitalDays;
	}

	public String getSurgeryYn() {
		return surgeryYn;
	}

	public void setSurgeryYn(String surgeryYn) {
		this.surgeryYn = surgeryYn;
	}

	public String getMedicineYn() {
		return medicineYn;
	}

	public void setMedicineYn(String medicineYn) {
		this.medicineYn = medicineYn;
	}

	public String getRecurYn() {
		return recurYn;
	}

	public void setRecurYn(String recurYn) {
		this.recurYn = recurYn;
	}

	public String getDetailCn() {
		return detailCn;
	}

	public void setDetailCn(String detailCn) {
		this.detailCn = detailCn;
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
