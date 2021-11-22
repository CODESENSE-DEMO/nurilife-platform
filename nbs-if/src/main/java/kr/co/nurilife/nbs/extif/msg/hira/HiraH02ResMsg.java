package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH02ResMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 진료비 영수증 응답 전문 (전문코드 H0210, 본문 341 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2021.11.28     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  의사면허번호               AN    10    104
 *   4  요양기관기호               AN     8    114
 *   5  전액본인부담금              N     13    122
 *   6  진료비총액                N     13    135
 *   7  수술코드                 AN     6    148
 *   8  주상병코드                AN     6    154
 *   9  진료과목                 AN     2    160
 *  10  진료시작일                N      8    162
 *  11  비급여금액                N     13    170
 *  12  영수증번호                AN    20    183
 *  13  약제비                  N     13    203
 *  14  요양기관명                AN    60    216
 *  15  급여본인부담금              N     13    276
 *  16  부상병코드                AN     6    289
 *  17  입원일수                 N      4    295
 *  18  통원횟수                 N      4    299
 *  19  진료종료일                N      8    303
 *  20  예비                   AN    30    311
 * </pre>
 */
public class HiraH02ResMsg extends IfMsgBase {

	public static final String MSG_CD = "H0210";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 341;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 114, 8, hospCd); // 요양기관기호
		IfFieldUtil.putN(b, 122, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putN(b, 135, 13, totalAmt); // 진료비총액
		IfFieldUtil.putAN(b, 148, 6, surgeryCd); // 수술코드
		IfFieldUtil.putAN(b, 154, 6, diagCd); // 주상병코드
		IfFieldUtil.putAN(b, 160, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 162, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putN(b, 170, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 183, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 203, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 216, 60, hospNm); // 요양기관명
		IfFieldUtil.putN(b, 276, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 289, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putN(b, 295, 4, inpatientDays); // 입원일수
		IfFieldUtil.putN(b, 299, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putN(b, 303, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putAN(b, 311, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		doctorLicenseNo = IfFieldUtil.getAN(b, 104, 10);
		hospCd = IfFieldUtil.getAN(b, 114, 8);
		fullCoveredAmt = IfFieldUtil.getN(b, 122, 13);
		totalAmt = IfFieldUtil.getN(b, 135, 13);
		surgeryCd = IfFieldUtil.getAN(b, 148, 6);
		diagCd = IfFieldUtil.getAN(b, 154, 6);
		deptCd = IfFieldUtil.getAN(b, 160, 2);
		treatStartDt = IfFieldUtil.getN(b, 162, 8);
		nonCoveredAmt = IfFieldUtil.getN(b, 170, 13);
		receiptNo = IfFieldUtil.getAN(b, 183, 20);
		drugAmt = IfFieldUtil.getN(b, 203, 13);
		hospNm = IfFieldUtil.getAN(b, 216, 60);
		coveredAmt = IfFieldUtil.getN(b, 276, 13);
		subDiagCd = IfFieldUtil.getAN(b, 289, 6);
		inpatientDays = IfFieldUtil.getN(b, 295, 4);
		outpatientCnt = IfFieldUtil.getN(b, 299, 4);
		treatEndDt = IfFieldUtil.getN(b, 303, 8);
		filler = IfFieldUtil.getAN(b, 311, 30);
	}

	public String getResultCd() {
		return resultCd;
	}

	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
	}

	public String getResultMsg() {
		return resultMsg;
	}

	public void setResultMsg(String resultMsg) {
		this.resultMsg = resultMsg;
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
	}

	public String getHospCd() {
		return hospCd;
	}

	public void setHospCd(String hospCd) {
		this.hospCd = hospCd;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getTreatStartDt() {
		return treatStartDt;
	}

	public void setTreatStartDt(String treatStartDt) {
		this.treatStartDt = treatStartDt;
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

	public String getHospNm() {
		return hospNm;
	}

	public void setHospNm(String hospNm) {
		this.hospNm = hospNm;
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

	public String getInpatientDays() {
		return inpatientDays;
	}

	public void setInpatientDays(String inpatientDays) {
		this.inpatientDays = inpatientDays;
	}

	public String getOutpatientCnt() {
		return outpatientCnt;
	}

	public void setOutpatientCnt(String outpatientCnt) {
		this.outpatientCnt = outpatientCnt;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH02ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
