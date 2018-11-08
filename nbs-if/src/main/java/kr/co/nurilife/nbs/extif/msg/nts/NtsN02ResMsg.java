package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN02ResMsg.java
 * @Description : [NTS 국세청] 연금소득 지급명세 응답 전문 (전문코드 N0210, 본문 692 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.11.26     강민호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  연계정보(CI)             AN    88    104
 *   4  고객등급                 AN     2    192
 *   5  직업코드                 AN     6    194
 *   6  지급월                  N      2    200
 *   7  원천징수세액               N     13    202
 *   8  공제대상금액               N     13    215
 *   9  우편번호                 AN     6    228
 *  10  주민등록번호               AN    13    234
 *  11  상세주소                 AN   100    247
 *  12  소득금액                 N     13    347
 *  13  이메일                  AN    60    360
 *  14  고객명                  AN    40    420
 *  15  휴대폰번호                AN    15    460
 *  16  성별                   AN     1    475
 *  17  기본주소                 AN   100    476
 *  18  외국인여부                AN     1    576
 *  19  공제구분                 AN     2    577
 *  20  징수의무자사업자번호           AN    10    579
 *  21  납입보험료                N     13    589
 *  22  지방소득세                N     13    602
 *  23  생년월일                 N      8    615
 *  24  귀속년도                 N      4    623
 *  25  전화번호                 AN    15    627
 *  26  예비                   AN    50    642
 * </pre>
 */
public class NtsN02ResMsg extends IfMsgBase {

	public static final String MSG_CD = "N0210";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 692;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 원천징수세액 (N 13) */
	private String withholdAmt = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 공제구분 (AN 2) */
	private String taxTypeCd = "";

	/** 징수의무자사업자번호 (AN 10) */
	private String payerBizNo = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 192, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 194, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 200, 2, payMonth); // 지급월
		IfFieldUtil.putN(b, 202, 13, withholdAmt); // 원천징수세액
		IfFieldUtil.putN(b, 215, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putAN(b, 228, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 234, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 247, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 347, 13, incomeAmt); // 소득금액
		IfFieldUtil.putAN(b, 360, 60, email); // 이메일
		IfFieldUtil.putAN(b, 420, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 460, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 475, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 476, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 576, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 577, 2, taxTypeCd); // 공제구분
		IfFieldUtil.putAN(b, 579, 10, payerBizNo); // 징수의무자사업자번호
		IfFieldUtil.putN(b, 589, 13, paidAmt); // 납입보험료
		IfFieldUtil.putN(b, 602, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putN(b, 615, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 623, 4, taxYear); // 귀속년도
		IfFieldUtil.putAN(b, 627, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 642, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		ciNo = IfFieldUtil.getAN(b, 104, 88);
		custGradeCd = IfFieldUtil.getAN(b, 192, 2);
		jobCd = IfFieldUtil.getAN(b, 194, 6);
		payMonth = IfFieldUtil.getN(b, 200, 2);
		withholdAmt = IfFieldUtil.getN(b, 202, 13);
		deductAmt = IfFieldUtil.getN(b, 215, 13);
		zipCd = IfFieldUtil.getAN(b, 228, 6);
		juminNo = IfFieldUtil.getAN(b, 234, 13);
		addr2 = IfFieldUtil.getAN(b, 247, 100);
		incomeAmt = IfFieldUtil.getN(b, 347, 13);
		email = IfFieldUtil.getAN(b, 360, 60);
		custNm = IfFieldUtil.getAN(b, 420, 40);
		mobileNo = IfFieldUtil.getAN(b, 460, 15);
		sexCd = IfFieldUtil.getAN(b, 475, 1);
		addr1 = IfFieldUtil.getAN(b, 476, 100);
		foreignYn = IfFieldUtil.getAN(b, 576, 1);
		taxTypeCd = IfFieldUtil.getAN(b, 577, 2);
		payerBizNo = IfFieldUtil.getAN(b, 579, 10);
		paidAmt = IfFieldUtil.getN(b, 589, 13);
		localTaxAmt = IfFieldUtil.getN(b, 602, 13);
		birthDt = IfFieldUtil.getN(b, 615, 8);
		taxYear = IfFieldUtil.getN(b, 623, 4);
		telNo = IfFieldUtil.getAN(b, 627, 15);
		filler = IfFieldUtil.getAN(b, 642, 50);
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

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getPayMonth() {
		return payMonth;
	}

	public void setPayMonth(String payMonth) {
		this.payMonth = payMonth;
	}

	public String getWithholdAmt() {
		return withholdAmt;
	}

	public void setWithholdAmt(String withholdAmt) {
		this.withholdAmt = withholdAmt;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getTaxTypeCd() {
		return taxTypeCd;
	}

	public void setTaxTypeCd(String taxTypeCd) {
		this.taxTypeCd = taxTypeCd;
	}

	public String getPayerBizNo() {
		return payerBizNo;
	}

	public void setPayerBizNo(String payerBizNo) {
		this.payerBizNo = payerBizNo;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN02ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("withholdAmt=").append(withholdAmt).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("taxTypeCd=").append(taxTypeCd).append(", ");
		sb.append("payerBizNo=").append(payerBizNo).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
