package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN02ReqMsg.java
 * @Description : [NTS 국세청] 연금소득 지급명세 요청 전문 (전문코드 N0200, 본문 568 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.02.17     정수진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  직업코드                 AN     6      0
 *   2  주민등록번호               AN    13      6
 *   3  성별                   AN     1     19
 *   4  생년월일                 N      8     20
 *   5  상세주소                 AN   100     28
 *   6  소득금액                 N     13    128
 *   7  지급월                  N      2    141
 *   8  고객명                  AN    40    143
 *   9  기본주소                 AN   100    183
 *  10  고객등급                 AN     2    283
 *  11  전화번호                 AN    15    285
 *  12  우편번호                 AN     6    300
 *  13  이메일                  AN    60    306
 *  14  지방소득세                N     13    366
 *  15  휴대폰번호                AN    15    379
 *  16  귀속년도                 N      4    394
 *  17  납입보험료                N     13    398
 *  18  외국인여부                AN     1    411
 *  19  징수의무자사업자번호           AN    10    412
 *  20  원천징수세액               N     13    422
 *  21  공제구분                 AN     2    435
 *  22  연계정보(CI)             AN    88    437
 *  23  공제대상금액               N     13    525
 *  24  예비                   AN    30    538
 * </pre>
 */
public class NtsN02ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "N0200";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 568;

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 징수의무자사업자번호 (AN 10) */
	private String payerBizNo = "";

	/** 원천징수세액 (N 13) */
	private String withholdAmt = "";

	/** 공제구분 (AN 2) */
	private String taxTypeCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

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
		IfFieldUtil.putAN(b, 0, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 6, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 19, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 20, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 28, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 128, 13, incomeAmt); // 소득금액
		IfFieldUtil.putN(b, 141, 2, payMonth); // 지급월
		IfFieldUtil.putAN(b, 143, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 183, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 283, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 285, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 300, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 306, 60, email); // 이메일
		IfFieldUtil.putN(b, 366, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putAN(b, 379, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 394, 4, taxYear); // 귀속년도
		IfFieldUtil.putN(b, 398, 13, paidAmt); // 납입보험료
		IfFieldUtil.putAN(b, 411, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 412, 10, payerBizNo); // 징수의무자사업자번호
		IfFieldUtil.putN(b, 422, 13, withholdAmt); // 원천징수세액
		IfFieldUtil.putAN(b, 435, 2, taxTypeCd); // 공제구분
		IfFieldUtil.putAN(b, 437, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 525, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putAN(b, 538, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		jobCd = IfFieldUtil.getAN(b, 0, 6);
		juminNo = IfFieldUtil.getAN(b, 6, 13);
		sexCd = IfFieldUtil.getAN(b, 19, 1);
		birthDt = IfFieldUtil.getN(b, 20, 8);
		addr2 = IfFieldUtil.getAN(b, 28, 100);
		incomeAmt = IfFieldUtil.getN(b, 128, 13);
		payMonth = IfFieldUtil.getN(b, 141, 2);
		custNm = IfFieldUtil.getAN(b, 143, 40);
		addr1 = IfFieldUtil.getAN(b, 183, 100);
		custGradeCd = IfFieldUtil.getAN(b, 283, 2);
		telNo = IfFieldUtil.getAN(b, 285, 15);
		zipCd = IfFieldUtil.getAN(b, 300, 6);
		email = IfFieldUtil.getAN(b, 306, 60);
		localTaxAmt = IfFieldUtil.getN(b, 366, 13);
		mobileNo = IfFieldUtil.getAN(b, 379, 15);
		taxYear = IfFieldUtil.getN(b, 394, 4);
		paidAmt = IfFieldUtil.getN(b, 398, 13);
		foreignYn = IfFieldUtil.getAN(b, 411, 1);
		payerBizNo = IfFieldUtil.getAN(b, 412, 10);
		withholdAmt = IfFieldUtil.getN(b, 422, 13);
		taxTypeCd = IfFieldUtil.getAN(b, 435, 2);
		ciNo = IfFieldUtil.getAN(b, 437, 88);
		deductAmt = IfFieldUtil.getN(b, 525, 13);
		filler = IfFieldUtil.getAN(b, 538, 30);
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getIncomeAmt() {
		return incomeAmt;
	}

	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	public String getPayMonth() {
		return payMonth;
	}

	public void setPayMonth(String payMonth) {
		this.payMonth = payMonth;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getPayerBizNo() {
		return payerBizNo;
	}

	public void setPayerBizNo(String payerBizNo) {
		this.payerBizNo = payerBizNo;
	}

	public String getWithholdAmt() {
		return withholdAmt;
	}

	public void setWithholdAmt(String withholdAmt) {
		this.withholdAmt = withholdAmt;
	}

	public String getTaxTypeCd() {
		return taxTypeCd;
	}

	public void setTaxTypeCd(String taxTypeCd) {
		this.taxTypeCd = taxTypeCd;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN02ReqMsg[");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("payerBizNo=").append(payerBizNo).append(", ");
		sb.append("withholdAmt=").append(withholdAmt).append(", ");
		sb.append("taxTypeCd=").append(taxTypeCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
