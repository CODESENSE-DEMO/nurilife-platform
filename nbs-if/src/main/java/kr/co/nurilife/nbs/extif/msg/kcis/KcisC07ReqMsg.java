package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC07ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 사고정보 조회 요청 전문 (전문코드 C0700, 본문 835 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2021.10.23     권혁진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  사고일                  N      8     14
 *   4  사고장소                 AN    60     22
 *   5  이메일                  AN    60     82
 *   6  고객명                  AN    40    142
 *   7  휴대폰번호                AN    15    182
 *   8  생년월일                 N      8    197
 *   9  상세주소                 AN   100    205
 *  10  청구금액                 N     13    305
 *  11  지급일                  N      8    318
 *  12  부지급사유                AN     3    326
 *  13  지급금액                 N     13    329
 *  14  우편번호                 AN     6    342
 *  15  청구번호                 AN    20    348
 *  16  주민등록번호               AN    13    368
 *  17  성별                   AN     1    381
 *  18  청구일                  N      8    382
 *  19  기본주소                 AN   100    390
 *  20  고객등급                 AN     2    490
 *  21  연계정보(CI)             AN    88    492
 *  22  청구유형                 AN     2    580
 *  23  직업코드                 AN     6    582
 *  24  외국인여부                AN     1    588
 *  25  전화번호                 AN    15    589
 *  26  조사여부                 AN     1    604
 *  27  사고내용                 AN   200    605
 *  28  예비                   AN    30    805
 * </pre>
 */
public class KcisC07ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0700";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 835;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putN(b, 14, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 22, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 82, 60, email); // 이메일
		IfFieldUtil.putAN(b, 142, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 182, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 197, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 205, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 305, 13, claimAmt); // 청구금액
		IfFieldUtil.putN(b, 318, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 326, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 329, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 342, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 348, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 368, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 381, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 382, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 390, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 490, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 492, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 580, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 582, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 588, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 589, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 604, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 605, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 805, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		accidentDt = IfFieldUtil.getN(b, 14, 8);
		accidentPlace = IfFieldUtil.getAN(b, 22, 60);
		email = IfFieldUtil.getAN(b, 82, 60);
		custNm = IfFieldUtil.getAN(b, 142, 40);
		mobileNo = IfFieldUtil.getAN(b, 182, 15);
		birthDt = IfFieldUtil.getN(b, 197, 8);
		addr2 = IfFieldUtil.getAN(b, 205, 100);
		claimAmt = IfFieldUtil.getN(b, 305, 13);
		payDt = IfFieldUtil.getN(b, 318, 8);
		denyReasonCd = IfFieldUtil.getAN(b, 326, 3);
		payAmt = IfFieldUtil.getN(b, 329, 13);
		zipCd = IfFieldUtil.getAN(b, 342, 6);
		claimNo = IfFieldUtil.getAN(b, 348, 20);
		juminNo = IfFieldUtil.getAN(b, 368, 13);
		sexCd = IfFieldUtil.getAN(b, 381, 1);
		claimDt = IfFieldUtil.getN(b, 382, 8);
		addr1 = IfFieldUtil.getAN(b, 390, 100);
		custGradeCd = IfFieldUtil.getAN(b, 490, 2);
		ciNo = IfFieldUtil.getAN(b, 492, 88);
		claimTypeCd = IfFieldUtil.getAN(b, 580, 2);
		jobCd = IfFieldUtil.getAN(b, 582, 6);
		foreignYn = IfFieldUtil.getAN(b, 588, 1);
		telNo = IfFieldUtil.getAN(b, 589, 15);
		investYn = IfFieldUtil.getAN(b, 604, 1);
		accidentCn = IfFieldUtil.getAN(b, 605, 200);
		filler = IfFieldUtil.getAN(b, 805, 30);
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

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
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

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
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

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC07ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
