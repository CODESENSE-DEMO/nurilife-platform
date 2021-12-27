package kr.co.nurilife.nbs.extif.msg.kakao;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KakaoK01ResMsg.java
 * @Description : [KKO 알림톡 중계사] 알림톡 발송 요청 응답 전문 (전문코드 K0110, 본문 1455 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2021.12.10     신미경        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  상품명                  AN    60    118
 *   6  특약수                  N      3    178
 *   7  상품코드                 AN    10    181
 *   8  대표특약코드               AN    10    191
 *   9  배달상태                 AN     2    201
 *  10  수신휴대폰                AN    15    203
 *  11  수신자명                 AN    40    218
 *  12  내용                   AN  1000    258
 *  13  보험료                  N     13   1258
 *  14  계약일                  N      8   1271
 *  15  납입기간                 N      3   1279
 *  16  반송사유                 AN     2   1282
 *  17  발송일시                 N     14   1284
 *  18  계약상태                 AN     2   1298
 *  19  수익자명                 AN    40   1300
 *  20  회신번호                 AN    15   1340
 *  21  실효일                  N      8   1355
 *  22  만기일                  N      8   1363
 *  23  보험기간                 N      3   1371
 *  24  해지사유                 AN     2   1374
 *  25  문서유형                 AN     3   1376
 *  26  피보험자주민번호             AN    13   1379
 *  27  계약자주민번호              AN    13   1392
 *  28  예비                   AN    50   1405
 * </pre>
 */
public class KakaoK01ResMsg extends IfMsgBase {

	public static final String MSG_CD = "K0110";
	public static final String INST_CD = "560";
	public static final int BODY_LEN = 1455;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 178, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 181, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 191, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 201, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 203, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 218, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 258, 1000, msgBody); // 내용
		IfFieldUtil.putN(b, 1258, 13, premium); // 보험료
		IfFieldUtil.putN(b, 1271, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 1279, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 1282, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putN(b, 1284, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1298, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 1300, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 1340, 15, callbackNo); // 회신번호
		IfFieldUtil.putN(b, 1355, 8, lapseDt); // 실효일
		IfFieldUtil.putN(b, 1363, 8, expDt); // 만기일
		IfFieldUtil.putN(b, 1371, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 1374, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 1376, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1379, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 1392, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 1405, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		prodNm = IfFieldUtil.getAN(b, 118, 60);
		riderCnt = IfFieldUtil.getN(b, 178, 3);
		prodCd = IfFieldUtil.getAN(b, 181, 10);
		mainRiderCd = IfFieldUtil.getAN(b, 191, 10);
		deliveryStatCd = IfFieldUtil.getAN(b, 201, 2);
		recvMobileNo = IfFieldUtil.getAN(b, 203, 15);
		recvNm = IfFieldUtil.getAN(b, 218, 40);
		msgBody = IfFieldUtil.getAN(b, 258, 1000);
		premium = IfFieldUtil.getN(b, 1258, 13);
		contDt = IfFieldUtil.getN(b, 1271, 8);
		payTermYy = IfFieldUtil.getN(b, 1279, 3);
		returnReasonCd = IfFieldUtil.getAN(b, 1282, 2);
		sendDt = IfFieldUtil.getN(b, 1284, 14);
		contStatCd = IfFieldUtil.getAN(b, 1298, 2);
		benefNm = IfFieldUtil.getAN(b, 1300, 40);
		callbackNo = IfFieldUtil.getAN(b, 1340, 15);
		lapseDt = IfFieldUtil.getN(b, 1355, 8);
		expDt = IfFieldUtil.getN(b, 1363, 8);
		insTermYy = IfFieldUtil.getN(b, 1371, 3);
		cancelReasonCd = IfFieldUtil.getAN(b, 1374, 2);
		docTypeCd = IfFieldUtil.getAN(b, 1376, 3);
		insuredJuminNo = IfFieldUtil.getAN(b, 1379, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 1392, 13);
		filler = IfFieldUtil.getAN(b, 1405, 50);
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

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KakaoK01ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
