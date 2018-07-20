package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE61ResMsg.java
 * @Description : [KFTC 금융결제원] 보험금 지급 이체 응답 전문 (전문코드 E6110, 본문 670 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.07.19     박지영        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  청구일                  N      8    104
 *   4  조사여부                 AN     1    112
 *   5  예금주명                 AN    30    113
 *   6  동의일                  N      8    143
 *   7  지급일                  N      8    151
 *   8  부지급사유                AN     3    159
 *   9  청구금액                 N     13    162
 *  10  사고장소                 AN    60    175
 *  11  예금주생년월일/사업자번호        AN    13    235
 *  12  계좌번호                 AN    16    248
 *  13  이체금액                 N     13    264
 *  14  청구유형                 AN     2    277
 *  15  사고내용                 AN   200    279
 *  16  이체일                  N      8    479
 *  17  은행코드                 AN     3    487
 *  18  CMS이용기관코드            AN    10    490
 *  19  청구번호                 AN    20    500
 *  20  납부자번호                AN    20    520
 *  21  동의방법                 AN     2    540
 *  22  지급금액                 N     13    542
 *  23  수수료                  N      7    555
 *  24  사고일                  N      8    562
 *  25  예비                   AN   100    570
 * </pre>
 */
public class KftcE61ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E6110";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 670;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putN(b, 104, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 112, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 113, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 143, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 151, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 159, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 162, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 175, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 235, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 248, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 264, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 277, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 279, 200, accidentCn); // 사고내용
		IfFieldUtil.putN(b, 479, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 487, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 490, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 500, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 520, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 540, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putN(b, 542, 13, payAmt); // 지급금액
		IfFieldUtil.putN(b, 555, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 562, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 570, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		claimDt = IfFieldUtil.getN(b, 104, 8);
		investYn = IfFieldUtil.getAN(b, 112, 1);
		depositorNm = IfFieldUtil.getAN(b, 113, 30);
		agreeDt = IfFieldUtil.getN(b, 143, 8);
		payDt = IfFieldUtil.getN(b, 151, 8);
		denyReasonCd = IfFieldUtil.getAN(b, 159, 3);
		claimAmt = IfFieldUtil.getN(b, 162, 13);
		accidentPlace = IfFieldUtil.getAN(b, 175, 60);
		depositorJuminNo = IfFieldUtil.getAN(b, 235, 13);
		acctNo = IfFieldUtil.getAN(b, 248, 16);
		transferAmt = IfFieldUtil.getN(b, 264, 13);
		claimTypeCd = IfFieldUtil.getAN(b, 277, 2);
		accidentCn = IfFieldUtil.getAN(b, 279, 200);
		transferDt = IfFieldUtil.getN(b, 479, 8);
		bankCd = IfFieldUtil.getAN(b, 487, 3);
		cmsInstCd = IfFieldUtil.getAN(b, 490, 10);
		claimNo = IfFieldUtil.getAN(b, 500, 20);
		payerNo = IfFieldUtil.getAN(b, 520, 20);
		agreeMethodCd = IfFieldUtil.getAN(b, 540, 2);
		payAmt = IfFieldUtil.getN(b, 542, 13);
		feeAmt = IfFieldUtil.getN(b, 555, 7);
		accidentDt = IfFieldUtil.getN(b, 562, 8);
		filler = IfFieldUtil.getAN(b, 570, 100);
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

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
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

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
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

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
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

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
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

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE61ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
