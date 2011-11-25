package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN03ReqMsg.java
 * @Description : [NTS 국세청] 해약환급금 이자소득 지급명세 요청 전문 (전문코드 N0300, 본문 961 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.11.26     임재현        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  상품분류                 AN     2      0
 *   2  계약자주민번호              AN    13      2
 *   3  계약자명                 AN    40     15
 *   4  특약수                  N      3     55
 *   5  가입금액                 N     15     58
 *   6  주민등록번호               AN    13     73
 *   7  피보험자명                AN    40     86
 *   8  기본주소                 AN   100    126
 *   9  이메일                  AN    60    226
 *  10  상품코드                 AN    10    286
 *  11  성별                   AN     1    296
 *  12  귀속년도                 N      4    297
 *  13  상품명                  AN    60    301
 *  14  상세주소                 AN   100    361
 *  15  연계정보(CI)             AN    88    461
 *  16  피보험자주민번호             AN    13    549
 *  17  납입기간                 N      3    562
 *  18  해지일                  N      8    565
 *  19  실효일                  N      8    573
 *  20  납입주기                 AN     2    581
 *  21  징수의무자사업자번호           AN    10    583
 *  22  만기일                  N      8    593
 *  23  증권번호                 AN    20    601
 *  24  수익자명                 AN    40    621
 *  25  고객명                  AN    40    661
 *  26  외국인여부                AN     1    701
 *  27  전화번호                 AN    15    702
 *  28  공제대상금액               N     13    717
 *  29  원천징수세액               N     13    730
 *  30  공제구분                 AN     2    743
 *  31  보험료                  N     13    745
 *  32  소득금액                 N     13    758
 *  33  지방소득세                N     13    771
 *  34  고객등급                 AN     2    784
 *  35  계약일                  N      8    786
 *  36  직업코드                 AN     6    794
 *  37  지급월                  N      2    800
 *  38  계약상태                 AN     2    802
 *  39  대표특약코드               AN    10    804
 *  40  납입보험료                N     13    814
 *  41  우편번호                 AN     6    827
 *  42  생년월일                 N      8    833
 *  43  보험기간                 N      3    841
 *  44  휴대폰번호                AN    15    844
 *  45  해지사유                 AN     2    859
 *  46  예비                   AN   100    861
 * </pre>
 */
public class NtsN03ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "N0300";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 961;

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 징수의무자사업자번호 (AN 10) */
	private String payerBizNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 원천징수세액 (N 13) */
	private String withholdAmt = "";

	/** 공제구분 (AN 2) */
	private String taxTypeCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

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
		IfFieldUtil.putAN(b, 0, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 2, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 15, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 55, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 58, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 73, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 86, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 126, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 226, 60, email); // 이메일
		IfFieldUtil.putAN(b, 286, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 296, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 297, 4, taxYear); // 귀속년도
		IfFieldUtil.putAN(b, 301, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 361, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 461, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 549, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 562, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 565, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 573, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 581, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 583, 10, payerBizNo); // 징수의무자사업자번호
		IfFieldUtil.putN(b, 593, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 601, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 621, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 661, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 701, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 702, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 717, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putN(b, 730, 13, withholdAmt); // 원천징수세액
		IfFieldUtil.putAN(b, 743, 2, taxTypeCd); // 공제구분
		IfFieldUtil.putN(b, 745, 13, premium); // 보험료
		IfFieldUtil.putN(b, 758, 13, incomeAmt); // 소득금액
		IfFieldUtil.putN(b, 771, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putAN(b, 784, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 786, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 794, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 800, 2, payMonth); // 지급월
		IfFieldUtil.putAN(b, 802, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 804, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 814, 13, paidAmt); // 납입보험료
		IfFieldUtil.putAN(b, 827, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 833, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 841, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 844, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 859, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 861, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		prodTypeCd = IfFieldUtil.getAN(b, 0, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 2, 13);
		contractorNm = IfFieldUtil.getAN(b, 15, 40);
		riderCnt = IfFieldUtil.getN(b, 55, 3);
		sumAssured = IfFieldUtil.getN(b, 58, 15);
		juminNo = IfFieldUtil.getAN(b, 73, 13);
		insuredNm = IfFieldUtil.getAN(b, 86, 40);
		addr1 = IfFieldUtil.getAN(b, 126, 100);
		email = IfFieldUtil.getAN(b, 226, 60);
		prodCd = IfFieldUtil.getAN(b, 286, 10);
		sexCd = IfFieldUtil.getAN(b, 296, 1);
		taxYear = IfFieldUtil.getN(b, 297, 4);
		prodNm = IfFieldUtil.getAN(b, 301, 60);
		addr2 = IfFieldUtil.getAN(b, 361, 100);
		ciNo = IfFieldUtil.getAN(b, 461, 88);
		insuredJuminNo = IfFieldUtil.getAN(b, 549, 13);
		payTermYy = IfFieldUtil.getN(b, 562, 3);
		cancelDt = IfFieldUtil.getN(b, 565, 8);
		lapseDt = IfFieldUtil.getN(b, 573, 8);
		payCycleCd = IfFieldUtil.getAN(b, 581, 2);
		payerBizNo = IfFieldUtil.getAN(b, 583, 10);
		expDt = IfFieldUtil.getN(b, 593, 8);
		contNo = IfFieldUtil.getAN(b, 601, 20);
		benefNm = IfFieldUtil.getAN(b, 621, 40);
		custNm = IfFieldUtil.getAN(b, 661, 40);
		foreignYn = IfFieldUtil.getAN(b, 701, 1);
		telNo = IfFieldUtil.getAN(b, 702, 15);
		deductAmt = IfFieldUtil.getN(b, 717, 13);
		withholdAmt = IfFieldUtil.getN(b, 730, 13);
		taxTypeCd = IfFieldUtil.getAN(b, 743, 2);
		premium = IfFieldUtil.getN(b, 745, 13);
		incomeAmt = IfFieldUtil.getN(b, 758, 13);
		localTaxAmt = IfFieldUtil.getN(b, 771, 13);
		custGradeCd = IfFieldUtil.getAN(b, 784, 2);
		contDt = IfFieldUtil.getN(b, 786, 8);
		jobCd = IfFieldUtil.getAN(b, 794, 6);
		payMonth = IfFieldUtil.getN(b, 800, 2);
		contStatCd = IfFieldUtil.getAN(b, 802, 2);
		mainRiderCd = IfFieldUtil.getAN(b, 804, 10);
		paidAmt = IfFieldUtil.getN(b, 814, 13);
		zipCd = IfFieldUtil.getAN(b, 827, 6);
		birthDt = IfFieldUtil.getN(b, 833, 8);
		insTermYy = IfFieldUtil.getN(b, 841, 3);
		mobileNo = IfFieldUtil.getAN(b, 844, 15);
		cancelReasonCd = IfFieldUtil.getAN(b, 859, 2);
		filler = IfFieldUtil.getAN(b, 861, 100);
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getPayerBizNo() {
		return payerBizNo;
	}

	public void setPayerBizNo(String payerBizNo) {
		this.payerBizNo = payerBizNo;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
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

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getIncomeAmt() {
		return incomeAmt;
	}

	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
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

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN03ReqMsg[");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("payerBizNo=").append(payerBizNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("withholdAmt=").append(withholdAmt).append(", ");
		sb.append("taxTypeCd=").append(taxTypeCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
