package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN04ResMsg.java
 * @Description : [NTS 국세청] 보험금 기타소득 지급명세 응답 전문 (전문코드 N0410, 본문 448 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.02.02     한승우        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  외국인여부                AN     1    104
 *   4  성별                   AN     1    105
 *   5  고객등급                 AN     2    106
 *   6  전화번호                 AN    15    108
 *   7  주민등록번호               AN    13    123
 *   8  휴대폰번호                AN    15    136
 *   9  청구번호                 AN    20    151
 *  10  부지급사유                AN     3    171
 *  11  생년월일                 N      8    174
 *  12  지급월                  N      2    182
 *  13  청구일                  N      8    184
 *  14  이메일                  AN    60    192
 *  15  지급금액                 N     13    252
 *  16  직업코드                 AN     6    265
 *  17  소득금액                 N     13    271
 *  18  공제대상금액               N     13    284
 *  19  지급일                  N      8    297
 *  20  납입보험료                N     13    305
 *  21  기본주소                 AN   100    318
 *  22  예비                   AN    30    418
 * </pre>
 */
public class NtsN04ResMsg extends IfMsgBase {

	public static final String MSG_CD = "N0410";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 448;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 지급월 (N 2) */
	private String payMonth = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 소득금액 (N 13) */
	private String incomeAmt = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 납입보험료 (N 13) */
	private String paidAmt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 105, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 106, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 108, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 123, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 136, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 151, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 171, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 174, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 182, 2, payMonth); // 지급월
		IfFieldUtil.putN(b, 184, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 192, 60, email); // 이메일
		IfFieldUtil.putN(b, 252, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 265, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 271, 13, incomeAmt); // 소득금액
		IfFieldUtil.putN(b, 284, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putN(b, 297, 8, payDt); // 지급일
		IfFieldUtil.putN(b, 305, 13, paidAmt); // 납입보험료
		IfFieldUtil.putAN(b, 318, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 418, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		foreignYn = IfFieldUtil.getAN(b, 104, 1);
		sexCd = IfFieldUtil.getAN(b, 105, 1);
		custGradeCd = IfFieldUtil.getAN(b, 106, 2);
		telNo = IfFieldUtil.getAN(b, 108, 15);
		juminNo = IfFieldUtil.getAN(b, 123, 13);
		mobileNo = IfFieldUtil.getAN(b, 136, 15);
		claimNo = IfFieldUtil.getAN(b, 151, 20);
		denyReasonCd = IfFieldUtil.getAN(b, 171, 3);
		birthDt = IfFieldUtil.getN(b, 174, 8);
		payMonth = IfFieldUtil.getN(b, 182, 2);
		claimDt = IfFieldUtil.getN(b, 184, 8);
		email = IfFieldUtil.getAN(b, 192, 60);
		payAmt = IfFieldUtil.getN(b, 252, 13);
		jobCd = IfFieldUtil.getAN(b, 265, 6);
		incomeAmt = IfFieldUtil.getN(b, 271, 13);
		deductAmt = IfFieldUtil.getN(b, 284, 13);
		payDt = IfFieldUtil.getN(b, 297, 8);
		paidAmt = IfFieldUtil.getN(b, 305, 13);
		addr1 = IfFieldUtil.getAN(b, 318, 100);
		filler = IfFieldUtil.getAN(b, 418, 30);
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

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getPayMonth() {
		return payMonth;
	}

	public void setPayMonth(String payMonth) {
		this.payMonth = payMonth;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getIncomeAmt() {
		return incomeAmt;
	}

	public void setIncomeAmt(String incomeAmt) {
		this.incomeAmt = incomeAmt;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN04ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("payMonth=").append(payMonth).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("incomeAmt=").append(incomeAmt).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("paidAmt=").append(paidAmt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
