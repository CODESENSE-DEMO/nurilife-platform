package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE22ResMsg.java
 * @Description : [KFTC 금융결제원] 출금 결과 응답 전문 (전문코드 E2210, 본문 278 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.03.16     윤태식        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  납부자번호                AN    20    118
 *   6  CMS이용기관코드            AN    10    138
 *   7  동의일                  N      8    148
 *   8  동의방법                 AN     2    156
 *   9  예금주생년월일/사업자번호        AN    13    158
 *  10  계좌번호                 AN    16    171
 *  11  이체금액                 N     13    187
 *  12  예금주명                 AN    30    200
 *  13  수수료                  N      7    230
 *  14  은행코드                 AN     3    237
 *  15  이체일                  N      8    240
 *  16  예비                   AN    30    248
 * </pre>
 */
public class KftcE22ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E2210";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 278;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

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
		IfFieldUtil.putAN(b, 118, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 138, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 148, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 156, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 158, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 171, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 187, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 200, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 230, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 237, 3, bankCd); // 은행코드
		IfFieldUtil.putN(b, 240, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 248, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		payerNo = IfFieldUtil.getAN(b, 118, 20);
		cmsInstCd = IfFieldUtil.getAN(b, 138, 10);
		agreeDt = IfFieldUtil.getN(b, 148, 8);
		agreeMethodCd = IfFieldUtil.getAN(b, 156, 2);
		depositorJuminNo = IfFieldUtil.getAN(b, 158, 13);
		acctNo = IfFieldUtil.getAN(b, 171, 16);
		transferAmt = IfFieldUtil.getN(b, 187, 13);
		depositorNm = IfFieldUtil.getAN(b, 200, 30);
		feeAmt = IfFieldUtil.getN(b, 230, 7);
		bankCd = IfFieldUtil.getAN(b, 237, 3);
		transferDt = IfFieldUtil.getN(b, 240, 8);
		filler = IfFieldUtil.getAN(b, 248, 30);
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

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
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

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE22ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
