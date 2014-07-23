package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH04ReqMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 처방전 정보 요청 전문 (전문코드 H0400, 본문 241 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.07.11     이정민        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  요양기관기호               AN     8     14
 *   4  진료비총액                N     13     22
 *   5  전액본인부담금              N     13     35
 *   6  주상병코드                AN     6     48
 *   7  진료시작일                N      8     54
 *   8  진료과목                 AN     2     62
 *   9  입원일수                 N      4     64
 *  10  약제비                  N     13     68
 *  11  의사면허번호               AN    10     81
 *  12  비급여금액                N     13     91
 *  13  영수증번호                AN    20    104
 *  14  급여본인부담금              N     13    124
 *  15  진료종료일                N      8    137
 *  16  통원횟수                 N      4    145
 *  17  요양기관명                AN    60    149
 *  18  부상병코드                AN     6    209
 *  19  수술코드                 AN     6    215
 *  20  예비                   AN    20    221
 * </pre>
 */
public class HiraH04ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "H0400";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 241;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 예비 (AN 20) */
	private String filler = "";

	@Override
	public String getMsgCd() {
		return MSG_CD;
	}

	@Override
	public String getInstCd() {
		return INST_CD;
	}

	@Override
	public int getBodyLen() {
		return BODY_LEN;
	}

	@Override
	protected void encodeBody(byte[] b) {
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 8, hospCd); // 요양기관기호
		IfFieldUtil.putN(b, 22, 13, totalAmt); // 진료비총액
		IfFieldUtil.putN(b, 35, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putAN(b, 48, 6, diagCd); // 주상병코드
		IfFieldUtil.putN(b, 54, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 62, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 64, 4, inpatientDays); // 입원일수
		IfFieldUtil.putN(b, 68, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 81, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putN(b, 91, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 104, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 124, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putN(b, 137, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putN(b, 145, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putAN(b, 149, 60, hospNm); // 요양기관명
		IfFieldUtil.putAN(b, 209, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 215, 6, surgeryCd); // 수술코드
		IfFieldUtil.putAN(b, 221, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		hospCd = IfFieldUtil.getAN(b, 14, 8);
		totalAmt = IfFieldUtil.getN(b, 22, 13);
		fullCoveredAmt = IfFieldUtil.getN(b, 35, 13);
		diagCd = IfFieldUtil.getAN(b, 48, 6);
		treatStartDt = IfFieldUtil.getN(b, 54, 8);
		deptCd = IfFieldUtil.getAN(b, 62, 2);
		inpatientDays = IfFieldUtil.getN(b, 64, 4);
		drugAmt = IfFieldUtil.getN(b, 68, 13);
		doctorLicenseNo = IfFieldUtil.getAN(b, 81, 10);
		nonCoveredAmt = IfFieldUtil.getN(b, 91, 13);
		receiptNo = IfFieldUtil.getAN(b, 104, 20);
		coveredAmt = IfFieldUtil.getN(b, 124, 13);
		treatEndDt = IfFieldUtil.getN(b, 137, 8);
		outpatientCnt = IfFieldUtil.getN(b, 145, 4);
		hospNm = IfFieldUtil.getAN(b, 149, 60);
		subDiagCd = IfFieldUtil.getAN(b, 209, 6);
		surgeryCd = IfFieldUtil.getAN(b, 215, 6);
		filler = IfFieldUtil.getAN(b, 221, 20);
	}

	public String getTotCnt() {
		return totCnt;
	}

	public void setTotCnt(String totCnt) {
		this.totCnt = totCnt;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getHospCd() {
		return hospCd;
	}

	public void setHospCd(String hospCd) {
		this.hospCd = hospCd;
	}

	public String getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
	}

	public String getTreatStartDt() {
		return treatStartDt;
	}

	public void setTreatStartDt(String treatStartDt) {
		this.treatStartDt = treatStartDt;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getInpatientDays() {
		return inpatientDays;
	}

	public void setInpatientDays(String inpatientDays) {
		this.inpatientDays = inpatientDays;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
	}

	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
	}

	public String getOutpatientCnt() {
		return outpatientCnt;
	}

	public void setOutpatientCnt(String outpatientCnt) {
		this.outpatientCnt = outpatientCnt;
	}

	public String getHospNm() {
		return hospNm;
	}

	public void setHospNm(String hospNm) {
		this.hospNm = hospNm;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH04ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
