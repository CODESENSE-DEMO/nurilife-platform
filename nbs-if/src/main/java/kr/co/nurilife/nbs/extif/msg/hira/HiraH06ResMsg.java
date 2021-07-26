package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH06ResMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 추가서류 요청 응답 전문 (전문코드 H0610, 본문 1674 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2021.07.08     오지은        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  수신휴대폰                AN    15    104
 *   4  배달상태                 AN     2    119
 *   5  템플릿코드                AN    20    121
 *   6  사고장소                 AN    60    141
 *   7  청구번호                 AN    20    201
 *   8  청구일                  N      8    221
 *   9  등기번호                 AN    13    229
 *  10  지급일                  N      8    242
 *  11  제목                   AN    60    250
 *  12  발송일시                 N     14    310
 *  13  지급금액                 N     13    324
 *  14  부지급사유                AN     3    337
 *  15  사고일                  N      8    340
 *  16  내용                   AN  1000    348
 *  17  반송사유                 AN     2   1348
 *  18  청구금액                 N     13   1350
 *  19  문서유형                 AN     3   1363
 *  20  청구유형                 AN     2   1366
 *  21  수신자명                 AN    40   1368
 *  22  회신번호                 AN    15   1408
 *  23  조사여부                 AN     1   1423
 *  24  사고내용                 AN   200   1424
 *  25  예비                   AN    50   1624
 * </pre>
 */
public class HiraH06ResMsg extends IfMsgBase {

	public static final String MSG_CD = "H0610";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 1674;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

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
		IfFieldUtil.putAN(b, 104, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 119, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 121, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 141, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 201, 20, claimNo); // 청구번호
		IfFieldUtil.putN(b, 221, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 229, 13, registNo); // 등기번호
		IfFieldUtil.putN(b, 242, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 250, 60, msgTitle); // 제목
		IfFieldUtil.putN(b, 310, 14, sendDt); // 발송일시
		IfFieldUtil.putN(b, 324, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 337, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 340, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 348, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1348, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putN(b, 1350, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 1363, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1366, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 1368, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 1408, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1423, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 1424, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 1624, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		recvMobileNo = IfFieldUtil.getAN(b, 104, 15);
		deliveryStatCd = IfFieldUtil.getAN(b, 119, 2);
		templateCd = IfFieldUtil.getAN(b, 121, 20);
		accidentPlace = IfFieldUtil.getAN(b, 141, 60);
		claimNo = IfFieldUtil.getAN(b, 201, 20);
		claimDt = IfFieldUtil.getN(b, 221, 8);
		registNo = IfFieldUtil.getAN(b, 229, 13);
		payDt = IfFieldUtil.getN(b, 242, 8);
		msgTitle = IfFieldUtil.getAN(b, 250, 60);
		sendDt = IfFieldUtil.getN(b, 310, 14);
		payAmt = IfFieldUtil.getN(b, 324, 13);
		denyReasonCd = IfFieldUtil.getAN(b, 337, 3);
		accidentDt = IfFieldUtil.getN(b, 340, 8);
		msgBody = IfFieldUtil.getAN(b, 348, 1000);
		returnReasonCd = IfFieldUtil.getAN(b, 1348, 2);
		claimAmt = IfFieldUtil.getN(b, 1350, 13);
		docTypeCd = IfFieldUtil.getAN(b, 1363, 3);
		claimTypeCd = IfFieldUtil.getAN(b, 1366, 2);
		recvNm = IfFieldUtil.getAN(b, 1368, 40);
		callbackNo = IfFieldUtil.getAN(b, 1408, 15);
		investYn = IfFieldUtil.getAN(b, 1423, 1);
		accidentCn = IfFieldUtil.getAN(b, 1424, 200);
		filler = IfFieldUtil.getAN(b, 1624, 50);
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

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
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

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH06ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
