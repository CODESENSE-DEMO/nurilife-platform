package kr.co.nurilife.nbs.extif.msg.kakao;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KakaoK01ReqMsg.java
 * @Description : [KKO 알림톡 중계사] 알림톡 발송 요청 요청 전문 (전문코드 K0100, 본문 1537 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.03.25     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  등기번호                 AN    13      0
 *   2  대표특약코드               AN    10     13
 *   3  수익자명                 AN    40     23
 *   4  발송일시                 N     14     63
 *   5  계약일                  N      8     77
 *   6  해지일                  N      8     85
 *   7  납입주기                 AN     2     93
 *   8  수신자명                 AN    40     95
 *   9  피보험자주민번호             AN    13    135
 *  10  회신번호                 AN    15    148
 *  11  수신휴대폰                AN    15    163
 *  12  상품명                  AN    60    178
 *  13  특약수                  N      3    238
 *  14  내용                   AN  1000    241
 *  15  배달상태                 AN     2   1241
 *  16  해지사유                 AN     2   1243
 *  17  제목                   AN    60   1245
 *  18  납입기간                 N      3   1305
 *  19  만기일                  N      8   1308
 *  20  템플릿코드                AN    20   1316
 *  21  상품코드                 AN    10   1336
 *  22  상품분류                 AN     2   1346
 *  23  반송사유                 AN     2   1348
 *  24  증권번호                 AN    20   1350
 *  25  보험료                  N     13   1370
 *  26  계약자주민번호              AN    13   1383
 *  27  계약상태                 AN     2   1396
 *  28  가입금액                 N     15   1398
 *  29  피보험자명                AN    40   1413
 *  30  보험기간                 N      3   1453
 *  31  계약자명                 AN    40   1456
 *  32  실효일                  N      8   1496
 *  33  문서유형                 AN     3   1504
 *  34  예비                   AN    30   1507
 * </pre>
 */
public class KakaoK01ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "K0100";
	public static final String INST_CD = "560";
	public static final int BODY_LEN = 1537;

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 예비 (AN 30) */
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
		IfFieldUtil.putAN(b, 0, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 13, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 23, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 63, 14, sendDt); // 발송일시
		IfFieldUtil.putN(b, 77, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 85, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 93, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 95, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 135, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 148, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 163, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 178, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 238, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 241, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1241, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 1243, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 1245, 60, msgTitle); // 제목
		IfFieldUtil.putN(b, 1305, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 1308, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 1316, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1336, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 1346, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 1348, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 1350, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 1370, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 1383, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 1396, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 1398, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 1413, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 1453, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 1456, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 1496, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 1504, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1507, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		registNo = IfFieldUtil.getAN(b, 0, 13);
		mainRiderCd = IfFieldUtil.getAN(b, 13, 10);
		benefNm = IfFieldUtil.getAN(b, 23, 40);
		sendDt = IfFieldUtil.getN(b, 63, 14);
		contDt = IfFieldUtil.getN(b, 77, 8);
		cancelDt = IfFieldUtil.getN(b, 85, 8);
		payCycleCd = IfFieldUtil.getAN(b, 93, 2);
		recvNm = IfFieldUtil.getAN(b, 95, 40);
		insuredJuminNo = IfFieldUtil.getAN(b, 135, 13);
		callbackNo = IfFieldUtil.getAN(b, 148, 15);
		recvMobileNo = IfFieldUtil.getAN(b, 163, 15);
		prodNm = IfFieldUtil.getAN(b, 178, 60);
		riderCnt = IfFieldUtil.getN(b, 238, 3);
		msgBody = IfFieldUtil.getAN(b, 241, 1000);
		deliveryStatCd = IfFieldUtil.getAN(b, 1241, 2);
		cancelReasonCd = IfFieldUtil.getAN(b, 1243, 2);
		msgTitle = IfFieldUtil.getAN(b, 1245, 60);
		payTermYy = IfFieldUtil.getN(b, 1305, 3);
		expDt = IfFieldUtil.getN(b, 1308, 8);
		templateCd = IfFieldUtil.getAN(b, 1316, 20);
		prodCd = IfFieldUtil.getAN(b, 1336, 10);
		prodTypeCd = IfFieldUtil.getAN(b, 1346, 2);
		returnReasonCd = IfFieldUtil.getAN(b, 1348, 2);
		contNo = IfFieldUtil.getAN(b, 1350, 20);
		premium = IfFieldUtil.getN(b, 1370, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 1383, 13);
		contStatCd = IfFieldUtil.getAN(b, 1396, 2);
		sumAssured = IfFieldUtil.getN(b, 1398, 15);
		insuredNm = IfFieldUtil.getAN(b, 1413, 40);
		insTermYy = IfFieldUtil.getN(b, 1453, 3);
		contractorNm = IfFieldUtil.getAN(b, 1456, 40);
		lapseDt = IfFieldUtil.getN(b, 1496, 8);
		docTypeCd = IfFieldUtil.getAN(b, 1504, 3);
		filler = IfFieldUtil.getAN(b, 1507, 30);
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KakaoK01ReqMsg[");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
