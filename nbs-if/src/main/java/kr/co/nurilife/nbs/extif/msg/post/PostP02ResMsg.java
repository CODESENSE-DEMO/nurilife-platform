package kr.co.nurilife.nbs.extif.msg.post;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : PostP02ResMsg.java
 * @Description : [POST 우정사업본부] 등기 배달 결과 응답 전문 (전문코드 P0210, 본문 1388 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.01.02     황보람        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  제목                   AN    60    104
 *   4  템플릿코드                AN    20    164
 *   5  반송사유                 AN     2    184
 *   6  배달상태                 AN     2    186
 *   7  내용                   AN  1000    188
 *   8  문서유형                 AN     3   1188
 *   9  수신자명                 AN    40   1191
 *  10  발송일시                 N     14   1231
 *  11  회신번호                 AN    15   1245
 *  12  등기번호                 AN    13   1260
 *  13  수신휴대폰                AN    15   1273
 *  14  예비                   AN   100   1288
 * </pre>
 */
public class PostP02ResMsg extends IfMsgBase {

	public static final String MSG_CD = "P0210";
	public static final String INST_CD = "550";
	public static final int BODY_LEN = 1388;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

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
		IfFieldUtil.putAN(b, 104, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 164, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 184, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 186, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 188, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1188, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1191, 40, recvNm); // 수신자명
		IfFieldUtil.putN(b, 1231, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1245, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1260, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 1273, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 1288, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		msgTitle = IfFieldUtil.getAN(b, 104, 60);
		templateCd = IfFieldUtil.getAN(b, 164, 20);
		returnReasonCd = IfFieldUtil.getAN(b, 184, 2);
		deliveryStatCd = IfFieldUtil.getAN(b, 186, 2);
		msgBody = IfFieldUtil.getAN(b, 188, 1000);
		docTypeCd = IfFieldUtil.getAN(b, 1188, 3);
		recvNm = IfFieldUtil.getAN(b, 1191, 40);
		sendDt = IfFieldUtil.getN(b, 1231, 14);
		callbackNo = IfFieldUtil.getAN(b, 1245, 15);
		registNo = IfFieldUtil.getAN(b, 1260, 13);
		recvMobileNo = IfFieldUtil.getAN(b, 1273, 15);
		filler = IfFieldUtil.getAN(b, 1288, 100);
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

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("PostP02ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
