package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC10ResMsg.java
 * @Description : [KCIS 한국신용정보원] 휴면보험금 정보 등록 응답 전문 (전문코드 C1010, 본문 1012 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.05.07     오지은        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  가입금액                 N     15    104
 *   4  연계정보(CI)             AN    88    119
 *   5  계좌번호                 AN    16    207
 *   6  수익자명                 AN    40    223
 *   7  수수료                  N      7    263
 *   8  예금주명                 AN    30    270
 *   9  보험료                  N     13    300
 *  10  생년월일                 N      8    313
 *  11  납입기간                 N      3    321
 *  12  직업코드                 AN     6    324
 *  13  은행코드                 AN     3    330
 *  14  동의방법                 AN     2    333
 *  15  외국인여부                AN     1    335
 *  16  계약상태                 AN     2    336
 *  17  이체금액                 N     13    338
 *  18  기본주소                 AN   100    351
 *  19  만기일                  N      8    451
 *  20  전화번호                 AN    15    459
 *  21  납입주기                 AN     2    474
 *  22  주민등록번호               AN    13    476
 *  23  피보험자주민번호             AN    13    489
 *  24  상품명                  AN    60    502
 *  25  동의일                  N      8    562
 *  26  실효일                  N      8    570
 *  27  휴대폰번호                AN    15    578
 *  28  이체일                  N      8    593
 *  29  납부자번호                AN    20    601
 *  30  피보험자명                AN    40    621
 *  31  우편번호                 AN     6    661
 *  32  고객등급                 AN     2    667
 *  33  CMS이용기관코드            AN    10    669
 *  34  특약수                  N      3    679
 *  35  고객명                  AN    40    682
 *  36  이메일                  AN    60    722
 *  37  보험기간                 N      3    782
 *  38  성별                   AN     1    785
 *  39  상품코드                 AN    10    786
 *  40  해지일                  N      8    796
 *  41  상품분류                 AN     2    804
 *  42  상세주소                 AN   100    806
 *  43  예금주생년월일/사업자번호        AN    13    906
 *  44  대표특약코드               AN    10    919
 *  45  계약자주민번호              AN    13    929
 *  46  증권번호                 AN    20    942
 *  47  예비                   AN    50    962
 * </pre>
 */
public class KcisC10ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C1010";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 1012;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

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
		IfFieldUtil.putN(b, 104, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 119, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 207, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 223, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 263, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 270, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 300, 13, premium); // 보험료
		IfFieldUtil.putN(b, 313, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 321, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 324, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 330, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 333, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 335, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 336, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 338, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 351, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 451, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 459, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 474, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 476, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 489, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 502, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 562, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 570, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 578, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 593, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 601, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 621, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 661, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 667, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 669, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 679, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 682, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 722, 60, email); // 이메일
		IfFieldUtil.putN(b, 782, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 785, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 786, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 796, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 804, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 806, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 906, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 919, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 929, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 942, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 962, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		sumAssured = IfFieldUtil.getN(b, 104, 15);
		ciNo = IfFieldUtil.getAN(b, 119, 88);
		acctNo = IfFieldUtil.getAN(b, 207, 16);
		benefNm = IfFieldUtil.getAN(b, 223, 40);
		feeAmt = IfFieldUtil.getN(b, 263, 7);
		depositorNm = IfFieldUtil.getAN(b, 270, 30);
		premium = IfFieldUtil.getN(b, 300, 13);
		birthDt = IfFieldUtil.getN(b, 313, 8);
		payTermYy = IfFieldUtil.getN(b, 321, 3);
		jobCd = IfFieldUtil.getAN(b, 324, 6);
		bankCd = IfFieldUtil.getAN(b, 330, 3);
		agreeMethodCd = IfFieldUtil.getAN(b, 333, 2);
		foreignYn = IfFieldUtil.getAN(b, 335, 1);
		contStatCd = IfFieldUtil.getAN(b, 336, 2);
		transferAmt = IfFieldUtil.getN(b, 338, 13);
		addr1 = IfFieldUtil.getAN(b, 351, 100);
		expDt = IfFieldUtil.getN(b, 451, 8);
		telNo = IfFieldUtil.getAN(b, 459, 15);
		payCycleCd = IfFieldUtil.getAN(b, 474, 2);
		juminNo = IfFieldUtil.getAN(b, 476, 13);
		insuredJuminNo = IfFieldUtil.getAN(b, 489, 13);
		prodNm = IfFieldUtil.getAN(b, 502, 60);
		agreeDt = IfFieldUtil.getN(b, 562, 8);
		lapseDt = IfFieldUtil.getN(b, 570, 8);
		mobileNo = IfFieldUtil.getAN(b, 578, 15);
		transferDt = IfFieldUtil.getN(b, 593, 8);
		payerNo = IfFieldUtil.getAN(b, 601, 20);
		insuredNm = IfFieldUtil.getAN(b, 621, 40);
		zipCd = IfFieldUtil.getAN(b, 661, 6);
		custGradeCd = IfFieldUtil.getAN(b, 667, 2);
		cmsInstCd = IfFieldUtil.getAN(b, 669, 10);
		riderCnt = IfFieldUtil.getN(b, 679, 3);
		custNm = IfFieldUtil.getAN(b, 682, 40);
		email = IfFieldUtil.getAN(b, 722, 60);
		insTermYy = IfFieldUtil.getN(b, 782, 3);
		sexCd = IfFieldUtil.getAN(b, 785, 1);
		prodCd = IfFieldUtil.getAN(b, 786, 10);
		cancelDt = IfFieldUtil.getN(b, 796, 8);
		prodTypeCd = IfFieldUtil.getAN(b, 804, 2);
		addr2 = IfFieldUtil.getAN(b, 806, 100);
		depositorJuminNo = IfFieldUtil.getAN(b, 906, 13);
		mainRiderCd = IfFieldUtil.getAN(b, 919, 10);
		contractorJuminNo = IfFieldUtil.getAN(b, 929, 13);
		contNo = IfFieldUtil.getAN(b, 942, 20);
		filler = IfFieldUtil.getAN(b, 962, 50);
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC10ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
