package kr.co.nurilife.nbs.extif.msg.post;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : PostP02ReqMsg.java
 * @Description : [POST 우정사업본부] 등기 배달 결과 요청 전문 (전문코드 P0200, 본문 1218 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.06.19     윤태식        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  배달상태                 AN     2     14
 *   4  문서유형                 AN     3     16
 *   5  반송사유                 AN     2     19
 *   6  내용                   AN  1000     21
 *   7  제목                   AN    60   1021
 *   8  등기번호                 AN    13   1081
 *   9  템플릿코드                AN    20   1094
 *  10  수신자명                 AN    40   1114
 *  11  발송일시                 N     14   1154
 *  12  회신번호                 AN    15   1168
 *  13  수신휴대폰                AN    15   1183
 *  14  예비                   AN    20   1198
 * </pre>
 */
public class PostP02ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "P0200";
	public static final String INST_CD = "550";
	public static final int BODY_LEN = 1218;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 16, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 19, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 21, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1021, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 1081, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 1094, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1114, 40, recvNm); // 수신자명
		IfFieldUtil.putN(b, 1154, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1168, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1183, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 1198, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		deliveryStatCd = IfFieldUtil.getAN(b, 14, 2);
		docTypeCd = IfFieldUtil.getAN(b, 16, 3);
		returnReasonCd = IfFieldUtil.getAN(b, 19, 2);
		msgBody = IfFieldUtil.getAN(b, 21, 1000);
		msgTitle = IfFieldUtil.getAN(b, 1021, 60);
		registNo = IfFieldUtil.getAN(b, 1081, 13);
		templateCd = IfFieldUtil.getAN(b, 1094, 20);
		recvNm = IfFieldUtil.getAN(b, 1114, 40);
		sendDt = IfFieldUtil.getN(b, 1154, 14);
		callbackNo = IfFieldUtil.getAN(b, 1168, 15);
		recvMobileNo = IfFieldUtil.getAN(b, 1183, 15);
		filler = IfFieldUtil.getAN(b, 1198, 20);
	}

	public String getTotCnt() {
		return totCnt;
	}

	public void setTotCnt(String totCnt) {
		this.totCnt = totCnt;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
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
		StringBuilder sb = new StringBuilder("PostP02ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
