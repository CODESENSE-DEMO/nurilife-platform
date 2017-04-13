package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN01ReqMsg.java
 * @Description : [NTS 국세청] 연말정산 보험료 납입내역 요청 전문 (전문코드 N0100, 본문 911 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.04.24     권혁진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  상품코드                 AN    10      0
 *   2  휴대폰번호                AN    15     10
 *   3  상품분류                 AN     2     25
 *   4  직업코드                 AN     6     27
 *   5  생년월일                 N      8     33
 *   6  대표특약코드               AN    10     41
 *   7  징수의무자사업자번호           AN    10     51
 *   8  계약자주민번호              AN    13     61
 *   9  기본주소                 AN   100     74
 *  10  해지일                  N      8    174
 *  11  피보험자명                AN    40    182
 *  12  전화번호                 AN    15    222
 *  13  공제구분                 AN     2    237
 *  14  해지사유                 AN     2    239
 *  15  성별                   AN     1    241
 *  16  증권번호                 AN    20    242
 *  17  납입주기                 AN     2    262
 *  18  납입기간                 N      3    264
 *  19  납입보험료                N     13    267
 *  20  공제대상금액               N     13    280
 *  21  외국인여부                AN     1    293
 *  22  실효일                  N      8    294
 *  23  우편번호                 AN     6    302
 *  24  연계정보(CI)             AN    88    308
 *  25  지방소득세                N     13    396
 *  26  특약수                  N      3    409
 *  27  고객명                  AN    40    412
 *  28  계약일                  N      8    452
 *  29  만기일                  N      8    460
 *  30  계약자명                 AN    40    468
 *  31  상품명                  AN    60    508
 *  32  보험기간                 N      3    568
 *  33  이메일                  AN    60    571
 *  34  보험료                  N     13    631
 *  35  귀속년도                 N      4    644
 *  36  수익자명                 AN    40    648
 *  37  상세주소                 AN   100    688
 *  38  고객등급                 AN     2    788
 *  39  소득금액                 N     13    790
 *  40  지급월                  N      2    803
 *  41  계약상태                 AN     2    805
 *  42  피보험자주민번호             AN    13    807
 *  43  원천징수세액               N     13    820
 *  44  주민등록번호               AN    13    833
 *  45  가입금액                 N     15    846
 *  46  예비                   AN    50    861
 * </pre>
 */
public class NtsN01ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "N0100";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 911;

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 징수의무자사업자번호 (AN 10) */
	private String payerBizNo = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 공제구분 (AN 2) */
	private String taxTypeCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 원천징수세액 (N 13) */
	private String withholdAmt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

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
		IfFieldUtil.putAN(b, 0, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 10, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 25, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 27, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 33, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 41, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 51, 10, payerBizNo); // 징수의무자사업자번호
		IfFieldUtil.putAN(b, 61, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 74, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 174, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 182, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 222, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 237, 2, taxTypeCd); // 공제구분
		IfFieldUtil.putAN(b, 239, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 241, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 242, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 262, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 264, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 267, 13, paidAmt); // 납입보험료
		IfFieldUtil.putN(b, 280, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putAN(b, 293, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 294, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 302, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 308, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 396, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putN(b, 409, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 412, 40, custNm); // 고객명
		IfFieldUtil.putN(b, 452, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 460, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 468, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 508, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 568, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 571, 60, email); // 이메일
		IfFieldUtil.putN(b, 631, 13, premium); // 보험료
		IfFieldUtil.putN(b, 644, 4, taxYear); // 귀속년도
		IfFieldUtil.putAN(b, 648, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 688, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 788, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 790, 13, incomeAmt); // 소득금액
		IfFieldUtil.putN(b, 803, 2, payMonth); // 지급월
		IfFieldUtil.putAN(b, 805, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 807, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 820, 13, withholdAmt); // 원천징수세액
		IfFieldUtil.putAN(b, 833, 13, juminNo); // 주민등록번호
		IfFieldUtil.putN(b, 846, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 861, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		prodCd = IfFieldUtil.getAN(b, 0, 10);
		mobileNo = IfFieldUtil.getAN(b, 10, 15);
		prodTypeCd = IfFieldUtil.getAN(b, 25, 2);
		jobCd = IfFieldUtil.getAN(b, 27, 6);
		birthDt = IfFieldUtil.getN(b, 33, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 41, 10);
		payerBizNo = IfFieldUtil.getAN(b, 51, 10);
		contractorJuminNo = IfFieldUtil.getAN(b, 61, 13);
		addr1 = IfFieldUtil.getAN(b, 74, 100);
		cancelDt = IfFieldUtil.getN(b, 174, 8);
		insuredNm = IfFieldUtil.getAN(b, 182, 40);
		telNo = IfFieldUtil.getAN(b, 222, 15);
		taxTypeCd = IfFieldUtil.getAN(b, 237, 2);
		cancelReasonCd = IfFieldUtil.getAN(b, 239, 2);
		sexCd = IfFieldUtil.getAN(b, 241, 1);
		contNo = IfFieldUtil.getAN(b, 242, 20);
		payCycleCd = IfFieldUtil.getAN(b, 262, 2);
		payTermYy = IfFieldUtil.getN(b, 264, 3);
		paidAmt = IfFieldUtil.getN(b, 267, 13);
		deductAmt = IfFieldUtil.getN(b, 280, 13);
		foreignYn = IfFieldUtil.getAN(b, 293, 1);
		lapseDt = IfFieldUtil.getN(b, 294, 8);
		zipCd = IfFieldUtil.getAN(b, 302, 6);
		ciNo = IfFieldUtil.getAN(b, 308, 88);
		localTaxAmt = IfFieldUtil.getN(b, 396, 13);
		riderCnt = IfFieldUtil.getN(b, 409, 3);
		custNm = IfFieldUtil.getAN(b, 412, 40);
		contDt = IfFieldUtil.getN(b, 452, 8);
		expDt = IfFieldUtil.getN(b, 460, 8);
		contractorNm = IfFieldUtil.getAN(b, 468, 40);
		prodNm = IfFieldUtil.getAN(b, 508, 60);
		insTermYy = IfFieldUtil.getN(b, 568, 3);
		email = IfFieldUtil.getAN(b, 571, 60);
		premium = IfFieldUtil.getN(b, 631, 13);
		taxYear = IfFieldUtil.getN(b, 644, 4);
		benefNm = IfFieldUtil.getAN(b, 648, 40);
		addr2 = IfFieldUtil.getAN(b, 688, 100);
		custGradeCd = IfFieldUtil.getAN(b, 788, 2);
		incomeAmt = IfFieldUtil.getN(b, 790, 13);
		payMonth = IfFieldUtil.getN(b, 803, 2);
		contStatCd = IfFieldUtil.getAN(b, 805, 2);
		insuredJuminNo = IfFieldUtil.getAN(b, 807, 13);
		withholdAmt = IfFieldUtil.getN(b, 820, 13);
		juminNo = IfFieldUtil.getAN(b, 833, 13);
		sumAssured = IfFieldUtil.getN(b, 846, 15);
		filler = IfFieldUtil.getAN(b, 861, 50);
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getPayerBizNo() {
		return payerBizNo;
	}

	public void setPayerBizNo(String payerBizNo) {
		this.payerBizNo = payerBizNo;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getTaxTypeCd() {
		return taxTypeCd;
	}

	public void setTaxTypeCd(String taxTypeCd) {
		this.taxTypeCd = taxTypeCd;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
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

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getWithholdAmt() {
		return withholdAmt;
	}

	public void setWithholdAmt(String withholdAmt) {
		this.withholdAmt = withholdAmt;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN01ReqMsg[");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("payerBizNo=").append(payerBizNo).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("taxTypeCd=").append(taxTypeCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("withholdAmt=").append(withholdAmt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
