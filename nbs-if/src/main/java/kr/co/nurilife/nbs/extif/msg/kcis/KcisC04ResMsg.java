package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC04ResMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 조회 응답 전문 (전문코드 C0410, 본문 908 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.05.16     오지은        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  실효일                  N      8    104
 *   4  전화번호                 AN    15    112
 *   5  우편번호                 AN     6    127
 *   6  주민등록번호               AN    13    133
 *   7  계약상태                 AN     2    146
 *   8  피보험자주민번호             AN    13    148
 *   9  기본주소                 AN   100    161
 *  10  피보험자명                AN    40    261
 *  11  고객명                  AN    40    301
 *  12  이메일                  AN    60    341
 *  13  증권번호                 AN    20    401
 *  14  연계정보(CI)             AN    88    421
 *  15  상품분류                 AN     2    509
 *  16  고객등급                 AN     2    511
 *  17  해지일                  N      8    513
 *  18  납입기간                 N      3    521
 *  19  계약일                  N      8    524
 *  20  상세주소                 AN   100    532
 *  21  생년월일                 N      8    632
 *  22  상품코드                 AN    10    640
 *  23  상품명                  AN    60    650
 *  24  해지사유                 AN     2    710
 *  25  직업코드                 AN     6    712
 *  26  특약수                  N      3    718
 *  27  휴대폰번호                AN    15    721
 *  28  가입금액                 N     15    736
 *  29  대표특약코드               AN    10    751
 *  30  보험기간                 N      3    761
 *  31  수익자명                 AN    40    764
 *  32  성별                   AN     1    804
 *  33  보험료                  N     13    805
 *  34  계약자명                 AN    40    818
 *  35  예비                   AN    50    858
 * </pre>
 */
public class KcisC04ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0410";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 908;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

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
		IfFieldUtil.putN(b, 104, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 112, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 127, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 133, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 146, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 148, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 161, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 261, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 301, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 341, 60, email); // 이메일
		IfFieldUtil.putAN(b, 401, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 421, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 509, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 511, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 513, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 521, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 524, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 532, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 632, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 640, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 650, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 710, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 712, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 718, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 721, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 736, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 751, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 761, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 764, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 804, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 805, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 818, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 858, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		lapseDt = IfFieldUtil.getN(b, 104, 8);
		telNo = IfFieldUtil.getAN(b, 112, 15);
		zipCd = IfFieldUtil.getAN(b, 127, 6);
		juminNo = IfFieldUtil.getAN(b, 133, 13);
		contStatCd = IfFieldUtil.getAN(b, 146, 2);
		insuredJuminNo = IfFieldUtil.getAN(b, 148, 13);
		addr1 = IfFieldUtil.getAN(b, 161, 100);
		insuredNm = IfFieldUtil.getAN(b, 261, 40);
		custNm = IfFieldUtil.getAN(b, 301, 40);
		email = IfFieldUtil.getAN(b, 341, 60);
		contNo = IfFieldUtil.getAN(b, 401, 20);
		ciNo = IfFieldUtil.getAN(b, 421, 88);
		prodTypeCd = IfFieldUtil.getAN(b, 509, 2);
		custGradeCd = IfFieldUtil.getAN(b, 511, 2);
		cancelDt = IfFieldUtil.getN(b, 513, 8);
		payTermYy = IfFieldUtil.getN(b, 521, 3);
		contDt = IfFieldUtil.getN(b, 524, 8);
		addr2 = IfFieldUtil.getAN(b, 532, 100);
		birthDt = IfFieldUtil.getN(b, 632, 8);
		prodCd = IfFieldUtil.getAN(b, 640, 10);
		prodNm = IfFieldUtil.getAN(b, 650, 60);
		cancelReasonCd = IfFieldUtil.getAN(b, 710, 2);
		jobCd = IfFieldUtil.getAN(b, 712, 6);
		riderCnt = IfFieldUtil.getN(b, 718, 3);
		mobileNo = IfFieldUtil.getAN(b, 721, 15);
		sumAssured = IfFieldUtil.getN(b, 736, 15);
		mainRiderCd = IfFieldUtil.getAN(b, 751, 10);
		insTermYy = IfFieldUtil.getN(b, 761, 3);
		benefNm = IfFieldUtil.getAN(b, 764, 40);
		sexCd = IfFieldUtil.getAN(b, 804, 1);
		premium = IfFieldUtil.getN(b, 805, 13);
		contractorNm = IfFieldUtil.getAN(b, 818, 40);
		filler = IfFieldUtil.getAN(b, 858, 50);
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

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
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

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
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

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC04ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
