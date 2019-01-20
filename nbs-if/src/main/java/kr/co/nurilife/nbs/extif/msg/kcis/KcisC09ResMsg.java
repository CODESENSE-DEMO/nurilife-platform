package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC09ResMsg.java
 * @Description : [KCIS 한국신용정보원] 보험사기 혐의정보 조회 응답 전문 (전문코드 C0910, 본문 1202 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2019.01.01     박지영        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  진료종료일                N      8    104
 *   4  입원일수                 N      4    112
 *   5  지급일                  N      8    116
 *   6  영수증번호                AN    20    124
 *   7  직업코드                 AN     6    144
 *   8  이메일                  AN    60    150
 *   9  청구일                  N      8    210
 *  10  주상병코드                AN     6    218
 *  11  진료비총액                N     13    224
 *  12  요양기관기호               AN     8    237
 *  13  상세주소                 AN   100    245
 *  14  기본주소                 AN   100    345
 *  15  고객등급                 AN     2    445
 *  16  청구번호                 AN    20    447
 *  17  부상병코드                AN     6    467
 *  18  청구유형                 AN     2    473
 *  19  진료시작일                N      8    475
 *  20  수술코드                 AN     6    483
 *  21  사고일                  N      8    489
 *  22  급여본인부담금              N     13    497
 *  23  지급금액                 N     13    510
 *  24  휴대폰번호                AN    15    523
 *  25  통원횟수                 N      4    538
 *  26  전액본인부담금              N     13    542
 *  27  청구금액                 N     13    555
 *  28  전화번호                 AN    15    568
 *  29  사고내용                 AN   200    583
 *  30  성별                   AN     1    783
 *  31  비급여금액                N     13    784
 *  32  약제비                  N     13    797
 *  33  부지급사유                AN     3    810
 *  34  생년월일                 N      8    813
 *  35  연계정보(CI)             AN    88    821
 *  36  의사면허번호               AN    10    909
 *  37  사고장소                 AN    60    919
 *  38  진료과목                 AN     2    979
 *  39  요양기관명                AN    60    981
 *  40  외국인여부                AN     1   1041
 *  41  주민등록번호               AN    13   1042
 *  42  고객명                  AN    40   1055
 *  43  우편번호                 AN     6   1095
 *  44  조사여부                 AN     1   1101
 *  45  예비                   AN   100   1102
 * </pre>
 */
public class KcisC09ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0910";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 1202;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 진료종료일 (N 8) */
	private String treatEndDt = "";

	/** 입원일수 (N 4) */
	private String inpatientDays = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 영수증번호 (AN 20) */
	private String receiptNo = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 주상병코드 (AN 6) */
	private String diagCd = "";

	/** 진료비총액 (N 13) */
	private String totalAmt = "";

	/** 요양기관기호 (AN 8) */
	private String hospCd = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 진료시작일 (N 8) */
	private String treatStartDt = "";

	/** 수술코드 (AN 6) */
	private String surgeryCd = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 통원횟수 (N 4) */
	private String outpatientCnt = "";

	/** 전액본인부담금 (N 13) */
	private String fullCoveredAmt = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 비급여금액 (N 13) */
	private String nonCoveredAmt = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 의사면허번호 (AN 10) */
	private String doctorLicenseNo = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 요양기관명 (AN 60) */
	private String hospNm = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putN(b, 104, 8, treatEndDt); // 진료종료일
		IfFieldUtil.putN(b, 112, 4, inpatientDays); // 입원일수
		IfFieldUtil.putN(b, 116, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 124, 20, receiptNo); // 영수증번호
		IfFieldUtil.putAN(b, 144, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 150, 60, email); // 이메일
		IfFieldUtil.putN(b, 210, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 218, 6, diagCd); // 주상병코드
		IfFieldUtil.putN(b, 224, 13, totalAmt); // 진료비총액
		IfFieldUtil.putAN(b, 237, 8, hospCd); // 요양기관기호
		IfFieldUtil.putAN(b, 245, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 345, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 445, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 447, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 467, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 473, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putN(b, 475, 8, treatStartDt); // 진료시작일
		IfFieldUtil.putAN(b, 483, 6, surgeryCd); // 수술코드
		IfFieldUtil.putN(b, 489, 8, accidentDt); // 사고일
		IfFieldUtil.putN(b, 497, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putN(b, 510, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 523, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 538, 4, outpatientCnt); // 통원횟수
		IfFieldUtil.putN(b, 542, 13, fullCoveredAmt); // 전액본인부담금
		IfFieldUtil.putN(b, 555, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 568, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 583, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 783, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 784, 13, nonCoveredAmt); // 비급여금액
		IfFieldUtil.putN(b, 797, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 810, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 813, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 821, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 909, 10, doctorLicenseNo); // 의사면허번호
		IfFieldUtil.putAN(b, 919, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 979, 2, deptCd); // 진료과목
		IfFieldUtil.putAN(b, 981, 60, hospNm); // 요양기관명
		IfFieldUtil.putAN(b, 1041, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 1042, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 1055, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 1095, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 1101, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 1102, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		treatEndDt = IfFieldUtil.getN(b, 104, 8);
		inpatientDays = IfFieldUtil.getN(b, 112, 4);
		payDt = IfFieldUtil.getN(b, 116, 8);
		receiptNo = IfFieldUtil.getAN(b, 124, 20);
		jobCd = IfFieldUtil.getAN(b, 144, 6);
		email = IfFieldUtil.getAN(b, 150, 60);
		claimDt = IfFieldUtil.getN(b, 210, 8);
		diagCd = IfFieldUtil.getAN(b, 218, 6);
		totalAmt = IfFieldUtil.getN(b, 224, 13);
		hospCd = IfFieldUtil.getAN(b, 237, 8);
		addr2 = IfFieldUtil.getAN(b, 245, 100);
		addr1 = IfFieldUtil.getAN(b, 345, 100);
		custGradeCd = IfFieldUtil.getAN(b, 445, 2);
		claimNo = IfFieldUtil.getAN(b, 447, 20);
		subDiagCd = IfFieldUtil.getAN(b, 467, 6);
		claimTypeCd = IfFieldUtil.getAN(b, 473, 2);
		treatStartDt = IfFieldUtil.getN(b, 475, 8);
		surgeryCd = IfFieldUtil.getAN(b, 483, 6);
		accidentDt = IfFieldUtil.getN(b, 489, 8);
		coveredAmt = IfFieldUtil.getN(b, 497, 13);
		payAmt = IfFieldUtil.getN(b, 510, 13);
		mobileNo = IfFieldUtil.getAN(b, 523, 15);
		outpatientCnt = IfFieldUtil.getN(b, 538, 4);
		fullCoveredAmt = IfFieldUtil.getN(b, 542, 13);
		claimAmt = IfFieldUtil.getN(b, 555, 13);
		telNo = IfFieldUtil.getAN(b, 568, 15);
		accidentCn = IfFieldUtil.getAN(b, 583, 200);
		sexCd = IfFieldUtil.getAN(b, 783, 1);
		nonCoveredAmt = IfFieldUtil.getN(b, 784, 13);
		drugAmt = IfFieldUtil.getN(b, 797, 13);
		denyReasonCd = IfFieldUtil.getAN(b, 810, 3);
		birthDt = IfFieldUtil.getN(b, 813, 8);
		ciNo = IfFieldUtil.getAN(b, 821, 88);
		doctorLicenseNo = IfFieldUtil.getAN(b, 909, 10);
		accidentPlace = IfFieldUtil.getAN(b, 919, 60);
		deptCd = IfFieldUtil.getAN(b, 979, 2);
		hospNm = IfFieldUtil.getAN(b, 981, 60);
		foreignYn = IfFieldUtil.getAN(b, 1041, 1);
		juminNo = IfFieldUtil.getAN(b, 1042, 13);
		custNm = IfFieldUtil.getAN(b, 1055, 40);
		zipCd = IfFieldUtil.getAN(b, 1095, 6);
		investYn = IfFieldUtil.getAN(b, 1101, 1);
		filler = IfFieldUtil.getAN(b, 1102, 100);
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

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getDiagCd() {
		return diagCd;
	}

	public void setDiagCd(String diagCd) {
		this.diagCd = diagCd;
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

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getTreatStartDt() {
		return treatStartDt;
	}

	public void setTreatStartDt(String treatStartDt) {
		this.treatStartDt = treatStartDt;
	}

	public String getSurgeryCd() {
		return surgeryCd;
	}

	public void setSurgeryCd(String surgeryCd) {
		this.surgeryCd = surgeryCd;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getOutpatientCnt() {
		return outpatientCnt;
	}

	public void setOutpatientCnt(String outpatientCnt) {
		this.outpatientCnt = outpatientCnt;
	}

	public String getFullCoveredAmt() {
		return fullCoveredAmt;
	}

	public void setFullCoveredAmt(String fullCoveredAmt) {
		this.fullCoveredAmt = fullCoveredAmt;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getNonCoveredAmt() {
		return nonCoveredAmt;
	}

	public void setNonCoveredAmt(String nonCoveredAmt) {
		this.nonCoveredAmt = nonCoveredAmt;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getDoctorLicenseNo() {
		return doctorLicenseNo;
	}

	public void setDoctorLicenseNo(String doctorLicenseNo) {
		this.doctorLicenseNo = doctorLicenseNo;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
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

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC09ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("treatEndDt=").append(treatEndDt).append(", ");
		sb.append("inpatientDays=").append(inpatientDays).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("receiptNo=").append(receiptNo).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("diagCd=").append(diagCd).append(", ");
		sb.append("totalAmt=").append(totalAmt).append(", ");
		sb.append("hospCd=").append(hospCd).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("treatStartDt=").append(treatStartDt).append(", ");
		sb.append("surgeryCd=").append(surgeryCd).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("outpatientCnt=").append(outpatientCnt).append(", ");
		sb.append("fullCoveredAmt=").append(fullCoveredAmt).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("nonCoveredAmt=").append(nonCoveredAmt).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("doctorLicenseNo=").append(doctorLicenseNo).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("hospNm=").append(hospNm).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
