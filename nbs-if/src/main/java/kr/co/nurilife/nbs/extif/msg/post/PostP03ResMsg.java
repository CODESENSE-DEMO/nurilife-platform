package kr.co.nurilife.nbs.extif.msg.post;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : PostP03ResMsg.java
 * @Description : [POST 우정사업본부] 반송 통지 응답 전문 (전문코드 P0310, 본문 1793 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.07.22     서준호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  수신휴대폰                AN    15    104
 *   4  반송사유                 AN     2    119
 *   5  전화번호                 AN    15    121
 *   6  등기번호                 AN    13    136
 *   7  회신번호                 AN    15    149
 *   8  휴대폰번호                AN    15    164
 *   9  우편번호                 AN     6    179
 *  10  주민등록번호               AN    13    185
 *  11  상세주소                 AN   100    198
 *  12  수신자명                 AN    40    298
 *  13  고객명                  AN    40    338
 *  14  내용                   AN  1000    378
 *  15  직업코드                 AN     6   1378
 *  16  외국인여부                AN     1   1384
 *  17  고객등급                 AN     2   1385
 *  18  제목                   AN    60   1387
 *  19  문서유형                 AN     3   1447
 *  20  발송일시                 N     14   1450
 *  21  연계정보(CI)             AN    88   1464
 *  22  기본주소                 AN   100   1552
 *  23  성별                   AN     1   1652
 *  24  템플릿코드                AN    20   1653
 *  25  이메일                  AN    60   1673
 *  26  배달상태                 AN     2   1733
 *  27  생년월일                 N      8   1735
 *  28  예비                   AN    50   1743
 * </pre>
 */
public class PostP03ResMsg extends IfMsgBase {

	public static final String MSG_CD = "P0310";
	public static final String INST_CD = "550";
	public static final int BODY_LEN = 1793;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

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
		IfFieldUtil.putAN(b, 119, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 121, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 136, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 149, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 164, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 179, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 185, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 198, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 298, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 338, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 378, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1378, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 1384, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 1385, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 1387, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 1447, 3, docTypeCd); // 문서유형
		IfFieldUtil.putN(b, 1450, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1464, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 1552, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 1652, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 1653, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1673, 60, email); // 이메일
		IfFieldUtil.putAN(b, 1733, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putN(b, 1735, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 1743, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		recvMobileNo = IfFieldUtil.getAN(b, 104, 15);
		returnReasonCd = IfFieldUtil.getAN(b, 119, 2);
		telNo = IfFieldUtil.getAN(b, 121, 15);
		registNo = IfFieldUtil.getAN(b, 136, 13);
		callbackNo = IfFieldUtil.getAN(b, 149, 15);
		mobileNo = IfFieldUtil.getAN(b, 164, 15);
		zipCd = IfFieldUtil.getAN(b, 179, 6);
		juminNo = IfFieldUtil.getAN(b, 185, 13);
		addr2 = IfFieldUtil.getAN(b, 198, 100);
		recvNm = IfFieldUtil.getAN(b, 298, 40);
		custNm = IfFieldUtil.getAN(b, 338, 40);
		msgBody = IfFieldUtil.getAN(b, 378, 1000);
		jobCd = IfFieldUtil.getAN(b, 1378, 6);
		foreignYn = IfFieldUtil.getAN(b, 1384, 1);
		custGradeCd = IfFieldUtil.getAN(b, 1385, 2);
		msgTitle = IfFieldUtil.getAN(b, 1387, 60);
		docTypeCd = IfFieldUtil.getAN(b, 1447, 3);
		sendDt = IfFieldUtil.getN(b, 1450, 14);
		ciNo = IfFieldUtil.getAN(b, 1464, 88);
		addr1 = IfFieldUtil.getAN(b, 1552, 100);
		sexCd = IfFieldUtil.getAN(b, 1652, 1);
		templateCd = IfFieldUtil.getAN(b, 1653, 20);
		email = IfFieldUtil.getAN(b, 1673, 60);
		deliveryStatCd = IfFieldUtil.getAN(b, 1733, 2);
		birthDt = IfFieldUtil.getN(b, 1735, 8);
		filler = IfFieldUtil.getAN(b, 1743, 50);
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

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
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

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("PostP03ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
