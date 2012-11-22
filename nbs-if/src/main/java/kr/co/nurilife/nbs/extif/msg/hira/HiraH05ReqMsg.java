package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH05ReqMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 처리결과 회신 요청 전문 (전문코드 H0500, 본문 356 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.11.06     강민호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  사고내용                 AN   200      0
 *   2  지급금액                 N     13    200
 *   3  지급일                  N      8    213
 *   4  조사여부                 AN     1    221
 *   5  사고일                  N      8    222
 *   6  청구유형                 AN     2    230
 *   7  청구금액                 N     13    232
 *   8  사고장소                 AN    60    245
 *   9  청구일                  N      8    305
 *  10  청구번호                 AN    20    313
 *  11  부지급사유                AN     3    333
 *  12  예비                   AN    20    336
 * </pre>
 */
public class HiraH05ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "H0500";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 356;

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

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
		IfFieldUtil.putAN(b, 0, 200, accidentCn); // 사고내용
		IfFieldUtil.putN(b, 200, 13, payAmt); // 지급금액
		IfFieldUtil.putN(b, 213, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 221, 1, investYn); // 조사여부
		IfFieldUtil.putN(b, 222, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 230, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putN(b, 232, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 245, 60, accidentPlace); // 사고장소
		IfFieldUtil.putN(b, 305, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 313, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 333, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putAN(b, 336, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		accidentCn = IfFieldUtil.getAN(b, 0, 200);
		payAmt = IfFieldUtil.getN(b, 200, 13);
		payDt = IfFieldUtil.getN(b, 213, 8);
		investYn = IfFieldUtil.getAN(b, 221, 1);
		accidentDt = IfFieldUtil.getN(b, 222, 8);
		claimTypeCd = IfFieldUtil.getAN(b, 230, 2);
		claimAmt = IfFieldUtil.getN(b, 232, 13);
		accidentPlace = IfFieldUtil.getAN(b, 245, 60);
		claimDt = IfFieldUtil.getN(b, 305, 8);
		claimNo = IfFieldUtil.getAN(b, 313, 20);
		denyReasonCd = IfFieldUtil.getAN(b, 333, 3);
		filler = IfFieldUtil.getAN(b, 336, 20);
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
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

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH05ReqMsg[");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
