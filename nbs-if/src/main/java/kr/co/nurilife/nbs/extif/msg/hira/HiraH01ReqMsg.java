package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH01ReqMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 실손 청구서 수신 요청 전문 (전문코드 H0100, 본문 847 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.10.13     황보람        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  부지급사유                AN     3      0
 *   2  우편번호                 AN     6      3
 *   3  사고내용                 AN   200      9
 *   4  약제비                  N     13    209
 *   5  비급여금액                N     13    222
 *   6  전화번호                 AN    15    235
 *   7  진료과목                 AN     2    250
 *   8  외국인여부                AN     1    252
 *   9  성별                   AN     1    253
 *  10  진료종료일                N      8    254
 *  11  부상병코드                AN     6    262
 *  12  고객등급                 AN     2    268
 *  13  전액본인부담금              N     13    270
 *  14  휴대폰번호                AN    15    283
 *  15  기본주소                 AN   100    298
 *  16  청구유형                 AN     2    398
 *  17  생년월일                 N      8    400
 *  18  급여본인부담금              N     13    408
 *  19  고객명                  AN    40    421
 *  20  청구금액                 N     13    461
 *  21  지급일                  N      8    474
 *  22  이메일                  AN    60    482
 *  23  지급금액                 N     13    542
 *  24  직업코드                 AN     6    555
 *  25  수술코드                 AN     6    561
 *  26  청구일                  N      8    567
 *  27  요양기관기호               AN     8    575
 *  28  상세주소                 AN   100    583
 *  29  주상병코드                AN     6    683
 *  30  의사면허번호               AN    10    689
 *  31  청구번호                 AN    20    699
 *  32  영수증번호                AN    20    719
 *  33  진료시작일                N      8    739
 *  34  예비                   AN   100    747
 * </pre>
 */
public class HiraH01ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "H0100";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 847;

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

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
		IfFieldUtil.putAN(b, 0, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putAN(b, 3, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 9, 200, accidentCn); // 사고내용
		IfFieldUtil.putN(b, 209, 13, drugAmt); // 약제비
		IfFieldUtil.putN(b, 222, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 235, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 250, 2, deptCd); // 진료과목
		IfFieldUtil.putAN(b, 252, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 253, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 254, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putAN(b, 262, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 268, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 270, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putAN(b, 283, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 298, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 398, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putN(b, 400, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 408, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 421, 40, custNm); // 고객명
		IfFieldUtil.putN(b, 461, 13, claimAmt); // 청구금액
		IfFieldUtil.putN(b, 474, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 482, 60, email); // 이메일
		IfFieldUtil.putN(b, 542, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 555, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 561, 6, surgeryCd); // 수술코드
		IfFieldUtil.putN(b, 567, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 575, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 583, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 683, 6, diagCd); // 주상병코드
		IfFieldUtil.putAN(b, 689, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 699, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 719, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 739, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 747, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		denyReasonCd = IfFieldUtil.getAN(b, 0, 3);
		zipCd = IfFieldUtil.getAN(b, 3, 6);
		accidentCn = IfFieldUtil.getAN(b, 9, 200);
		drugAmt = IfFieldUtil.getN(b, 209, 13);
		nonCoveredAmt = IfFieldUtil.getN(b, 222, 13);
		telNo = IfFieldUtil.getAN(b, 235, 15);
		deptCd = IfFieldUtil.getAN(b, 250, 2);
		foreignYn = IfFieldUtil.getAN(b, 252, 1);
		sexCd = IfFieldUtil.getAN(b, 253, 1);
		treatEndDt = IfFieldUtil.getN(b, 254, 8);
		subDiagCd = IfFieldUtil.getAN(b, 262, 6);
		custGradeCd = IfFieldUtil.getAN(b, 268, 2);
		fullCoveredAmt = IfFieldUtil.getN(b, 270, 13);
		mobileNo = IfFieldUtil.getAN(b, 283, 15);
		addr1 = IfFieldUtil.getAN(b, 298, 100);
		claimTypeCd = IfFieldUtil.getAN(b, 398, 2);
		birthDt = IfFieldUtil.getN(b, 400, 8);
		coveredAmt = IfFieldUtil.getN(b, 408, 13);
		custNm = IfFieldUtil.getAN(b, 421, 40);
		claimAmt = IfFieldUtil.getN(b, 461, 13);
		payDt = IfFieldUtil.getN(b, 474, 8);
		email = IfFieldUtil.getAN(b, 482, 60);
		payAmt = IfFieldUtil.getN(b, 542, 13);
		jobCd = IfFieldUtil.getAN(b, 555, 6);
		surgeryCd = IfFieldUtil.getAN(b, 561, 6);
		claimDt = IfFieldUtil.getN(b, 567, 8);
		hospCd = IfFieldUtil.getAN(b, 575, 8);
		addr2 = IfFieldUtil.getAN(b, 583, 100);
		diagCd = IfFieldUtil.getAN(b, 683, 6);
		doctorLicenseNo = IfFieldUtil.getAN(b, 689, 10);
		claimNo = IfFieldUtil.getAN(b, 699, 20);
		receiptNo = IfFieldUtil.getAN(b, 719, 20);
		treatStartDt = IfFieldUtil.getN(b, 739, 8);
		filler = IfFieldUtil.getAN(b, 747, 100);
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getHospCd() {
		return hospCd;
	}

	public void setHospCd(String hospCd) {
		this.hospCd = hospCd;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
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

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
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
		StringBuilder sb = new StringBuilder("HiraH01ReqMsg[");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
