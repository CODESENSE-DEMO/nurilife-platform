package kr.co.nurilife.nbs.extif.msg.post;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : PostP03ReqMsg.java
 * @Description : [POST 우정사업본부] 반송 통지 요청 전문 (전문코드 P0300, 본문 1689 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.07.15     권혁진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  휴대폰번호                AN    15      0
 *   2  성별                   AN     1     15
 *   3  제목                   AN    60     16
 *   4  배달상태                 AN     2     76
 *   5  기본주소                 AN   100     78
 *   6  수신자명                 AN    40    178
 *   7  발송일시                 N     14    218
 *   8  수신휴대폰                AN    15    232
 *   9  템플릿코드                AN    20    247
 *  10  상세주소                 AN   100    267
 *  11  반송사유                 AN     2    367
 *  12  문서유형                 AN     3    369
 *  13  등기번호                 AN    13    372
 *  14  고객등급                 AN     2    385
 *  15  직업코드                 AN     6    387
 *  16  연계정보(CI)             AN    88    393
 *  17  내용                   AN  1000    481
 *  18  우편번호                 AN     6   1481
 *  19  전화번호                 AN    15   1487
 *  20  회신번호                 AN    15   1502
 *  21  이메일                  AN    60   1517
 *  22  외국인여부                AN     1   1577
 *  23  생년월일                 N      8   1578
 *  24  주민등록번호               AN    13   1586
 *  25  고객명                  AN    40   1599
 *  26  예비                   AN    50   1639
 * </pre>
 */
public class PostP03ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "P0300";
	public static final String INST_CD = "550";
	public static final int BODY_LEN = 1689;

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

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
		IfFieldUtil.putAN(b, 0, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 15, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 16, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 76, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 78, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 178, 40, recvNm); // 수신자명
		IfFieldUtil.putN(b, 218, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 232, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 247, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 267, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 367, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 369, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 372, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 385, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 387, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 393, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 481, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1481, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 1487, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 1502, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1517, 60, email); // 이메일
		IfFieldUtil.putAN(b, 1577, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 1578, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 1586, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 1599, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 1639, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		mobileNo = IfFieldUtil.getAN(b, 0, 15);
		sexCd = IfFieldUtil.getAN(b, 15, 1);
		msgTitle = IfFieldUtil.getAN(b, 16, 60);
		deliveryStatCd = IfFieldUtil.getAN(b, 76, 2);
		addr1 = IfFieldUtil.getAN(b, 78, 100);
		recvNm = IfFieldUtil.getAN(b, 178, 40);
		sendDt = IfFieldUtil.getN(b, 218, 14);
		recvMobileNo = IfFieldUtil.getAN(b, 232, 15);
		templateCd = IfFieldUtil.getAN(b, 247, 20);
		addr2 = IfFieldUtil.getAN(b, 267, 100);
		returnReasonCd = IfFieldUtil.getAN(b, 367, 2);
		docTypeCd = IfFieldUtil.getAN(b, 369, 3);
		registNo = IfFieldUtil.getAN(b, 372, 13);
		custGradeCd = IfFieldUtil.getAN(b, 385, 2);
		jobCd = IfFieldUtil.getAN(b, 387, 6);
		ciNo = IfFieldUtil.getAN(b, 393, 88);
		msgBody = IfFieldUtil.getAN(b, 481, 1000);
		zipCd = IfFieldUtil.getAN(b, 1481, 6);
		telNo = IfFieldUtil.getAN(b, 1487, 15);
		callbackNo = IfFieldUtil.getAN(b, 1502, 15);
		email = IfFieldUtil.getAN(b, 1517, 60);
		foreignYn = IfFieldUtil.getAN(b, 1577, 1);
		birthDt = IfFieldUtil.getN(b, 1578, 8);
		juminNo = IfFieldUtil.getAN(b, 1586, 13);
		custNm = IfFieldUtil.getAN(b, 1599, 40);
		filler = IfFieldUtil.getAN(b, 1639, 50);
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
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

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getCallbackNo() {
		return callbackNo;
	}

	public void setCallbackNo(String callbackNo) {
		this.callbackNo = callbackNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("PostP03ReqMsg[");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
