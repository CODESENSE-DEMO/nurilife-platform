package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN01ResMsg.java
 * @Description : [NTS 국세청] 연말정산 보험료 납입내역 응답 전문 (전문코드 N0110, 본문 970 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.08.01     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  성별                   AN     1    104
 *   4  보험료                  N     13    105
 *   5  해지사유                 AN     2    118
 *   6  납입보험료                N     13    120
 *   7  상품명                  AN    60    133
 *   8  기본주소                 AN   100    193
 *   9  보험기간                 N      3    293
 *  10  징수의무자사업자번호           AN    10    296
 *  11  대표특약코드               AN    10    306
 *  12  고객명                  AN    40    316
 *  13  계약상태                 AN     2    356
 *  14  특약수                  N      3    358
 *  15  주민등록번호               AN    13    361
 *  16  휴대폰번호                AN    15    374
 *  17  상품코드                 AN    10    389
 *  18  생년월일                 N      8    399
 *  19  수익자명                 AN    40    407
 *  20  고객등급                 AN     2    447
 *  21  직업코드                 AN     6    449
 *  22  피보험자주민번호             AN    13    455
 *  23  만기일                  N      8    468
 *  24  피보험자명                AN    40    476
 *  25  소득금액                 N     13    516
 *  26  연계정보(CI)             AN    88    529
 *  27  납입기간                 N      3    617
 *  28  증권번호                 AN    20    620
 *  29  외국인여부                AN     1    640
 *  30  계약자주민번호              AN    13    641
 *  31  계약자명                 AN    40    654
 *  32  공제대상금액               N     13    694
 *  33  실효일                  N      8    707
 *  34  원천징수세액               N     13    715
 *  35  공제구분                 AN     2    728
 *  36  귀속년도                 N      4    730
 *  37  이메일                  AN    60    734
 *  38  우편번호                 AN     6    794
 *  39  가입금액                 N     15    800
 *  40  지방소득세                N     13    815
 *  41  상세주소                 AN   100    828
 *  42  지급월                  N      2    928
 *  43  상품분류                 AN     2    930
 *  44  해지일                  N      8    932
 *  45  예비                   AN    30    940
 * </pre>
 */
public class NtsN01ResMsg extends IfMsgBase {

	public static final String MSG_CD = "N0110";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 970;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 징수의무자사업자번호 (AN 10) */
	private String payerBizNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 원천징수세액 (N 13) */
	private String withholdAmt = "";

	/** 공제구분 (AN 2) */
	private String taxTypeCd = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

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
		IfFieldUtil.putAN(b, 104, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 105, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 118, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 120, 13, paidAmt); // 납입보험료
		IfFieldUtil.putAN(b, 133, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 193, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 293, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 296, 10, payerBizNo); // 징수의무자사업자번호
		IfFieldUtil.putAN(b, 306, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 316, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 356, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 358, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 361, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 374, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 389, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 399, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 407, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 447, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 449, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 455, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 468, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 476, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 516, 13, incomeAmt); // 소득금액
		IfFieldUtil.putAN(b, 529, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 617, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 620, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 640, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 641, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 654, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 694, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putN(b, 707, 8, lapseDt); // 실효일
		IfFieldUtil.putN(b, 715, 13, withholdAmt); // 원천징수세액
		IfFieldUtil.putAN(b, 728, 2, taxTypeCd); // 공제구분
		IfFieldUtil.putN(b, 730, 4, taxYear); // 귀속년도
		IfFieldUtil.putAN(b, 734, 60, email); // 이메일
		IfFieldUtil.putAN(b, 794, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 800, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 815, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putAN(b, 828, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 928, 2, payMonth); // 지급월
		IfFieldUtil.putAN(b, 930, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 932, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 940, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		sexCd = IfFieldUtil.getAN(b, 104, 1);
		premium = IfFieldUtil.getN(b, 105, 13);
		cancelReasonCd = IfFieldUtil.getAN(b, 118, 2);
		paidAmt = IfFieldUtil.getN(b, 120, 13);
		prodNm = IfFieldUtil.getAN(b, 133, 60);
		addr1 = IfFieldUtil.getAN(b, 193, 100);
		insTermYy = IfFieldUtil.getN(b, 293, 3);
		payerBizNo = IfFieldUtil.getAN(b, 296, 10);
		mainRiderCd = IfFieldUtil.getAN(b, 306, 10);
		custNm = IfFieldUtil.getAN(b, 316, 40);
		contStatCd = IfFieldUtil.getAN(b, 356, 2);
		riderCnt = IfFieldUtil.getN(b, 358, 3);
		juminNo = IfFieldUtil.getAN(b, 361, 13);
		mobileNo = IfFieldUtil.getAN(b, 374, 15);
		prodCd = IfFieldUtil.getAN(b, 389, 10);
		birthDt = IfFieldUtil.getN(b, 399, 8);
		benefNm = IfFieldUtil.getAN(b, 407, 40);
		custGradeCd = IfFieldUtil.getAN(b, 447, 2);
		jobCd = IfFieldUtil.getAN(b, 449, 6);
		insuredJuminNo = IfFieldUtil.getAN(b, 455, 13);
		expDt = IfFieldUtil.getN(b, 468, 8);
		insuredNm = IfFieldUtil.getAN(b, 476, 40);
		incomeAmt = IfFieldUtil.getN(b, 516, 13);
		ciNo = IfFieldUtil.getAN(b, 529, 88);
		payTermYy = IfFieldUtil.getN(b, 617, 3);
		contNo = IfFieldUtil.getAN(b, 620, 20);
		foreignYn = IfFieldUtil.getAN(b, 640, 1);
		contractorJuminNo = IfFieldUtil.getAN(b, 641, 13);
		contractorNm = IfFieldUtil.getAN(b, 654, 40);
		deductAmt = IfFieldUtil.getN(b, 694, 13);
		lapseDt = IfFieldUtil.getN(b, 707, 8);
		withholdAmt = IfFieldUtil.getN(b, 715, 13);
		taxTypeCd = IfFieldUtil.getAN(b, 728, 2);
		taxYear = IfFieldUtil.getN(b, 730, 4);
		email = IfFieldUtil.getAN(b, 734, 60);
		zipCd = IfFieldUtil.getAN(b, 794, 6);
		sumAssured = IfFieldUtil.getN(b, 800, 15);
		localTaxAmt = IfFieldUtil.getN(b, 815, 13);
		addr2 = IfFieldUtil.getAN(b, 828, 100);
		payMonth = IfFieldUtil.getN(b, 928, 2);
		prodTypeCd = IfFieldUtil.getAN(b, 930, 2);
		cancelDt = IfFieldUtil.getN(b, 932, 8);
		filler = IfFieldUtil.getAN(b, 940, 30);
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

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getPayerBizNo() {
		return payerBizNo;
	}

	public void setPayerBizNo(String payerBizNo) {
		this.payerBizNo = payerBizNo;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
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

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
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

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getIncomeAmt() {
		return incomeAmt;
	}

	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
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

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getPayMonth() {
		return payMonth;
	}

	public void setPayMonth(String payMonth) {
		this.payMonth = payMonth;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN01ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("payerBizNo=").append(payerBizNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("withholdAmt=").append(withholdAmt).append(", ");
		sb.append("taxTypeCd=").append(taxTypeCd).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
