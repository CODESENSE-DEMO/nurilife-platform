package kr.co.nurilife.nbs.extif.msg.post;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : PostP01ReqMsg.java
 * @Description : [POST 우정사업본부] 등기우편 발송 의뢰 요청 전문 (전문코드 P0100, 본문 1739 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.06.05     박지영        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  제목                   AN    60      0
 *   2  외국인여부                AN     1     60
 *   3  고객명                  AN    40     61
 *   4  이메일                  AN    60    101
 *   5  템플릿코드                AN    20    161
 *   6  회신번호                 AN    15    181
 *   7  내용                   AN  1000    196
 *   8  전화번호                 AN    15   1196
 *   9  수신자명                 AN    40   1211
 *  10  배달상태                 AN     2   1251
 *  11  성별                   AN     1   1253
 *  12  직업코드                 AN     6   1254
 *  13  우편번호                 AN     6   1260
 *  14  주민등록번호               AN    13   1266
 *  15  상세주소                 AN   100   1279
 *  16  휴대폰번호                AN    15   1379
 *  17  등기번호                 AN    13   1394
 *  18  수신휴대폰                AN    15   1407
 *  19  기본주소                 AN   100   1422
 *  20  문서유형                 AN     3   1522
 *  21  생년월일                 N      8   1525
 *  22  고객등급                 AN     2   1533
 *  23  반송사유                 AN     2   1535
 *  24  발송일시                 N     14   1537
 *  25  연계정보(CI)             AN    88   1551
 *  26  예비                   AN   100   1639
 * </pre>
 */
public class PostP01ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "P0100";
	public static final String INST_CD = "550";
	public static final int BODY_LEN = 1739;

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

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
		IfFieldUtil.putAN(b, 0, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 60, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 61, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 101, 60, email); // 이메일
		IfFieldUtil.putAN(b, 161, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 181, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 196, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1196, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 1211, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 1251, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 1253, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 1254, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 1260, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 1266, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 1279, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 1379, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 1394, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 1407, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 1422, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 1522, 3, docTypeCd); // 문서유형
		IfFieldUtil.putN(b, 1525, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 1533, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 1535, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putN(b, 1537, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1551, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 1639, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		msgTitle = IfFieldUtil.getAN(b, 0, 60);
		foreignYn = IfFieldUtil.getAN(b, 60, 1);
		custNm = IfFieldUtil.getAN(b, 61, 40);
		email = IfFieldUtil.getAN(b, 101, 60);
		templateCd = IfFieldUtil.getAN(b, 161, 20);
		callbackNo = IfFieldUtil.getAN(b, 181, 15);
		msgBody = IfFieldUtil.getAN(b, 196, 1000);
		telNo = IfFieldUtil.getAN(b, 1196, 15);
		recvNm = IfFieldUtil.getAN(b, 1211, 40);
		deliveryStatCd = IfFieldUtil.getAN(b, 1251, 2);
		sexCd = IfFieldUtil.getAN(b, 1253, 1);
		jobCd = IfFieldUtil.getAN(b, 1254, 6);
		zipCd = IfFieldUtil.getAN(b, 1260, 6);
		juminNo = IfFieldUtil.getAN(b, 1266, 13);
		addr2 = IfFieldUtil.getAN(b, 1279, 100);
		mobileNo = IfFieldUtil.getAN(b, 1379, 15);
		registNo = IfFieldUtil.getAN(b, 1394, 13);
		recvMobileNo = IfFieldUtil.getAN(b, 1407, 15);
		addr1 = IfFieldUtil.getAN(b, 1422, 100);
		docTypeCd = IfFieldUtil.getAN(b, 1522, 3);
		birthDt = IfFieldUtil.getN(b, 1525, 8);
		custGradeCd = IfFieldUtil.getAN(b, 1533, 2);
		returnReasonCd = IfFieldUtil.getAN(b, 1535, 2);
		sendDt = IfFieldUtil.getN(b, 1537, 14);
		ciNo = IfFieldUtil.getAN(b, 1551, 88);
		filler = IfFieldUtil.getAN(b, 1639, 100);
	}

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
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

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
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

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("PostP01ReqMsg[");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
