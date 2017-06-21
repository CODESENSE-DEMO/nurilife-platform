package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC07ResMsg.java
 * @Description : [KCIS 한국신용정보원] 사고정보 조회 응답 전문 (전문코드 C0710, 본문 925 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.06.03     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  청구일                  N      8    104
 *   4  조사여부                 AN     1    112
 *   5  사고장소                 AN    60    113
 *   6  청구유형                 AN     2    173
 *   7  우편번호                 AN     6    175
 *   8  사고일                  N      8    181
 *   9  성별                   AN     1    189
 *  10  생년월일                 N      8    190
 *  11  주민등록번호               AN    13    198
 *  12  사고내용                 AN   200    211
 *  13  고객등급                 AN     2    411
 *  14  연계정보(CI)             AN    88    413
 *  15  청구번호                 AN    20    501
 *  16  외국인여부                AN     1    521
 *  17  고객명                  AN    40    522
 *  18  이메일                  AN    60    562
 *  19  휴대폰번호                AN    15    622
 *  20  부지급사유                AN     3    637
 *  21  지급일                  N      8    640
 *  22  전화번호                 AN    15    648
 *  23  청구금액                 N     13    663
 *  24  기본주소                 AN   100    676
 *  25  상세주소                 AN   100    776
 *  26  지급금액                 N     13    876
 *  27  직업코드                 AN     6    889
 *  28  예비                   AN    30    895
 * </pre>
 */
public class KcisC07ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0710";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 925;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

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
		IfFieldUtil.putN(b, 104, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 112, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 113, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 173, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 175, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 181, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 189, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 190, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 198, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 211, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 411, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 413, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 501, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 521, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 522, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 562, 60, email); // 이메일
		IfFieldUtil.putAN(b, 622, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 637, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 640, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 648, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 663, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 676, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 776, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 876, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 889, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 895, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		claimDt = IfFieldUtil.getN(b, 104, 8);
		investYn = IfFieldUtil.getAN(b, 112, 1);
		accidentPlace = IfFieldUtil.getAN(b, 113, 60);
		claimTypeCd = IfFieldUtil.getAN(b, 173, 2);
		zipCd = IfFieldUtil.getAN(b, 175, 6);
		accidentDt = IfFieldUtil.getN(b, 181, 8);
		sexCd = IfFieldUtil.getAN(b, 189, 1);
		birthDt = IfFieldUtil.getN(b, 190, 8);
		juminNo = IfFieldUtil.getAN(b, 198, 13);
		accidentCn = IfFieldUtil.getAN(b, 211, 200);
		custGradeCd = IfFieldUtil.getAN(b, 411, 2);
		ciNo = IfFieldUtil.getAN(b, 413, 88);
		claimNo = IfFieldUtil.getAN(b, 501, 20);
		foreignYn = IfFieldUtil.getAN(b, 521, 1);
		custNm = IfFieldUtil.getAN(b, 522, 40);
		email = IfFieldUtil.getAN(b, 562, 60);
		mobileNo = IfFieldUtil.getAN(b, 622, 15);
		denyReasonCd = IfFieldUtil.getAN(b, 637, 3);
		payDt = IfFieldUtil.getN(b, 640, 8);
		telNo = IfFieldUtil.getAN(b, 648, 15);
		claimAmt = IfFieldUtil.getN(b, 663, 13);
		addr1 = IfFieldUtil.getAN(b, 676, 100);
		addr2 = IfFieldUtil.getAN(b, 776, 100);
		payAmt = IfFieldUtil.getN(b, 876, 13);
		jobCd = IfFieldUtil.getAN(b, 889, 6);
		filler = IfFieldUtil.getAN(b, 895, 30);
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

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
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

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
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

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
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

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC07ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
