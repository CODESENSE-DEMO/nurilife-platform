package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH04ResMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 처방전 정보 응답 전문 (전문코드 H0410, 본문 375 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.08.15     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  비급여금액                N     13    118
 *   6  요양기관명                AN    60    131
 *   7  영수증번호                AN    20    191
 *   8  전액본인부담금              N     13    211
 *   9  의사면허번호               AN    10    224
 *  10  입원일수                 N      4    234
 *  11  진료과목                 AN     2    238
 *  12  급여본인부담금              N     13    240
 *  13  진료시작일                N      8    253
 *  14  주상병코드                AN     6    261
 *  15  통원횟수                 N      4    267
 *  16  진료종료일                N      8    271
 *  17  약제비                  N     13    279
 *  18  진료비총액                N     13    292
 *  19  요양기관기호               AN     8    305
 *  20  수술코드                 AN     6    313
 *  21  부상병코드                AN     6    319
 *  22  예비                   AN    50    325
 * </pre>
 */
public class HiraH04ResMsg extends IfMsgBase {

	public static final String MSG_CD = "H0410";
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

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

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
		IfFieldUtil.putN(b, 118, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 131, 60, hospNm); // 요양기관명
		IfFieldUtil.putAN(b, 191, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 211, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putAN(b, 224, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putN(b, 234, 4, inpatientDays); // 입원일수
		IfFieldUtil.putAN(b, 238, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 240, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putN(b, 253, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 261, 6, diagCd); // 주상병코드
		IfFieldUtil.putN(b, 267, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putN(b, 271, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putN(b, 279, 13, drugAmt); // 약제비
		IfFieldUtil.putN(b, 292, 13, totalAmt); // 진료비총액
		IfFieldUtil.putAN(b, 305, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 313, 6, surgeryCd); // 수술코드
		IfFieldUtil.putAN(b, 319, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 325, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		nonCoveredAmt = IfFieldUtil.getN(b, 118, 13);
		hospNm = IfFieldUtil.getAN(b, 131, 60);
		receiptNo = IfFieldUtil.getAN(b, 191, 20);
		fullCoveredAmt = IfFieldUtil.getN(b, 211, 13);
		doctorLicenseNo = IfFieldUtil.getAN(b, 224, 10);
		inpatientDays = IfFieldUtil.getN(b, 234, 4);
		deptCd = IfFieldUtil.getAN(b, 238, 2);
		coveredAmt = IfFieldUtil.getN(b, 240, 13);
		treatStartDt = IfFieldUtil.getN(b, 253, 8);
		diagCd = IfFieldUtil.getAN(b, 261, 6);
		outpatientCnt = IfFieldUtil.getN(b, 267, 4);
		treatEndDt = IfFieldUtil.getN(b, 271, 8);
		drugAmt = IfFieldUtil.getN(b, 279, 13);
		totalAmt = IfFieldUtil.getN(b, 292, 13);
		hospCd = IfFieldUtil.getAN(b, 305, 8);
		surgeryCd = IfFieldUtil.getAN(b, 313, 6);
		subDiagCd = IfFieldUtil.getAN(b, 319, 6);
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

	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
	}

	public String getHospNm() {
		return hospNm;
	}

	public void setHospNm(String hospNm) {
		this.hospNm = hospNm;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
	}

	public String getInpatientDays() {
		return inpatientDays;
	}

	public void setInpatientDays(String inpatientDays) {
		this.inpatientDays = inpatientDays;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getTreatStartDt() {
		return treatStartDt;
	}

	public void setTreatStartDt(String treatStartDt) {
		this.treatStartDt = treatStartDt;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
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

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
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

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH04ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
