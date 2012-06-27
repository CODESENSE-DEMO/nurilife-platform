package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH03ReqMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 진료비 세부내역 요청 전문 (전문코드 H0300, 본문 237 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.06.27     박지영        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  의사면허번호               AN    10      0
 *   2  수술코드                 AN     6     10
 *   3  진료비총액                N     13     16
 *   4  통원횟수                 N      4     29
 *   5  입원일수                 N      4     33
 *   6  진료시작일                N      8     37
 *   7  진료과목                 AN     2     45
 *   8  전액본인부담금              N     13     47
 *   9  비급여금액                N     13     60
 *  10  영수증번호                AN    20     73
 *  11  약제비                  N     13     93
 *  12  요양기관기호               AN     8    106
 *  13  주상병코드                AN     6    114
 *  14  급여본인부담금              N     13    120
 *  15  부상병코드                AN     6    133
 *  16  진료종료일                N      8    139
 *  17  요양기관명                AN    60    147
 *  18  예비                   AN    30    207
 * </pre>
 */
public class HiraH03ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "H0300";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 237;

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 예비 (AN 30) */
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
		IfFieldUtil.putAN(b, 0, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 10, 6, surgeryCd); // 수술코드
		IfFieldUtil.putN(b, 16, 13, totalAmt); // 진료비총액
		IfFieldUtil.putN(b, 29, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putN(b, 33, 4, inpatientDays); // 입원일수
		IfFieldUtil.putN(b, 37, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 45, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 47, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putN(b, 60, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 73, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 93, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 106, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 114, 6, diagCd); // 주상병코드
		IfFieldUtil.putN(b, 120, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 133, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putN(b, 139, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putAN(b, 147, 60, hospNm); // 요양기관명
		IfFieldUtil.putAN(b, 207, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		doctorLicenseNo = IfFieldUtil.getAN(b, 0, 10);
		surgeryCd = IfFieldUtil.getAN(b, 10, 6);
		totalAmt = IfFieldUtil.getN(b, 16, 13);
		outpatientCnt = IfFieldUtil.getN(b, 29, 4);
		inpatientDays = IfFieldUtil.getN(b, 33, 4);
		treatStartDt = IfFieldUtil.getN(b, 37, 8);
		deptCd = IfFieldUtil.getAN(b, 45, 2);
		fullCoveredAmt = IfFieldUtil.getN(b, 47, 13);
		nonCoveredAmt = IfFieldUtil.getN(b, 60, 13);
		receiptNo = IfFieldUtil.getAN(b, 73, 20);
		drugAmt = IfFieldUtil.getN(b, 93, 13);
		hospCd = IfFieldUtil.getAN(b, 106, 8);
		diagCd = IfFieldUtil.getAN(b, 114, 6);
		coveredAmt = IfFieldUtil.getN(b, 120, 13);
		subDiagCd = IfFieldUtil.getAN(b, 133, 6);
		treatEndDt = IfFieldUtil.getN(b, 139, 8);
		hospNm = IfFieldUtil.getAN(b, 147, 60);
		filler = IfFieldUtil.getAN(b, 207, 30);
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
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

	public String getOutpatientCnt() {
		return outpatientCnt;
	}

	public void setOutpatientCnt(String outpatientCnt) {
		this.outpatientCnt = outpatientCnt;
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

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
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

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getHospCd() {
		return hospCd;
	}

	public void setHospCd(String hospCd) {
		this.hospCd = hospCd;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
	}

	public String getHospNm() {
		return hospNm;
	}

	public void setHospNm(String hospNm) {
		this.hospNm = hospNm;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH03ReqMsg[");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
