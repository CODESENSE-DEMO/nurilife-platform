package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN04ReqMsg.java
 * @Description : [NTS 국세청] 보험금 기타소득 지급명세 요청 전문 (전문코드 N0400, 본문 896 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.01.07     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  이메일                  AN    60      0
 *   2  납입보험료                N     13     60
 *   3  소득금액                 N     13     73
 *   4  원천징수세액               N     13     86
 *   5  청구금액                 N     13     99
 *   6  기본주소                 AN   100    112
 *   7  생년월일                 N      8    212
 *   8  전화번호                 AN    15    220
 *   9  지방소득세                N     13    235
 *  10  주민등록번호               AN    13    248
 *  11  연계정보(CI)             AN    88    261
 *  12  징수의무자사업자번호           AN    10    349
 *  13  지급월                  N      2    359
 *  14  성별                   AN     1    361
 *  15  고객명                  AN    40    362
 *  16  휴대폰번호                AN    15    402
 *  17  공제대상금액               N     13    417
 *  18  공제구분                 AN     2    430
 *  19  사고장소                 AN    60    432
 *  20  청구유형                 AN     2    492
 *  21  고객등급                 AN     2    494
 *  22  지급일                  N      8    496
 *  23  조사여부                 AN     1    504
 *  24  사고내용                 AN   200    505
 *  25  우편번호                 AN     6    705
 *  26  직업코드                 AN     6    711
 *  27  청구일                  N      8    717
 *  28  외국인여부                AN     1    725
 *  29  지급금액                 N     13    726
 *  30  청구번호                 AN    20    739
 *  31  상세주소                 AN   100    759
 *  32  부지급사유                AN     3    859
 *  33  귀속년도                 N      4    862
 *  34  예비                   AN    30    866
 * </pre>
 */
public class NtsN04ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "N0400";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 896;

	/** 이메일 (AN 60) */
	private String email = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 원천징수세액 (N 13) */
	private String withholdAmt = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 징수의무자사업자번호 (AN 10) */
	private String payerBizNo = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 공제구분 (AN 2) */
	private String taxTypeCd = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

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
		IfFieldUtil.putAN(b, 0, 60, email); // 이메일
		IfFieldUtil.putN(b, 60, 13, paidAmt); // 납입보험료
		IfFieldUtil.putN(b, 73, 13, incomeAmt); // 소득금액
		IfFieldUtil.putN(b, 86, 13, withholdAmt); // 원천징수세액
		IfFieldUtil.putN(b, 99, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 112, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 212, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 220, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 235, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putAN(b, 248, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 261, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 349, 10, payerBizNo); // 징수의무자사업자번호
		IfFieldUtil.putN(b, 359, 2, payMonth); // 지급월
		IfFieldUtil.putAN(b, 361, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 362, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 402, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 417, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putAN(b, 430, 2, taxTypeCd); // 공제구분
		IfFieldUtil.putAN(b, 432, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 492, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 494, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 496, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 504, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 505, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 705, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 711, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 717, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 725, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 726, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 739, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 759, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 859, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 862, 4, taxYear); // 귀속년도
		IfFieldUtil.putAN(b, 866, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		email = IfFieldUtil.getAN(b, 0, 60);
		paidAmt = IfFieldUtil.getN(b, 60, 13);
		incomeAmt = IfFieldUtil.getN(b, 73, 13);
		withholdAmt = IfFieldUtil.getN(b, 86, 13);
		claimAmt = IfFieldUtil.getN(b, 99, 13);
		addr1 = IfFieldUtil.getAN(b, 112, 100);
		birthDt = IfFieldUtil.getN(b, 212, 8);
		telNo = IfFieldUtil.getAN(b, 220, 15);
		localTaxAmt = IfFieldUtil.getN(b, 235, 13);
		juminNo = IfFieldUtil.getAN(b, 248, 13);
		ciNo = IfFieldUtil.getAN(b, 261, 88);
		payerBizNo = IfFieldUtil.getAN(b, 349, 10);
		payMonth = IfFieldUtil.getN(b, 359, 2);
		sexCd = IfFieldUtil.getAN(b, 361, 1);
		custNm = IfFieldUtil.getAN(b, 362, 40);
		mobileNo = IfFieldUtil.getAN(b, 402, 15);
		deductAmt = IfFieldUtil.getN(b, 417, 13);
		taxTypeCd = IfFieldUtil.getAN(b, 430, 2);
		accidentPlace = IfFieldUtil.getAN(b, 432, 60);
		claimTypeCd = IfFieldUtil.getAN(b, 492, 2);
		custGradeCd = IfFieldUtil.getAN(b, 494, 2);
		payDt = IfFieldUtil.getN(b, 496, 8);
		investYn = IfFieldUtil.getAN(b, 504, 1);
		accidentCn = IfFieldUtil.getAN(b, 505, 200);
		zipCd = IfFieldUtil.getAN(b, 705, 6);
		jobCd = IfFieldUtil.getAN(b, 711, 6);
		claimDt = IfFieldUtil.getN(b, 717, 8);
		foreignYn = IfFieldUtil.getAN(b, 725, 1);
		payAmt = IfFieldUtil.getN(b, 726, 13);
		claimNo = IfFieldUtil.getAN(b, 739, 20);
		addr2 = IfFieldUtil.getAN(b, 759, 100);
		denyReasonCd = IfFieldUtil.getAN(b, 859, 3);
		taxYear = IfFieldUtil.getN(b, 862, 4);
		filler = IfFieldUtil.getAN(b, 866, 30);
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getIncomeAmt() {
		return incomeAmt;
	}

	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	public String getWithholdAmt() {
		return withholdAmt;
	}

	public void setWithholdAmt(String withholdAmt) {
		this.withholdAmt = withholdAmt;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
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

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getPayerBizNo() {
		return payerBizNo;
	}

	public void setPayerBizNo(String payerBizNo) {
		this.payerBizNo = payerBizNo;
	}

	public String getPayMonth() {
		return payMonth;
	}

	public void setPayMonth(String payMonth) {
		this.payMonth = payMonth;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getTaxTypeCd() {
		return taxTypeCd;
	}

	public void setTaxTypeCd(String taxTypeCd) {
		this.taxTypeCd = taxTypeCd;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN04ReqMsg[");
		sb.append("email=").append(email).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("withholdAmt=").append(withholdAmt).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("payerBizNo=").append(payerBizNo).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("taxTypeCd=").append(taxTypeCd).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
