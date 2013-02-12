package kr.co.nurilife.nbs.extif.msg.kakao;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KakaoK02ResMsg.java
 * @Description : [KKO 알림톡 중계사] 알림톡 발송 결과 응답 전문 (전문코드 K0210, 본문 1338 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.02.06     장혜린        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  내용                   AN  1000    104
 *   4  반송사유                 AN     2   1104
 *   5  수신휴대폰                AN    15   1106
 *   6  템플릿코드                AN    20   1121
 *   7  배달상태                 AN     2   1141
 *   8  제목                   AN    60   1143
 *   9  문서유형                 AN     3   1203
 *  10  회신번호                 AN    15   1206
 *  11  수신자명                 AN    40   1221
 *  12  등기번호                 AN    13   1261
 *  13  발송일시                 N     14   1274
 *  14  예비                   AN    50   1288
 * </pre>
 */
public class KakaoK02ResMsg extends IfMsgBase {

	public static final String MSG_CD = "K0210";
	public static final String INST_CD = "560";
	public static final int BODY_LEN = 1338;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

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
		IfFieldUtil.putAN(b, 104, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1104, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 1106, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 1121, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1141, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 1143, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 1203, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1206, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1221, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 1261, 13, registNo); // 등기번호
		IfFieldUtil.putN(b, 1274, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1288, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		msgBody = IfFieldUtil.getAN(b, 104, 1000);
		returnReasonCd = IfFieldUtil.getAN(b, 1104, 2);
		recvMobileNo = IfFieldUtil.getAN(b, 1106, 15);
		templateCd = IfFieldUtil.getAN(b, 1121, 20);
		deliveryStatCd = IfFieldUtil.getAN(b, 1141, 2);
		msgTitle = IfFieldUtil.getAN(b, 1143, 60);
		docTypeCd = IfFieldUtil.getAN(b, 1203, 3);
		callbackNo = IfFieldUtil.getAN(b, 1206, 15);
		recvNm = IfFieldUtil.getAN(b, 1221, 40);
		registNo = IfFieldUtil.getAN(b, 1261, 13);
		sendDt = IfFieldUtil.getN(b, 1274, 14);
		filler = IfFieldUtil.getAN(b, 1288, 50);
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

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KakaoK02ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
