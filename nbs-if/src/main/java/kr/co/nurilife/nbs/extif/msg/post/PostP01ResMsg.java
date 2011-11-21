package kr.co.nurilife.nbs.extif.msg.post;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : PostP01ResMsg.java
 * @Description : [POST 우정사업본부] 등기우편 발송 의뢰 응답 전문 (전문코드 P0110, 본문 1793 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.11.23     강민호        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  제목                   AN    60    104
 *   4  성별                   AN     1    164
 *   5  외국인여부                AN     1    165
 *   6  고객등급                 AN     2    166
 *   7  배달상태                 AN     2    168
 *   8  상세주소                 AN   100    170
 *   9  기본주소                 AN   100    270
 *  10  전화번호                 AN    15    370
 *  11  내용                   AN  1000    385
 *  12  고객명                  AN    40   1385
 *  13  수신자명                 AN    40   1425
 *  14  문서유형                 AN     3   1465
 *  15  템플릿코드                AN    20   1468
 *  16  휴대폰번호                AN    15   1488
 *  17  생년월일                 N      8   1503
 *  18  주민등록번호               AN    13   1511
 *  19  직업코드                 AN     6   1524
 *  20  발송일시                 N     14   1530
 *  21  회신번호                 AN    15   1544
 *  22  반송사유                 AN     2   1559
 *  23  등기번호                 AN    13   1561
 *  24  연계정보(CI)             AN    88   1574
 *  25  수신휴대폰                AN    15   1662
 *  26  우편번호                 AN     6   1677
 *  27  이메일                  AN    60   1683
 *  28  예비                   AN    50   1743
 * </pre>
 */
public class PostP01ResMsg extends IfMsgBase {

	public static final String MSG_CD = "P0110";
	public static final String INST_CD = "550";
	public static final int BODY_LEN = 1793;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 제목 (AN 60) */
	private String msgTitle = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 배달상태 (AN 2) */
	private String deliveryStatCd = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 내용 (AN 1000) */
	private String msgBody = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 수신자명 (AN 40) */
	private String recvNm = "";

	/** 문서유형 (AN 3) */
	private String docTypeCd = "";

	/** 템플릿코드 (AN 20) */
	private String templateCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 발송일시 (N 14) */
	private String sendDt = "";

	/** 회신번호 (AN 15) */
	private String callbackNo = "";

	/** 반송사유 (AN 2) */
	private String returnReasonCd = "";

	/** 등기번호 (AN 13) */
	private String registNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 수신휴대폰 (AN 15) */
	private String recvMobileNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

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
		IfFieldUtil.putAN(b, 104, 60, msgTitle); // 제목
		IfFieldUtil.putAN(b, 164, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 165, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 166, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 168, 2, deliveryStatCd); // 배달상태
		IfFieldUtil.putAN(b, 170, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 270, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 370, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 385, 1000, msgBody); // 내용
		IfFieldUtil.putAN(b, 1385, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 1425, 40, recvNm); // 수신자명
		IfFieldUtil.putAN(b, 1465, 3, docTypeCd); // 문서유형
		IfFieldUtil.putAN(b, 1468, 20, templateCd); // 템플릿코드
		IfFieldUtil.putAN(b, 1488, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 1503, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 1511, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 1524, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 1530, 14, sendDt); // 발송일시
		IfFieldUtil.putAN(b, 1544, 15, callbackNo); // 회신번호
		IfFieldUtil.putAN(b, 1559, 2, returnReasonCd); // 반송사유
		IfFieldUtil.putAN(b, 1561, 13, registNo); // 등기번호
		IfFieldUtil.putAN(b, 1574, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 1662, 15, recvMobileNo); // 수신휴대폰
		IfFieldUtil.putAN(b, 1677, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 1683, 60, email); // 이메일
		IfFieldUtil.putAN(b, 1743, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		msgTitle = IfFieldUtil.getAN(b, 104, 60);
		sexCd = IfFieldUtil.getAN(b, 164, 1);
		foreignYn = IfFieldUtil.getAN(b, 165, 1);
		custGradeCd = IfFieldUtil.getAN(b, 166, 2);
		deliveryStatCd = IfFieldUtil.getAN(b, 168, 2);
		addr2 = IfFieldUtil.getAN(b, 170, 100);
		addr1 = IfFieldUtil.getAN(b, 270, 100);
		telNo = IfFieldUtil.getAN(b, 370, 15);
		msgBody = IfFieldUtil.getAN(b, 385, 1000);
		custNm = IfFieldUtil.getAN(b, 1385, 40);
		recvNm = IfFieldUtil.getAN(b, 1425, 40);
		docTypeCd = IfFieldUtil.getAN(b, 1465, 3);
		templateCd = IfFieldUtil.getAN(b, 1468, 20);
		mobileNo = IfFieldUtil.getAN(b, 1488, 15);
		birthDt = IfFieldUtil.getN(b, 1503, 8);
		juminNo = IfFieldUtil.getAN(b, 1511, 13);
		jobCd = IfFieldUtil.getAN(b, 1524, 6);
		sendDt = IfFieldUtil.getN(b, 1530, 14);
		callbackNo = IfFieldUtil.getAN(b, 1544, 15);
		returnReasonCd = IfFieldUtil.getAN(b, 1559, 2);
		registNo = IfFieldUtil.getAN(b, 1561, 13);
		ciNo = IfFieldUtil.getAN(b, 1574, 88);
		recvMobileNo = IfFieldUtil.getAN(b, 1662, 15);
		zipCd = IfFieldUtil.getAN(b, 1677, 6);
		email = IfFieldUtil.getAN(b, 1683, 60);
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

	public String getMsgTitle() {
		return msgTitle;
	}

	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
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

	public String getDeliveryStatCd() {
		return deliveryStatCd;
	}

	public void setDeliveryStatCd(String deliveryStatCd) {
		this.deliveryStatCd = deliveryStatCd;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getMsgBody() {
		return msgBody;
	}

	public void setMsgBody(String msgBody) {
		this.msgBody = msgBody;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getTemplateCd() {
		return templateCd;
	}

	public void setTemplateCd(String templateCd) {
		this.templateCd = templateCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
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

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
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

	public String getReturnReasonCd() {
		return returnReasonCd;
	}

	public void setReturnReasonCd(String returnReasonCd) {
		this.returnReasonCd = returnReasonCd;
	}

	public String getRegistNo() {
		return registNo;
	}

	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getRecvMobileNo() {
		return recvMobileNo;
	}

	public void setRecvMobileNo(String recvMobileNo) {
		this.recvMobileNo = recvMobileNo;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("PostP01ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("msgTitle=").append(msgTitle).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("deliveryStatCd=").append(deliveryStatCd).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("msgBody=").append(msgBody).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("recvNm=").append(recvNm).append(", ");
		sb.append("docTypeCd=").append(docTypeCd).append(", ");
		sb.append("templateCd=").append(templateCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("sendDt=").append(sendDt).append(", ");
		sb.append("callbackNo=").append(callbackNo).append(", ");
		sb.append("returnReasonCd=").append(returnReasonCd).append(", ");
		sb.append("registNo=").append(registNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("recvMobileNo=").append(recvMobileNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
