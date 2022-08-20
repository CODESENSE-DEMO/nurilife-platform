package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE22ReqMsg.java
 * @Description : [KFTC 금융결제원] 출금 결과 요청 전문 (전문코드 E2200, 본문 160 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2022.08.17     박지영        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  은행코드                 AN     3      0
 *   2  계좌번호                 AN    16      3
 *   3  수수료                  N      7     19
 *   4  예금주생년월일/사업자번호        AN    13     26
 *   5  동의방법                 AN     2     39
 *   6  동의일                  N      8     41
 *   7  이체일                  N      8     49
 *   8  CMS이용기관코드            AN    10     57
 *   9  이체금액                 N     13     67
 *  10  예금주명                 AN    30     80
 *  11  납부자번호                AN    20    110
 *  12  예비                   AN    30    130
 * </pre>
 */
public class KftcE22ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E2200";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 160;

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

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
		IfFieldUtil.putAN(b, 0, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 3, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 19, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 26, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 39, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putN(b, 41, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 49, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 57, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 67, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 80, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 110, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 130, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		bankCd = IfFieldUtil.getAN(b, 0, 3);
		acctNo = IfFieldUtil.getAN(b, 3, 16);
		feeAmt = IfFieldUtil.getN(b, 19, 7);
		depositorJuminNo = IfFieldUtil.getAN(b, 26, 13);
		agreeMethodCd = IfFieldUtil.getAN(b, 39, 2);
		agreeDt = IfFieldUtil.getN(b, 41, 8);
		transferDt = IfFieldUtil.getN(b, 49, 8);
		cmsInstCd = IfFieldUtil.getAN(b, 57, 10);
		transferAmt = IfFieldUtil.getN(b, 67, 13);
		depositorNm = IfFieldUtil.getAN(b, 80, 30);
		payerNo = IfFieldUtil.getAN(b, 110, 20);
		filler = IfFieldUtil.getAN(b, 130, 30);
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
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

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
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
		StringBuilder sb = new StringBuilder("KftcE22ReqMsg[");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
