package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE21ReqMsg.java
 * @Description : [KFTC 금융결제원] 출금 청구 요청 전문 (전문코드 E2100, 본문 150 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2021.02.08     강민호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  은행코드                 AN     3      0
 *   2  이체일                  N      8      3
 *   3  이체금액                 N     13     11
 *   4  수수료                  N      7     24
 *   5  계좌번호                 AN    16     31
 *   6  동의일                  N      8     47
 *   7  예금주명                 AN    30     55
 *   8  CMS이용기관코드            AN    10     85
 *   9  동의방법                 AN     2     95
 *  10  납부자번호                AN    20     97
 *  11  예금주생년월일/사업자번호        AN    13    117
 *  12  예비                   AN    20    130
 * </pre>
 */
public class KftcE21ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E2100";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 150;

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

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
		IfFieldUtil.putAN(b, 0, 3, bankCd); // 은행코드
		IfFieldUtil.putN(b, 3, 8, transferDt); // 이체일
		IfFieldUtil.putN(b, 11, 13, transferAmt); // 이체금액
		IfFieldUtil.putN(b, 24, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 31, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 47, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 55, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 85, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 95, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 97, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 117, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 130, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		bankCd = IfFieldUtil.getAN(b, 0, 3);
		transferDt = IfFieldUtil.getN(b, 3, 8);
		transferAmt = IfFieldUtil.getN(b, 11, 13);
		feeAmt = IfFieldUtil.getN(b, 24, 7);
		acctNo = IfFieldUtil.getAN(b, 31, 16);
		agreeDt = IfFieldUtil.getN(b, 47, 8);
		depositorNm = IfFieldUtil.getAN(b, 55, 30);
		cmsInstCd = IfFieldUtil.getAN(b, 85, 10);
		agreeMethodCd = IfFieldUtil.getAN(b, 95, 2);
		payerNo = IfFieldUtil.getAN(b, 97, 20);
		depositorJuminNo = IfFieldUtil.getAN(b, 117, 13);
		filler = IfFieldUtil.getAN(b, 130, 20);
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

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE21ReqMsg[");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
