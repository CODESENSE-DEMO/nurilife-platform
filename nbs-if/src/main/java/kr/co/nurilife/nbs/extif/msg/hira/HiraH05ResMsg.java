package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH05ResMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 처리결과 회신 응답 전문 (전문코드 H0510, 본문 490 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.03.07     신미경        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  청구일                  N      8    104
 *   4  청구번호                 AN    20    112
 *   5  사고일                  N      8    132
 *   6  부지급사유                AN     3    140
 *   7  지급일                  N      8    143
 *   8  사고장소                 AN    60    151
 *   9  지급금액                 N     13    211
 *  10  사고내용                 AN   200    224
 *  11  청구금액                 N     13    424
 *  12  청구유형                 AN     2    437
 *  13  조사여부                 AN     1    439
 *  14  예비                   AN    50    440
 * </pre>
 */
public class HiraH05ResMsg extends IfMsgBase {

	public static final String MSG_CD = "H0510";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 490;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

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
		IfFieldUtil.putN(b, 104, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 112, 20, claimNo); // 청구번호
		IfFieldUtil.putN(b, 132, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 140, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 143, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 151, 60, accidentPlace); // 사고장소
		IfFieldUtil.putN(b, 211, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 224, 200, accidentCn); // 사고내용
		IfFieldUtil.putN(b, 424, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 437, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 439, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 440, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		claimDt = IfFieldUtil.getN(b, 104, 8);
		claimNo = IfFieldUtil.getAN(b, 112, 20);
		accidentDt = IfFieldUtil.getN(b, 132, 8);
		denyReasonCd = IfFieldUtil.getAN(b, 140, 3);
		payDt = IfFieldUtil.getN(b, 143, 8);
		accidentPlace = IfFieldUtil.getAN(b, 151, 60);
		payAmt = IfFieldUtil.getN(b, 211, 13);
		accidentCn = IfFieldUtil.getAN(b, 224, 200);
		claimAmt = IfFieldUtil.getN(b, 424, 13);
		claimTypeCd = IfFieldUtil.getAN(b, 437, 2);
		investYn = IfFieldUtil.getAN(b, 439, 1);
		filler = IfFieldUtil.getAN(b, 440, 50);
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

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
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

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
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
		StringBuilder sb = new StringBuilder("HiraH05ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
