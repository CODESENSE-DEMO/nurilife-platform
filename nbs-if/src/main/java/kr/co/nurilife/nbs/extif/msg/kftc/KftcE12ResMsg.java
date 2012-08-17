package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE12ResMsg.java
 * @Description : [KFTC 금융결제원] 출금이체 해지 응답 전문 (전문코드 E1210, 본문 601 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.08.08     박지영        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  CMS이용기관코드            AN    10    118
 *   6  해지사유                 AN     2    128
 *   7  이체금액                 N     13    130
 *   8  계약상태                 AN     2    143
 *   9  실효일                  N      8    145
 *  10  수익자명                 AN    40    153
 *  11  납부자번호                AN    20    193
 *  12  만기일                  N      8    213
 *  13  상품코드                 AN    10    221
 *  14  예금주생년월일/사업자번호        AN    13    231
 *  15  계약자주민번호              AN    13    244
 *  16  가입금액                 N     15    257
 *  17  이체일                  N      8    272
 *  18  계좌번호                 AN    16    280
 *  19  피보험자주민번호             AN    13    296
 *  20  대표특약코드               AN    10    309
 *  21  계약자명                 AN    40    319
 *  22  동의방법                 AN     2    359
 *  23  증권번호                 AN    20    361
 *  24  납입주기                 AN     2    381
 *  25  납입기간                 N      3    383
 *  26  보험료                  N     13    386
 *  27  계약일                  N      8    399
 *  28  동의일                  N      8    407
 *  29  수수료                  N      7    415
 *  30  상품분류                 AN     2    422
 *  31  보험기간                 N      3    424
 *  32  상품명                  AN    60    427
 *  33  은행코드                 AN     3    487
 *  34  해지일                  N      8    490
 *  35  피보험자명                AN    40    498
 *  36  예금주명                 AN    30    538
 *  37  특약수                  N      3    568
 *  38  예비                   AN    30    571
 * </pre>
 */
public class KftcE12ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E1210";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 601;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 128, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 130, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 143, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 145, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 153, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 193, 20, payerNo); // 납부자번호
		IfFieldUtil.putN(b, 213, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 221, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 231, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 244, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 257, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 272, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 280, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 296, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 309, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 319, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 359, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 361, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 381, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 383, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 386, 13, premium); // 보험료
		IfFieldUtil.putN(b, 399, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 407, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 415, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 422, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 424, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 427, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 487, 3, bankCd); // 은행코드
		IfFieldUtil.putN(b, 490, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 498, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 538, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 568, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 571, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		cmsInstCd = IfFieldUtil.getAN(b, 118, 10);
		cancelReasonCd = IfFieldUtil.getAN(b, 128, 2);
		transferAmt = IfFieldUtil.getN(b, 130, 13);
		contStatCd = IfFieldUtil.getAN(b, 143, 2);
		lapseDt = IfFieldUtil.getN(b, 145, 8);
		benefNm = IfFieldUtil.getAN(b, 153, 40);
		payerNo = IfFieldUtil.getAN(b, 193, 20);
		expDt = IfFieldUtil.getN(b, 213, 8);
		prodCd = IfFieldUtil.getAN(b, 221, 10);
		depositorJuminNo = IfFieldUtil.getAN(b, 231, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 244, 13);
		sumAssured = IfFieldUtil.getN(b, 257, 15);
		transferDt = IfFieldUtil.getN(b, 272, 8);
		acctNo = IfFieldUtil.getAN(b, 280, 16);
		insuredJuminNo = IfFieldUtil.getAN(b, 296, 13);
		mainRiderCd = IfFieldUtil.getAN(b, 309, 10);
		contractorNm = IfFieldUtil.getAN(b, 319, 40);
		agreeMethodCd = IfFieldUtil.getAN(b, 359, 2);
		contNo = IfFieldUtil.getAN(b, 361, 20);
		payCycleCd = IfFieldUtil.getAN(b, 381, 2);
		payTermYy = IfFieldUtil.getN(b, 383, 3);
		premium = IfFieldUtil.getN(b, 386, 13);
		contDt = IfFieldUtil.getN(b, 399, 8);
		agreeDt = IfFieldUtil.getN(b, 407, 8);
		feeAmt = IfFieldUtil.getN(b, 415, 7);
		prodTypeCd = IfFieldUtil.getAN(b, 422, 2);
		insTermYy = IfFieldUtil.getN(b, 424, 3);
		prodNm = IfFieldUtil.getAN(b, 427, 60);
		bankCd = IfFieldUtil.getAN(b, 487, 3);
		cancelDt = IfFieldUtil.getN(b, 490, 8);
		insuredNm = IfFieldUtil.getAN(b, 498, 40);
		depositorNm = IfFieldUtil.getAN(b, 538, 30);
		riderCnt = IfFieldUtil.getN(b, 568, 3);
		filler = IfFieldUtil.getAN(b, 571, 30);
	}

	public String getTotCnt() {
		return totCnt;
	}

	public void setTotCnt(String totCnt) {
		this.totCnt = totCnt;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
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

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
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

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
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

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE12ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
