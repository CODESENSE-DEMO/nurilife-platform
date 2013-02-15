package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC10ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 휴면보험금 정보 등록 요청 전문 (전문코드 C1000, 본문 830 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.02.13     한승우        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  생년월일                 N      8      0
 *   2  동의방법                 AN     2      8
 *   3  계약자명                 AN    40     10
 *   4  계약일                  N      8     50
 *   5  보험료                  N     13     58
 *   6  해지사유                 AN     2     71
 *   7  납입기간                 N      3     73
 *   8  보험기간                 N      3     76
 *   9  휴대폰번호                AN    15     79
 *  10  예금주명                 AN    30     94
 *  11  납입주기                 AN     2    124
 *  12  수익자명                 AN    40    126
 *  13  우편번호                 AN     6    166
 *  14  외국인여부                AN     1    172
 *  15  상품명                  AN    60    173
 *  16  특약수                  N      3    233
 *  17  만기일                  N      8    236
 *  18  주민등록번호               AN    13    244
 *  19  전화번호                 AN    15    257
 *  20  은행코드                 AN     3    272
 *  21  CMS이용기관코드            AN    10    275
 *  22  고객등급                 AN     2    285
 *  23  해지일                  N      8    287
 *  24  예금주생년월일/사업자번호        AN    13    295
 *  25  계약자주민번호              AN    13    308
 *  26  상품코드                 AN    10    321
 *  27  증권번호                 AN    20    331
 *  28  고객명                  AN    40    351
 *  29  수수료                  N      7    391
 *  30  동의일                  N      8    398
 *  31  이체금액                 N     13    406
 *  32  직업코드                 AN     6    419
 *  33  납부자번호                AN    20    425
 *  34  가입금액                 N     15    445
 *  35  대표특약코드               AN    10    460
 *  36  피보험자주민번호             AN    13    470
 *  37  성별                   AN     1    483
 *  38  기본주소                 AN   100    484
 *  39  이체일                  N      8    584
 *  40  연계정보(CI)             AN    88    592
 *  41  상품분류                 AN     2    680
 *  42  계약상태                 AN     2    682
 *  43  계좌번호                 AN    16    684
 *  44  피보험자명                AN    40    700
 *  45  이메일                  AN    60    740
 *  46  예비                   AN    30    800
 * </pre>
 */
public class KcisC10ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C1000";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 830;

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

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
		IfFieldUtil.putN(b, 0, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 8, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 10, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 50, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 58, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 71, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 73, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 76, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 79, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 94, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 124, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 126, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 166, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 172, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 173, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 233, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 236, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 244, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 257, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 272, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 275, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 285, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 287, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 295, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 308, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 321, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 331, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 351, 40, custNm); // 고객명
		IfFieldUtil.putN(b, 391, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 398, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 406, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 419, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 425, 20, payerNo); // 납부자번호
		IfFieldUtil.putN(b, 445, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 460, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 470, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 483, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 484, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 584, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 592, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 680, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 682, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 684, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 700, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 740, 60, email); // 이메일
		IfFieldUtil.putAN(b, 800, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		birthDt = IfFieldUtil.getN(b, 0, 8);
		agreeMethodCd = IfFieldUtil.getAN(b, 8, 2);
		contractorNm = IfFieldUtil.getAN(b, 10, 40);
		contDt = IfFieldUtil.getN(b, 50, 8);
		premium = IfFieldUtil.getN(b, 58, 13);
		cancelReasonCd = IfFieldUtil.getAN(b, 71, 2);
		payTermYy = IfFieldUtil.getN(b, 73, 3);
		insTermYy = IfFieldUtil.getN(b, 76, 3);
		mobileNo = IfFieldUtil.getAN(b, 79, 15);
		depositorNm = IfFieldUtil.getAN(b, 94, 30);
		payCycleCd = IfFieldUtil.getAN(b, 124, 2);
		benefNm = IfFieldUtil.getAN(b, 126, 40);
		zipCd = IfFieldUtil.getAN(b, 166, 6);
		foreignYn = IfFieldUtil.getAN(b, 172, 1);
		prodNm = IfFieldUtil.getAN(b, 173, 60);
		riderCnt = IfFieldUtil.getN(b, 233, 3);
		expDt = IfFieldUtil.getN(b, 236, 8);
		juminNo = IfFieldUtil.getAN(b, 244, 13);
		telNo = IfFieldUtil.getAN(b, 257, 15);
		bankCd = IfFieldUtil.getAN(b, 272, 3);
		cmsInstCd = IfFieldUtil.getAN(b, 275, 10);
		custGradeCd = IfFieldUtil.getAN(b, 285, 2);
		cancelDt = IfFieldUtil.getN(b, 287, 8);
		depositorJuminNo = IfFieldUtil.getAN(b, 295, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 308, 13);
		prodCd = IfFieldUtil.getAN(b, 321, 10);
		contNo = IfFieldUtil.getAN(b, 331, 20);
		custNm = IfFieldUtil.getAN(b, 351, 40);
		feeAmt = IfFieldUtil.getN(b, 391, 7);
		agreeDt = IfFieldUtil.getN(b, 398, 8);
		transferAmt = IfFieldUtil.getN(b, 406, 13);
		jobCd = IfFieldUtil.getAN(b, 419, 6);
		payerNo = IfFieldUtil.getAN(b, 425, 20);
		sumAssured = IfFieldUtil.getN(b, 445, 15);
		mainRiderCd = IfFieldUtil.getAN(b, 460, 10);
		insuredJuminNo = IfFieldUtil.getAN(b, 470, 13);
		sexCd = IfFieldUtil.getAN(b, 483, 1);
		addr1 = IfFieldUtil.getAN(b, 484, 100);
		transferDt = IfFieldUtil.getN(b, 584, 8);
		ciNo = IfFieldUtil.getAN(b, 592, 88);
		prodTypeCd = IfFieldUtil.getAN(b, 680, 2);
		contStatCd = IfFieldUtil.getAN(b, 682, 2);
		acctNo = IfFieldUtil.getAN(b, 684, 16);
		insuredNm = IfFieldUtil.getAN(b, 700, 40);
		email = IfFieldUtil.getAN(b, 740, 60);
		filler = IfFieldUtil.getAN(b, 800, 30);
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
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

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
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

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC10ReqMsg[");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
