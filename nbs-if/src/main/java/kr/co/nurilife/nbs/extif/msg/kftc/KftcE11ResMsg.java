package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE11ResMsg.java
 * @Description : [KFTC 금융결제원] 출금이체 신청 등록 응답 전문 (전문코드 E1110, 본문 671 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.09.24     임재현        최초생성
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
 *   7  특약수                  N      3    130
 *   8  피보험자주민번호             AN    13    133
 *   9  수수료                  N      7    146
 *  10  납부자번호                AN    20    153
 *  11  이체금액                 N     13    173
 *  12  예금주명                 AN    30    186
 *  13  동의일                  N      8    216
 *  14  대표특약코드               AN    10    224
 *  15  보험료                  N     13    234
 *  16  실효일                  N      8    247
 *  17  계좌번호                 AN    16    255
 *  18  납입기간                 N      3    271
 *  19  피보험자명                AN    40    274
 *  20  증권번호                 AN    20    314
 *  21  계약자명                 AN    40    334
 *  22  예금주생년월일/사업자번호        AN    13    374
 *  23  상품명                  AN    60    387
 *  24  보험기간                 N      3    447
 *  25  해지일                  N      8    450
 *  26  상품코드                 AN    10    458
 *  27  상품분류                 AN     2    468
 *  28  계약자주민번호              AN    13    470
 *  29  만기일                  N      8    483
 *  30  이체일                  N      8    491
 *  31  계약일                  N      8    499
 *  32  가입금액                 N     15    507
 *  33  은행코드                 AN     3    522
 *  34  수익자명                 AN    40    525
 *  35  납입주기                 AN     2    565
 *  36  계약상태                 AN     2    567
 *  37  동의방법                 AN     2    569
 *  38  예비                   AN   100    571
 * </pre>
 */
public class KftcE11ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E1110";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 671;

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

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 128, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 130, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 133, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 146, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 153, 20, payerNo); // 납부자번호
		IfFieldUtil.putN(b, 173, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 186, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 216, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 224, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 234, 13, premium); // 보험료
		IfFieldUtil.putN(b, 247, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 255, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 271, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 274, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 314, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 334, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 374, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 387, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 447, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 450, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 458, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 468, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 470, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 483, 8, expDt); // 만기일
		IfFieldUtil.putN(b, 491, 8, transferDt); // 이체일
		IfFieldUtil.putN(b, 499, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 507, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 522, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 525, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 565, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 567, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 569, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 571, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		cmsInstCd = IfFieldUtil.getAN(b, 118, 10);
		cancelReasonCd = IfFieldUtil.getAN(b, 128, 2);
		riderCnt = IfFieldUtil.getN(b, 130, 3);
		insuredJuminNo = IfFieldUtil.getAN(b, 133, 13);
		feeAmt = IfFieldUtil.getN(b, 146, 7);
		payerNo = IfFieldUtil.getAN(b, 153, 20);
		transferAmt = IfFieldUtil.getN(b, 173, 13);
		depositorNm = IfFieldUtil.getAN(b, 186, 30);
		agreeDt = IfFieldUtil.getN(b, 216, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 224, 10);
		premium = IfFieldUtil.getN(b, 234, 13);
		lapseDt = IfFieldUtil.getN(b, 247, 8);
		acctNo = IfFieldUtil.getAN(b, 255, 16);
		payTermYy = IfFieldUtil.getN(b, 271, 3);
		insuredNm = IfFieldUtil.getAN(b, 274, 40);
		contNo = IfFieldUtil.getAN(b, 314, 20);
		contractorNm = IfFieldUtil.getAN(b, 334, 40);
		depositorJuminNo = IfFieldUtil.getAN(b, 374, 13);
		prodNm = IfFieldUtil.getAN(b, 387, 60);
		insTermYy = IfFieldUtil.getN(b, 447, 3);
		cancelDt = IfFieldUtil.getN(b, 450, 8);
		prodCd = IfFieldUtil.getAN(b, 458, 10);
		prodTypeCd = IfFieldUtil.getAN(b, 468, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 470, 13);
		expDt = IfFieldUtil.getN(b, 483, 8);
		transferDt = IfFieldUtil.getN(b, 491, 8);
		contDt = IfFieldUtil.getN(b, 499, 8);
		sumAssured = IfFieldUtil.getN(b, 507, 15);
		bankCd = IfFieldUtil.getAN(b, 522, 3);
		benefNm = IfFieldUtil.getAN(b, 525, 40);
		payCycleCd = IfFieldUtil.getAN(b, 565, 2);
		contStatCd = IfFieldUtil.getAN(b, 567, 2);
		agreeMethodCd = IfFieldUtil.getAN(b, 569, 2);
		filler = IfFieldUtil.getAN(b, 571, 100);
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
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

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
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

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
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

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE11ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
