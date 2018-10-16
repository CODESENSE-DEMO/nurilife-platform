package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH03ResMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 진료비 세부내역 응답 전문 (전문코드 H0310, 본문 375 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.10.10     이정민        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  급여본인부담금              N     13    118
 *   6  진료과목                 AN     2    131
 *   7  진료종료일                N      8    133
 *   8  의사면허번호               AN    10    141
 *   9  요양기관기호               AN     8    151
 *  10  부상병코드                AN     6    159
 *  11  주상병코드                AN     6    165
 *  12  약제비                  N     13    171
 *  13  수술코드                 AN     6    184
 *  14  요양기관명                AN    60    190
 *  15  비급여금액                N     13    250
 *  16  전액본인부담금              N     13    263
 *  17  통원횟수                 N      4    276
 *  18  영수증번호                AN    20    280
 *  19  입원일수                 N      4    300
 *  20  진료비총액                N     13    304
 *  21  진료시작일                N      8    317
 *  22  예비                   AN    50    325
 * </pre>
 */
public class HiraH03ResMsg extends IfMsgBase {

	public static final String MSG_CD = "H0310";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 375;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 예비 (AN 50) */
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
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putN(b, 118, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 131, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 133, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putAN(b, 141, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 151, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 159, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 165, 6, diagCd); // 주상병코드
		IfFieldUtil.putN(b, 171, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 184, 6, surgeryCd); // 수술코드
		IfFieldUtil.putAN(b, 190, 60, hospNm); // 요양기관명
		IfFieldUtil.putN(b, 250, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putN(b, 263, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putN(b, 276, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putAN(b, 280, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 300, 4, inpatientDays); // 입원일수
		IfFieldUtil.putN(b, 304, 13, totalAmt); // 진료비총액
		IfFieldUtil.putN(b, 317, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 325, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		coveredAmt = IfFieldUtil.getN(b, 118, 13);
		deptCd = IfFieldUtil.getAN(b, 131, 2);
		treatEndDt = IfFieldUtil.getN(b, 133, 8);
		doctorLicenseNo = IfFieldUtil.getAN(b, 141, 10);
		hospCd = IfFieldUtil.getAN(b, 151, 8);
		subDiagCd = IfFieldUtil.getAN(b, 159, 6);
		diagCd = IfFieldUtil.getAN(b, 165, 6);
		drugAmt = IfFieldUtil.getN(b, 171, 13);
		surgeryCd = IfFieldUtil.getAN(b, 184, 6);
		hospNm = IfFieldUtil.getAN(b, 190, 60);
		nonCoveredAmt = IfFieldUtil.getN(b, 250, 13);
		fullCoveredAmt = IfFieldUtil.getN(b, 263, 13);
		outpatientCnt = IfFieldUtil.getN(b, 276, 4);
		receiptNo = IfFieldUtil.getAN(b, 280, 20);
		inpatientDays = IfFieldUtil.getN(b, 300, 4);
		totalAmt = IfFieldUtil.getN(b, 304, 13);
		treatStartDt = IfFieldUtil.getN(b, 317, 8);
		filler = IfFieldUtil.getAN(b, 325, 50);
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

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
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

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getHospNm() {
		return hospNm;
	}

	public void setHospNm(String hospNm) {
		this.hospNm = hospNm;
	}

	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getOutpatientCnt() {
		return outpatientCnt;
	}

	public void setOutpatientCnt(String outpatientCnt) {
		this.outpatientCnt = outpatientCnt;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getInpatientDays() {
		return inpatientDays;
	}

	public void setInpatientDays(String inpatientDays) {
		this.inpatientDays = inpatientDays;
	}

	public String getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getTreatStartDt() {
		return treatStartDt;
	}

	public void setTreatStartDt(String treatStartDt) {
		this.treatStartDt = treatStartDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH03ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
