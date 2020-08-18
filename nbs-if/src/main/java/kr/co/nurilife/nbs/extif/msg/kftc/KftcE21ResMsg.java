package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE21ResMsg.java
 * @Description : [KFTC 금융결제원] 출금 청구 응답 전문 (전문코드 E2110, 본문 284 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.08.01     권혁진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  계좌번호                 AN    16    104
 *   4  수수료                  N      7    120
 *   5  이체금액                 N     13    127
 *   6  예금주생년월일/사업자번호        AN    13    140
 *   7  동의일                  N      8    153
 *   8  예금주명                 AN    30    161
 *   9  CMS이용기관코드            AN    10    191
 *  10  이체일                  N      8    201
 *  11  납부자번호                AN    20    209
 *  12  동의방법                 AN     2    229
 *  13  은행코드                 AN     3    231
 *  14  예비                   AN    50    234
 * </pre>
 */
public class KftcE21ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E2110";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 284;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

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
		IfFieldUtil.putAN(b, 104, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 120, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 127, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 140, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putN(b, 153, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 161, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 191, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 201, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 209, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 229, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 231, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 234, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		acctNo = IfFieldUtil.getAN(b, 104, 16);
		feeAmt = IfFieldUtil.getN(b, 120, 7);
		transferAmt = IfFieldUtil.getN(b, 127, 13);
		depositorJuminNo = IfFieldUtil.getAN(b, 140, 13);
		agreeDt = IfFieldUtil.getN(b, 153, 8);
		depositorNm = IfFieldUtil.getAN(b, 161, 30);
		cmsInstCd = IfFieldUtil.getAN(b, 191, 10);
		transferDt = IfFieldUtil.getN(b, 201, 8);
		payerNo = IfFieldUtil.getAN(b, 209, 20);
		agreeMethodCd = IfFieldUtil.getAN(b, 229, 2);
		bankCd = IfFieldUtil.getAN(b, 231, 3);
		filler = IfFieldUtil.getAN(b, 234, 50);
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

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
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

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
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
		StringBuilder sb = new StringBuilder("KftcE21ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
