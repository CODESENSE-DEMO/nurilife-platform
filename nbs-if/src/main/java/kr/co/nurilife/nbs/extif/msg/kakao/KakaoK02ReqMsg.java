package kr.co.nurilife.nbs.extif.msg.kakao;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KakaoK02ReqMsg.java
 * @Description : [KKO 알림톡 중계사] 알림톡 발송 결과 요청 전문 (전문코드 K0200, 본문 1298 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.02.28     서준호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  내용                   AN  1000     14
 *   4  발송일시                 N     14   1014
 *   5  수신휴대폰                AN    15   1028
 *   6  제목                   AN    60   1043
 *   7  등기번호                 AN    13   1103
 *   8  배달상태                 AN     2   1116
 *   9  문서유형                 AN     3   1118
 *  10  반송사유                 AN     2   1121
 *  11  템플릿코드                AN    20   1123
 *  12  회신번호                 AN    15   1143
 *  13  수신자명                 AN    40   1158
 *  14  예비                   AN   100   1198
 * </pre>
 */
public class KakaoK02ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "K0200";
	public static final String INST_CD = "560";
	public static final int BODY_LEN = 1298;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 1000, msgBody); // 내용
		IfFieldUtil.putN(b, 1014, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1028, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 1043, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 1103, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 1116, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 1118, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1121, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 1123, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1143, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1158, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 1198, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		msgBody = IfFieldUtil.getAN(b, 14, 1000);
		sendDt = IfFieldUtil.getN(b, 1014, 14);
		recvMobileNo = IfFieldUtil.getAN(b, 1028, 15);
		msgTitle = IfFieldUtil.getAN(b, 1043, 60);
		registNo = IfFieldUtil.getAN(b, 1103, 13);
		deliveryStatCd = IfFieldUtil.getAN(b, 1116, 2);
		docTypeCd = IfFieldUtil.getAN(b, 1118, 3);
		returnReasonCd = IfFieldUtil.getAN(b, 1121, 2);
		templateCd = IfFieldUtil.getAN(b, 1123, 20);
		callbackNo = IfFieldUtil.getAN(b, 1143, 15);
		recvNm = IfFieldUtil.getAN(b, 1158, 40);
		filler = IfFieldUtil.getAN(b, 1198, 100);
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

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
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

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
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

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KakaoK02ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
