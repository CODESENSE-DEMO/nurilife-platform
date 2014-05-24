package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE51ResMsg.java
 * @Description : [KFTC 금융결제원] 가상계좌 입금 통지 응답 전문 (전문코드 E5110, 본문 587 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.05.22     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  동의방법                 AN     2    104
 *   4  이체일                  N      8    106
 *   5  만기일                  N      8    114
 *   6  계약상태                 AN     2    122
 *   7  증권번호                 AN    20    124
 *   8  납입주기                 AN     2    144
 *   9  대표특약코드               AN    10    146
 *  10  수익자명                 AN    40    156
 *  11  피보험자주민번호             AN    13    196
 *  12  예금주생년월일/사업자번호        AN    13    209
 *  13  해지일                  N      8    222
 *  14  계약자명                 AN    40    230
 *  15  상품코드                 AN    10    270
 *  16  실효일                  N      8    280
 *  17  피보험자명                AN    40    288
 *  18  예금주명                 AN    30    328
 *  19  동의일                  N      8    358
 *  20  계좌번호                 AN    16    366
 *  21  특약수                  N      3    382
 *  22  해지사유                 AN     2    385
 *  23  가입금액                 N     15    387
 *  24  계약자주민번호              AN    13    402
 *  25  상품명                  AN    60    415
 *  26  보험기간                 N      3    475
 *  27  상품분류                 AN     2    478
 *  28  계약일                  N      8    480
 *  29  보험료                  N     13    488
 *  30  수수료                  N      7    501
 *  31  이체금액                 N     13    508
 *  32  납부자번호                AN    20    521
 *  33  CMS이용기관코드            AN    10    541
 *  34  납입기간                 N      3    551
 *  35  은행코드                 AN     3    554
 *  36  예비                   AN    30    557
 * </pre>
 */
public class KftcE51ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E5110";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 587;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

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
		IfFieldUtil.putAN(b, 104, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putN(b, 106, 8, transferDt); // 이체일
		IfFieldUtil.putN(b, 114, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 122, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 124, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 144, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 146, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 156, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 196, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 209, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putN(b, 222, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 230, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 270, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 280, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 288, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 328, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 358, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 366, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 382, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 385, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 387, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 402, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 415, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 475, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 478, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 480, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 488, 13, premium); // 보험료
		IfFieldUtil.putN(b, 501, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 508, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 521, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 541, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 551, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 554, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 557, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		agreeMethodCd = IfFieldUtil.getAN(b, 104, 2);
		transferDt = IfFieldUtil.getN(b, 106, 8);
		expDt = IfFieldUtil.getN(b, 114, 8);
		contStatCd = IfFieldUtil.getAN(b, 122, 2);
		contNo = IfFieldUtil.getAN(b, 124, 20);
		payCycleCd = IfFieldUtil.getAN(b, 144, 2);
		mainRiderCd = IfFieldUtil.getAN(b, 146, 10);
		benefNm = IfFieldUtil.getAN(b, 156, 40);
		insuredJuminNo = IfFieldUtil.getAN(b, 196, 13);
		depositorJuminNo = IfFieldUtil.getAN(b, 209, 13);
		cancelDt = IfFieldUtil.getN(b, 222, 8);
		contractorNm = IfFieldUtil.getAN(b, 230, 40);
		prodCd = IfFieldUtil.getAN(b, 270, 10);
		lapseDt = IfFieldUtil.getN(b, 280, 8);
		insuredNm = IfFieldUtil.getAN(b, 288, 40);
		depositorNm = IfFieldUtil.getAN(b, 328, 30);
		agreeDt = IfFieldUtil.getN(b, 358, 8);
		acctNo = IfFieldUtil.getAN(b, 366, 16);
		riderCnt = IfFieldUtil.getN(b, 382, 3);
		cancelReasonCd = IfFieldUtil.getAN(b, 385, 2);
		sumAssured = IfFieldUtil.getN(b, 387, 15);
		contractorJuminNo = IfFieldUtil.getAN(b, 402, 13);
		prodNm = IfFieldUtil.getAN(b, 415, 60);
		insTermYy = IfFieldUtil.getN(b, 475, 3);
		prodTypeCd = IfFieldUtil.getAN(b, 478, 2);
		contDt = IfFieldUtil.getN(b, 480, 8);
		premium = IfFieldUtil.getN(b, 488, 13);
		feeAmt = IfFieldUtil.getN(b, 501, 7);
		transferAmt = IfFieldUtil.getN(b, 508, 13);
		payerNo = IfFieldUtil.getAN(b, 521, 20);
		cmsInstCd = IfFieldUtil.getAN(b, 541, 10);
		payTermYy = IfFieldUtil.getN(b, 551, 3);
		bankCd = IfFieldUtil.getAN(b, 554, 3);
		filler = IfFieldUtil.getAN(b, 557, 30);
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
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

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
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

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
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

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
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

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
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

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE51ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
