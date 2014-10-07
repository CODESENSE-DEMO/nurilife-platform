package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE51ReqMsg.java
 * @Description : [KFTC 금융결제원] 가상계좌 입금 통지 요청 전문 (전문코드 E5100, 본문 473 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.10.22     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  계좌번호                 AN    16      0
 *   2  수익자명                 AN    40     16
 *   3  예금주명                 AN    30     56
 *   4  증권번호                 AN    20     86
 *   5  이체일                  N      8    106
 *   6  계약일                  N      8    114
 *   7  실효일                  N      8    122
 *   8  보험기간                 N      3    130
 *   9  특약수                  N      3    133
 *  10  CMS이용기관코드            AN    10    136
 *  11  상품명                  AN    60    146
 *  12  해지일                  N      8    206
 *  13  만기일                  N      8    214
 *  14  계약상태                 AN     2    222
 *  15  상품코드                 AN    10    224
 *  16  대표특약코드               AN    10    234
 *  17  피보험자주민번호             AN    13    244
 *  18  납부자번호                AN    20    257
 *  19  계약자명                 AN    40    277
 *  20  은행코드                 AN     3    317
 *  21  예금주생년월일/사업자번호        AN    13    320
 *  22  동의일                  N      8    333
 *  23  동의방법                 AN     2    341
 *  24  보험료                  N     13    343
 *  25  수수료                  N      7    356
 *  26  납입기간                 N      3    363
 *  27  해지사유                 AN     2    366
 *  28  가입금액                 N     15    368
 *  29  상품분류                 AN     2    383
 *  30  이체금액                 N     13    385
 *  31  납입주기                 AN     2    398
 *  32  계약자주민번호              AN    13    400
 *  33  피보험자명                AN    40    413
 *  34  예비                   AN    20    453
 * </pre>
 */
public class KftcE51ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E5100";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 473;

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 예비 (AN 20) */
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
		IfFieldUtil.putAN(b, 0, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 16, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 56, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 86, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 106, 8, transferDt); // 이체일
		IfFieldUtil.putN(b, 114, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 122, 8, lapseDt); // 실효일
		IfFieldUtil.putN(b, 130, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 133, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 136, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 146, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 206, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 214, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 222, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 224, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 234, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 244, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 257, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 277, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 317, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 320, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putN(b, 333, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 341, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putN(b, 343, 13, premium); // 보험료
		IfFieldUtil.putN(b, 356, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 363, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 366, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 368, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 383, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 385, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 398, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 400, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 413, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 453, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		acctNo = IfFieldUtil.getAN(b, 0, 16);
		benefNm = IfFieldUtil.getAN(b, 16, 40);
		depositorNm = IfFieldUtil.getAN(b, 56, 30);
		contNo = IfFieldUtil.getAN(b, 86, 20);
		transferDt = IfFieldUtil.getN(b, 106, 8);
		contDt = IfFieldUtil.getN(b, 114, 8);
		lapseDt = IfFieldUtil.getN(b, 122, 8);
		insTermYy = IfFieldUtil.getN(b, 130, 3);
		riderCnt = IfFieldUtil.getN(b, 133, 3);
		cmsInstCd = IfFieldUtil.getAN(b, 136, 10);
		prodNm = IfFieldUtil.getAN(b, 146, 60);
		cancelDt = IfFieldUtil.getN(b, 206, 8);
		expDt = IfFieldUtil.getN(b, 214, 8);
		contStatCd = IfFieldUtil.getAN(b, 222, 2);
		prodCd = IfFieldUtil.getAN(b, 224, 10);
		mainRiderCd = IfFieldUtil.getAN(b, 234, 10);
		insuredJuminNo = IfFieldUtil.getAN(b, 244, 13);
		payerNo = IfFieldUtil.getAN(b, 257, 20);
		contractorNm = IfFieldUtil.getAN(b, 277, 40);
		bankCd = IfFieldUtil.getAN(b, 317, 3);
		depositorJuminNo = IfFieldUtil.getAN(b, 320, 13);
		agreeDt = IfFieldUtil.getN(b, 333, 8);
		agreeMethodCd = IfFieldUtil.getAN(b, 341, 2);
		premium = IfFieldUtil.getN(b, 343, 13);
		feeAmt = IfFieldUtil.getN(b, 356, 7);
		payTermYy = IfFieldUtil.getN(b, 363, 3);
		cancelReasonCd = IfFieldUtil.getAN(b, 366, 2);
		sumAssured = IfFieldUtil.getN(b, 368, 15);
		prodTypeCd = IfFieldUtil.getAN(b, 383, 2);
		transferAmt = IfFieldUtil.getN(b, 385, 13);
		payCycleCd = IfFieldUtil.getAN(b, 398, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 400, 13);
		insuredNm = IfFieldUtil.getAN(b, 413, 40);
		filler = IfFieldUtil.getAN(b, 453, 20);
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

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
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

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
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

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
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

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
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

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE51ReqMsg[");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
