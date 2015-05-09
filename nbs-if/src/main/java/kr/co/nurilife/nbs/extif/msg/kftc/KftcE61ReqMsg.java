package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE61ReqMsg.java
 * @Description : [KFTC 금융결제원] 보험금 지급 이체 요청 전문 (전문코드 E6100, 본문 486 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.05.26     최동욱        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  청구유형                 AN     2      0
 *   2  이체일                  N      8      2
 *   3  은행코드                 AN     3     10
 *   4  이체금액                 N     13     13
 *   5  납부자번호                AN    20     26
 *   6  청구금액                 N     13     46
 *   7  지급일                  N      8     59
 *   8  수수료                  N      7     67
 *   9  사고장소                 AN    60     74
 *  10  동의일                  N      8    134
 *  11  청구번호                 AN    20    142
 *  12  사고일                  N      8    162
 *  13  청구일                  N      8    170
 *  14  CMS이용기관코드            AN    10    178
 *  15  예금주명                 AN    30    188
 *  16  예금주생년월일/사업자번호        AN    13    218
 *  17  계좌번호                 AN    16    231
 *  18  부지급사유                AN     3    247
 *  19  지급금액                 N     13    250
 *  20  사고내용                 AN   200    263
 *  21  동의방법                 AN     2    463
 *  22  조사여부                 AN     1    465
 *  23  예비                   AN    20    466
 * </pre>
 */
public class KftcE61ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E6100";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 486;

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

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
		IfFieldUtil.putAN(b, 0, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putN(b, 2, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 10, 3, bankCd); // 은행코드
		IfFieldUtil.putN(b, 13, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 26, 20, payerNo); // 납부자번호
		IfFieldUtil.putN(b, 46, 13, claimAmt); // 청구금액
		IfFieldUtil.putN(b, 59, 8, payDt); // 지급일
		IfFieldUtil.putN(b, 67, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 74, 60, accidentPlace); // 사고장소
		IfFieldUtil.putN(b, 134, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 142, 20, claimNo); // 청구번호
		IfFieldUtil.putN(b, 162, 8, accidentDt); // 사고일
		IfFieldUtil.putN(b, 170, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 178, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 188, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 218, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 231, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 247, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 250, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 263, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 463, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 465, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 466, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		claimTypeCd = IfFieldUtil.getAN(b, 0, 2);
		transferDt = IfFieldUtil.getN(b, 2, 8);
		bankCd = IfFieldUtil.getAN(b, 10, 3);
		transferAmt = IfFieldUtil.getN(b, 13, 13);
		payerNo = IfFieldUtil.getAN(b, 26, 20);
		claimAmt = IfFieldUtil.getN(b, 46, 13);
		payDt = IfFieldUtil.getN(b, 59, 8);
		feeAmt = IfFieldUtil.getN(b, 67, 7);
		accidentPlace = IfFieldUtil.getAN(b, 74, 60);
		agreeDt = IfFieldUtil.getN(b, 134, 8);
		claimNo = IfFieldUtil.getAN(b, 142, 20);
		accidentDt = IfFieldUtil.getN(b, 162, 8);
		claimDt = IfFieldUtil.getN(b, 170, 8);
		cmsInstCd = IfFieldUtil.getAN(b, 178, 10);
		depositorNm = IfFieldUtil.getAN(b, 188, 30);
		depositorJuminNo = IfFieldUtil.getAN(b, 218, 13);
		acctNo = IfFieldUtil.getAN(b, 231, 16);
		denyReasonCd = IfFieldUtil.getAN(b, 247, 3);
		payAmt = IfFieldUtil.getN(b, 250, 13);
		accidentCn = IfFieldUtil.getAN(b, 263, 200);
		agreeMethodCd = IfFieldUtil.getAN(b, 463, 2);
		investYn = IfFieldUtil.getAN(b, 465, 1);
		filler = IfFieldUtil.getAN(b, 466, 20);
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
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

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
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

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE61ReqMsg[");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
