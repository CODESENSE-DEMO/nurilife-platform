package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE11ReqMsg.java
 * @Description : [KFTC 금융결제원] 출금이체 신청 등록 요청 전문 (전문코드 E1100, 본문 553 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.03.18     최동욱        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  계약일                  N      8      0
 *   2  피보험자명                AN    40      8
 *   3  만기일                  N      8     48
 *   4  수익자명                 AN    40     56
 *   5  증권번호                 AN    20     96
 *   6  동의방법                 AN     2    116
 *   7  상품분류                 AN     2    118
 *   8  상품코드                 AN    10    120
 *   9  예금주명                 AN    30    130
 *  10  피보험자주민번호             AN    13    160
 *  11  은행코드                 AN     3    173
 *  12  계약자명                 AN    40    176
 *  13  납입기간                 N      3    216
 *  14  계좌번호                 AN    16    219
 *  15  계약자주민번호              AN    13    235
 *  16  보험기간                 N      3    248
 *  17  해지일                  N      8    251
 *  18  상품명                  AN    60    259
 *  19  특약수                  N      3    319
 *  20  실효일                  N      8    322
 *  21  CMS이용기관코드            AN    10    330
 *  22  가입금액                 N     15    340
 *  23  예금주생년월일/사업자번호        AN    13    355
 *  24  동의일                  N      8    368
 *  25  해지사유                 AN     2    376
 *  26  납입주기                 AN     2    378
 *  27  대표특약코드               AN    10    380
 *  28  계약상태                 AN     2    390
 *  29  이체일                  N      8    392
 *  30  수수료                  N      7    400
 *  31  보험료                  N     13    407
 *  32  이체금액                 N     13    420
 *  33  납부자번호                AN    20    433
 *  34  예비                   AN   100    453
 * </pre>
 */
public class KftcE11ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E1100";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 553;

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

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
		IfFieldUtil.putN(b, 0, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 8, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 48, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 56, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 96, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 116, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 118, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 120, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 130, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 160, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 173, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 176, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 216, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 219, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 235, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 248, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 251, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 259, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 319, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 322, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 330, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 340, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 355, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putN(b, 368, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 376, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 378, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 380, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 390, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 392, 8, transferDt); // 이체일
		IfFieldUtil.putN(b, 400, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 407, 13, premium); // 보험료
		IfFieldUtil.putN(b, 420, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 433, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 453, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		contDt = IfFieldUtil.getN(b, 0, 8);
		insuredNm = IfFieldUtil.getAN(b, 8, 40);
		expDt = IfFieldUtil.getN(b, 48, 8);
		benefNm = IfFieldUtil.getAN(b, 56, 40);
		contNo = IfFieldUtil.getAN(b, 96, 20);
		agreeMethodCd = IfFieldUtil.getAN(b, 116, 2);
		prodTypeCd = IfFieldUtil.getAN(b, 118, 2);
		prodCd = IfFieldUtil.getAN(b, 120, 10);
		depositorNm = IfFieldUtil.getAN(b, 130, 30);
		insuredJuminNo = IfFieldUtil.getAN(b, 160, 13);
		bankCd = IfFieldUtil.getAN(b, 173, 3);
		contractorNm = IfFieldUtil.getAN(b, 176, 40);
		payTermYy = IfFieldUtil.getN(b, 216, 3);
		acctNo = IfFieldUtil.getAN(b, 219, 16);
		contractorJuminNo = IfFieldUtil.getAN(b, 235, 13);
		insTermYy = IfFieldUtil.getN(b, 248, 3);
		cancelDt = IfFieldUtil.getN(b, 251, 8);
		prodNm = IfFieldUtil.getAN(b, 259, 60);
		riderCnt = IfFieldUtil.getN(b, 319, 3);
		lapseDt = IfFieldUtil.getN(b, 322, 8);
		cmsInstCd = IfFieldUtil.getAN(b, 330, 10);
		sumAssured = IfFieldUtil.getN(b, 340, 15);
		depositorJuminNo = IfFieldUtil.getAN(b, 355, 13);
		agreeDt = IfFieldUtil.getN(b, 368, 8);
		cancelReasonCd = IfFieldUtil.getAN(b, 376, 2);
		payCycleCd = IfFieldUtil.getAN(b, 378, 2);
		mainRiderCd = IfFieldUtil.getAN(b, 380, 10);
		contStatCd = IfFieldUtil.getAN(b, 390, 2);
		transferDt = IfFieldUtil.getN(b, 392, 8);
		feeAmt = IfFieldUtil.getN(b, 400, 7);
		premium = IfFieldUtil.getN(b, 407, 13);
		transferAmt = IfFieldUtil.getN(b, 420, 13);
		payerNo = IfFieldUtil.getAN(b, 433, 20);
		filler = IfFieldUtil.getAN(b, 453, 100);
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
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

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE11ReqMsg[");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
