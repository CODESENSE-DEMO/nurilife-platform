package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH02ReqMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 진료비 영수증 요청 전문 (전문코드 H0200, 본문 307 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2019.05.22     강민호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  통원횟수                 N      4      0
 *   2  비급여금액                N     13      4
 *   3  수술코드                 AN     6     17
 *   4  진료비총액                N     13     23
 *   5  요양기관기호               AN     8     36
 *   6  부상병코드                AN     6     44
 *   7  전액본인부담금              N     13     50
 *   8  진료종료일                N      8     63
 *   9  입원일수                 N      4     71
 *  10  진료시작일                N      8     75
 *  11  급여본인부담금              N     13     83
 *  12  영수증번호                AN    20     96
 *  13  약제비                  N     13    116
 *  14  진료과목                 AN     2    129
 *  15  요양기관명                AN    60    131
 *  16  주상병코드                AN     6    191
 *  17  의사면허번호               AN    10    197
 *  18  예비                   AN   100    207
 * </pre>
 */
public class HiraH02ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "H0200";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 307;

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 예비 (AN 100) */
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
		IfFieldUtil.putN(b, 0, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putN(b, 4, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 17, 6, surgeryCd); // 수술코드
		IfFieldUtil.putN(b, 23, 13, totalAmt); // 진료비총액
		IfFieldUtil.putAN(b, 36, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 44, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putN(b, 50, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putN(b, 63, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putN(b, 71, 4, inpatientDays); // 입원일수
		IfFieldUtil.putN(b, 75, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putN(b, 83, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 96, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 116, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 129, 2, deptCd); // 진료과목
		IfFieldUtil.putAN(b, 131, 60, hospNm); // 요양기관명
		IfFieldUtil.putAN(b, 191, 6, diagCd); // 주상병코드
		IfFieldUtil.putAN(b, 197, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 207, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		outpatientCnt = IfFieldUtil.getN(b, 0, 4);
		nonCoveredAmt = IfFieldUtil.getN(b, 4, 13);
		surgeryCd = IfFieldUtil.getAN(b, 17, 6);
		totalAmt = IfFieldUtil.getN(b, 23, 13);
		hospCd = IfFieldUtil.getAN(b, 36, 8);
		subDiagCd = IfFieldUtil.getAN(b, 44, 6);
		fullCoveredAmt = IfFieldUtil.getN(b, 50, 13);
		treatEndDt = IfFieldUtil.getN(b, 63, 8);
		inpatientDays = IfFieldUtil.getN(b, 71, 4);
		treatStartDt = IfFieldUtil.getN(b, 75, 8);
		coveredAmt = IfFieldUtil.getN(b, 83, 13);
		receiptNo = IfFieldUtil.getAN(b, 96, 20);
		drugAmt = IfFieldUtil.getN(b, 116, 13);
		deptCd = IfFieldUtil.getAN(b, 129, 2);
		hospNm = IfFieldUtil.getAN(b, 131, 60);
		diagCd = IfFieldUtil.getAN(b, 191, 6);
		doctorLicenseNo = IfFieldUtil.getAN(b, 197, 10);
		filler = IfFieldUtil.getAN(b, 207, 100);
	}

	public String getOutpatientCnt() {
		return outpatientCnt;
	}

	public void setOutpatientCnt(String outpatientCnt) {
		this.outpatientCnt = outpatientCnt;
	}

	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
	}

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getHospCd() {
		return hospCd;
	}

	public void setHospCd(String hospCd) {
		this.hospCd = hospCd;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
	}

	public String getInpatientDays() {
		return inpatientDays;
	}

	public void setInpatientDays(String inpatientDays) {
		this.inpatientDays = inpatientDays;
	}

	public String getTreatStartDt() {
		return treatStartDt;
	}

	public void setTreatStartDt(String treatStartDt) {
		this.treatStartDt = treatStartDt;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getHospNm() {
		return hospNm;
	}

	public void setHospNm(String hospNm) {
		this.hospNm = hospNm;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH02ReqMsg[");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
