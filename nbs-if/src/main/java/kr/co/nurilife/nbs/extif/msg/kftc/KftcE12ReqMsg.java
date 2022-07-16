package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE12ReqMsg.java
 * @Description : [KFTC 금융결제원] 출금이체 해지 요청 전문 (전문코드 E1200, 본문 503 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2022.07.17     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  보험기간                 N      3      0
 *   2  계좌번호                 AN    16      3
 *   3  납입주기                 AN     2     19
 *   4  계약일                  N      8     21
 *   5  증권번호                 AN    20     29
 *   6  이체일                  N      8     49
 *   7  대표특약코드               AN    10     57
 *   8  계약자명                 AN    40     67
 *   9  특약수                  N      3    107
 *  10  계약상태                 AN     2    110
 *  11  계약자주민번호              AN    13    112
 *  12  상품분류                 AN     2    125
 *  13  CMS이용기관코드            AN    10    127
 *  14  피보험자주민번호             AN    13    137
 *  15  동의일                  N      8    150
 *  16  보험료                  N     13    158
 *  17  만기일                  N      8    171
 *  18  상품명                  AN    60    179
 *  19  납부자번호                AN    20    239
 *  20  은행코드                 AN     3    259
 *  21  수익자명                 AN    40    262
 *  22  이체금액                 N     13    302
 *  23  납입기간                 N      3    315
 *  24  가입금액                 N     15    318
 *  25  해지사유                 AN     2    333
 *  26  실효일                  N      8    335
 *  27  상품코드                 AN    10    343
 *  28  해지일                  N      8    353
 *  29  동의방법                 AN     2    361
 *  30  예금주생년월일/사업자번호        AN    13    363
 *  31  피보험자명                AN    40    376
 *  32  수수료                  N      7    416
 *  33  예금주명                 AN    30    423
 *  34  예비                   AN    50    453
 * </pre>
 */
public class KftcE12ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E1200";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 503;

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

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
		IfFieldUtil.putN(b, 0, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 3, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 19, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 21, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 29, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 49, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 57, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 67, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 107, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 110, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 112, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 125, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 127, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 137, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 150, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 158, 13, premium); // 보험료
		IfFieldUtil.putN(b, 171, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 179, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 239, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 259, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 262, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 302, 13, transferAmt); // 이체금액
		IfFieldUtil.putN(b, 315, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 318, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 333, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 335, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 343, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 353, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 361, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 363, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 376, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 416, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 423, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 453, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		insTermYy = IfFieldUtil.getN(b, 0, 3);
		acctNo = IfFieldUtil.getAN(b, 3, 16);
		payCycleCd = IfFieldUtil.getAN(b, 19, 2);
		contDt = IfFieldUtil.getN(b, 21, 8);
		contNo = IfFieldUtil.getAN(b, 29, 20);
		transferDt = IfFieldUtil.getN(b, 49, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 57, 10);
		contractorNm = IfFieldUtil.getAN(b, 67, 40);
		riderCnt = IfFieldUtil.getN(b, 107, 3);
		contStatCd = IfFieldUtil.getAN(b, 110, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 112, 13);
		prodTypeCd = IfFieldUtil.getAN(b, 125, 2);
		cmsInstCd = IfFieldUtil.getAN(b, 127, 10);
		insuredJuminNo = IfFieldUtil.getAN(b, 137, 13);
		agreeDt = IfFieldUtil.getN(b, 150, 8);
		premium = IfFieldUtil.getN(b, 158, 13);
		expDt = IfFieldUtil.getN(b, 171, 8);
		prodNm = IfFieldUtil.getAN(b, 179, 60);
		payerNo = IfFieldUtil.getAN(b, 239, 20);
		bankCd = IfFieldUtil.getAN(b, 259, 3);
		benefNm = IfFieldUtil.getAN(b, 262, 40);
		transferAmt = IfFieldUtil.getN(b, 302, 13);
		payTermYy = IfFieldUtil.getN(b, 315, 3);
		sumAssured = IfFieldUtil.getN(b, 318, 15);
		cancelReasonCd = IfFieldUtil.getAN(b, 333, 2);
		lapseDt = IfFieldUtil.getN(b, 335, 8);
		prodCd = IfFieldUtil.getAN(b, 343, 10);
		cancelDt = IfFieldUtil.getN(b, 353, 8);
		agreeMethodCd = IfFieldUtil.getAN(b, 361, 2);
		depositorJuminNo = IfFieldUtil.getAN(b, 363, 13);
		insuredNm = IfFieldUtil.getAN(b, 376, 40);
		feeAmt = IfFieldUtil.getN(b, 416, 7);
		depositorNm = IfFieldUtil.getAN(b, 423, 30);
		filler = IfFieldUtil.getAN(b, 453, 50);
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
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

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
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

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE12ReqMsg[");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
