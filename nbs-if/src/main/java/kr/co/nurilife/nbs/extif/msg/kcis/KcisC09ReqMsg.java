package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC09ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 보험사기 혐의정보 조회 요청 전문 (전문코드 C0900, 본문 1098 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2019.10.03     정수진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  고객등급                 AN     2      0
 *   2  수술코드                 AN     6      2
 *   3  진료비총액                N     13      8
 *   4  비급여금액                N     13     21
 *   5  요양기관명                AN    60     34
 *   6  기본주소                 AN   100     94
 *   7  청구금액                 N     13    194
 *   8  조사여부                 AN     1    207
 *   9  청구일                  N      8    208
 *  10  급여본인부담금              N     13    216
 *  11  주상병코드                AN     6    229
 *  12  통원횟수                 N      4    235
 *  13  직업코드                 AN     6    239
 *  14  의사면허번호               AN    10    245
 *  15  주민등록번호               AN    13    255
 *  16  휴대폰번호                AN    15    268
 *  17  이메일                  AN    60    283
 *  18  사고장소                 AN    60    343
 *  19  진료종료일                N      8    403
 *  20  진료과목                 AN     2    411
 *  21  진료시작일                N      8    413
 *  22  요양기관기호               AN     8    421
 *  23  부상병코드                AN     6    429
 *  24  외국인여부                AN     1    435
 *  25  약제비                  N     13    436
 *  26  생년월일                 N      8    449
 *  27  전화번호                 AN    15    457
 *  28  우편번호                 AN     6    472
 *  29  성별                   AN     1    478
 *  30  사고내용                 AN   200    479
 *  31  연계정보(CI)             AN    88    679
 *  32  입원일수                 N      4    767
 *  33  고객명                  AN    40    771
 *  34  상세주소                 AN   100    811
 *  35  청구번호                 AN    20    911
 *  36  전액본인부담금              N     13    931
 *  37  영수증번호                AN    20    944
 *  38  사고일                  N      8    964
 *  39  지급금액                 N     13    972
 *  40  청구유형                 AN     2    985
 *  41  지급일                  N      8    987
 *  42  부지급사유                AN     3    995
 *  43  예비                   AN   100    998
 * </pre>
 */
public class KcisC09ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0900";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 1098;

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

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
		IfFieldUtil.putAN(b, 0, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 2, 6, surgeryCd); // 수술코드
		IfFieldUtil.putN(b, 8, 13, totalAmt); // 진료비총액
		IfFieldUtil.putN(b, 21, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putAN(b, 34, 60, hospNm); // 요양기관명
		IfFieldUtil.putAN(b, 94, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 194, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 207, 1, investYn); // 조사여부
		IfFieldUtil.putN(b, 208, 8, claimDt); // 청구일
		IfFieldUtil.putN(b, 216, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 229, 6, diagCd); // 주상병코드
		IfFieldUtil.putN(b, 235, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putAN(b, 239, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 245, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 255, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 268, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 283, 60, email); // 이메일
		IfFieldUtil.putAN(b, 343, 60, accidentPlace); // 사고장소
		IfFieldUtil.putN(b, 403, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putAN(b, 411, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 413, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 421, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 429, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 435, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 436, 13, drugAmt); // 약제비
		IfFieldUtil.putN(b, 449, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 457, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 472, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 478, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 479, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 679, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 767, 4, inpatientDays); // 입원일수
		IfFieldUtil.putAN(b, 771, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 811, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 911, 20, claimNo); // 청구번호
		IfFieldUtil.putN(b, 931, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putAN(b, 944, 20, receiptNo); // 영수증번호
		IfFieldUtil.putN(b, 964, 8, accidentDt); // 사고일
		IfFieldUtil.putN(b, 972, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 985, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putN(b, 987, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 995, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putAN(b, 998, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		custGradeCd = IfFieldUtil.getAN(b, 0, 2);
		surgeryCd = IfFieldUtil.getAN(b, 2, 6);
		totalAmt = IfFieldUtil.getN(b, 8, 13);
		nonCoveredAmt = IfFieldUtil.getN(b, 21, 13);
		hospNm = IfFieldUtil.getAN(b, 34, 60);
		addr1 = IfFieldUtil.getAN(b, 94, 100);
		claimAmt = IfFieldUtil.getN(b, 194, 13);
		investYn = IfFieldUtil.getAN(b, 207, 1);
		claimDt = IfFieldUtil.getN(b, 208, 8);
		coveredAmt = IfFieldUtil.getN(b, 216, 13);
		diagCd = IfFieldUtil.getAN(b, 229, 6);
		outpatientCnt = IfFieldUtil.getN(b, 235, 4);
		jobCd = IfFieldUtil.getAN(b, 239, 6);
		doctorLicenseNo = IfFieldUtil.getAN(b, 245, 10);
		juminNo = IfFieldUtil.getAN(b, 255, 13);
		mobileNo = IfFieldUtil.getAN(b, 268, 15);
		email = IfFieldUtil.getAN(b, 283, 60);
		accidentPlace = IfFieldUtil.getAN(b, 343, 60);
		treatEndDt = IfFieldUtil.getN(b, 403, 8);
		deptCd = IfFieldUtil.getAN(b, 411, 2);
		treatStartDt = IfFieldUtil.getN(b, 413, 8);
		hospCd = IfFieldUtil.getAN(b, 421, 8);
		subDiagCd = IfFieldUtil.getAN(b, 429, 6);
		foreignYn = IfFieldUtil.getAN(b, 435, 1);
		drugAmt = IfFieldUtil.getN(b, 436, 13);
		birthDt = IfFieldUtil.getN(b, 449, 8);
		telNo = IfFieldUtil.getAN(b, 457, 15);
		zipCd = IfFieldUtil.getAN(b, 472, 6);
		sexCd = IfFieldUtil.getAN(b, 478, 1);
		accidentCn = IfFieldUtil.getAN(b, 479, 200);
		ciNo = IfFieldUtil.getAN(b, 679, 88);
		inpatientDays = IfFieldUtil.getN(b, 767, 4);
		custNm = IfFieldUtil.getAN(b, 771, 40);
		addr2 = IfFieldUtil.getAN(b, 811, 100);
		claimNo = IfFieldUtil.getAN(b, 911, 20);
		fullCoveredAmt = IfFieldUtil.getN(b, 931, 13);
		receiptNo = IfFieldUtil.getAN(b, 944, 20);
		accidentDt = IfFieldUtil.getN(b, 964, 8);
		payAmt = IfFieldUtil.getN(b, 972, 13);
		claimTypeCd = IfFieldUtil.getAN(b, 985, 2);
		payDt = IfFieldUtil.getN(b, 987, 8);
		denyReasonCd = IfFieldUtil.getAN(b, 995, 3);
		filler = IfFieldUtil.getAN(b, 998, 100);
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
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

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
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

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getTreatEndDt() {
		return treatEndDt;
	}

	public void setTreatEndDt(String treatEndDt) {
		this.treatEndDt = treatEndDt;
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

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getInpatientDays() {
		return inpatientDays;
	}

	public void setInpatientDays(String inpatientDays) {
		this.inpatientDays = inpatientDays;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC09ReqMsg[");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
