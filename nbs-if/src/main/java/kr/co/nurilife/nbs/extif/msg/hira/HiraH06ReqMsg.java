package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH06ReqMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 추가서류 요청 요청 전문 (전문코드 H0600, 본문 1570 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.08.20     한승우        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  내용                   AN  1000      0
 *   2  사고장소                 AN    60   1000
 *   3  부지급사유                AN     3   1060
 *   4  청구유형                 AN     2   1063
 *   5  수신휴대폰                AN    15   1065
 *   6  청구금액                 N     13   1080
 *   7  수신자명                 AN    40   1093
 *   8  지급금액                 N     13   1133
 *   9  회신번호                 AN    15   1146
 *  10  청구일                  N      8   1161
 *  11  제목                   AN    60   1169
 *  12  발송일시                 N     14   1229
 *  13  지급일                  N      8   1243
 *  14  반송사유                 AN     2   1251
 *  15  청구번호                 AN    20   1253
 *  16  문서유형                 AN     3   1273
 *  17  템플릿코드                AN    20   1276
 *  18  등기번호                 AN    13   1296
 *  19  배달상태                 AN     2   1309
 *  20  사고일                  N      8   1311
 *  21  사고내용                 AN   200   1319
 *  22  조사여부                 AN     1   1519
 *  23  예비                   AN    50   1520
 * </pre>
 */
public class HiraH06ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "H0600";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 1570;

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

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
		IfFieldUtil.putAN(b, 0, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1000, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 1060, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putAN(b, 1063, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 1065, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putN(b, 1080, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 1093, 40, recvNm); // 수신자명
		IfFieldUtil.putN(b, 1133, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 1146, 15, callbackNo); // 회신번호
		IfFieldUtil.putN(b, 1161, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 1169, 60, msgTitle); // 제목
		IfFieldUtil.putN(b, 1229, 14, sendDt); // 발송일시
		IfFieldUtil.putN(b, 1243, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 1251, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 1253, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 1273, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1276, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1296, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 1309, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putN(b, 1311, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 1319, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 1519, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 1520, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		msgBody = IfFieldUtil.getAN(b, 0, 1000);
		accidentPlace = IfFieldUtil.getAN(b, 1000, 60);
		denyReasonCd = IfFieldUtil.getAN(b, 1060, 3);
		claimTypeCd = IfFieldUtil.getAN(b, 1063, 2);
		recvMobileNo = IfFieldUtil.getAN(b, 1065, 15);
		claimAmt = IfFieldUtil.getN(b, 1080, 13);
		recvNm = IfFieldUtil.getAN(b, 1093, 40);
		payAmt = IfFieldUtil.getN(b, 1133, 13);
		callbackNo = IfFieldUtil.getAN(b, 1146, 15);
		claimDt = IfFieldUtil.getN(b, 1161, 8);
		msgTitle = IfFieldUtil.getAN(b, 1169, 60);
		sendDt = IfFieldUtil.getN(b, 1229, 14);
		payDt = IfFieldUtil.getN(b, 1243, 8);
		returnReasonCd = IfFieldUtil.getAN(b, 1251, 2);
		claimNo = IfFieldUtil.getAN(b, 1253, 20);
		docTypeCd = IfFieldUtil.getAN(b, 1273, 3);
		templateCd = IfFieldUtil.getAN(b, 1276, 20);
		registNo = IfFieldUtil.getAN(b, 1296, 13);
		deliveryStatCd = IfFieldUtil.getAN(b, 1309, 2);
		accidentDt = IfFieldUtil.getN(b, 1311, 8);
		accidentCn = IfFieldUtil.getAN(b, 1319, 200);
		investYn = IfFieldUtil.getAN(b, 1519, 1);
		filler = IfFieldUtil.getAN(b, 1520, 50);
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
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
		StringBuilder sb = new StringBuilder("HiraH06ReqMsg[");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
