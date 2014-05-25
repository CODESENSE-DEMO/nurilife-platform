package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC02ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 변경 요청 전문 (전문코드 C0200, 본문 828 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.05.12     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  상세주소                 AN   100      0
 *   2  납입주기                 AN     2    100
 *   3  만기일                  N      8    102
 *   4  피보험자주민번호             AN    13    110
 *   5  상품코드                 AN    10    123
 *   6  연계정보(CI)             AN    88    133
 *   7  상품분류                 AN     2    221
 *   8  계약상태                 AN     2    223
 *   9  계약자주민번호              AN    13    225
 *  10  생년월일                 N      8    238
 *  11  기본주소                 AN   100    246
 *  12  이메일                  AN    60    346
 *  13  증권번호                 AN    20    406
 *  14  외국인여부                AN     1    426
 *  15  해지사유                 AN     2    427
 *  16  전화번호                 AN    15    429
 *  17  주민등록번호               AN    13    444
 *  18  해지일                  N      8    457
 *  19  가입금액                 N     15    465
 *  20  납입기간                 N      3    480
 *  21  보험료                  N     13    483
 *  22  고객명                  AN    40    496
 *  23  성별                   AN     1    536
 *  24  직업코드                 AN     6    537
 *  25  우편번호                 AN     6    543
 *  26  대표특약코드               AN    10    549
 *  27  휴대폰번호                AN    15    559
 *  28  피보험자명                AN    40    574
 *  29  보험기간                 N      3    614
 *  30  특약수                  N      3    617
 *  31  계약자명                 AN    40    620
 *  32  실효일                  N      8    660
 *  33  계약일                  N      8    668
 *  34  수익자명                 AN    40    676
 *  35  고객등급                 AN     2    716
 *  36  상품명                  AN    60    718
 *  37  예비                   AN    50    778
 * </pre>
 */
public class KcisC02ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0200";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 828;

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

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
		IfFieldUtil.putAN(b, 0, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 100, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 102, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 110, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 123, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 133, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 221, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 223, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 225, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 238, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 246, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 346, 60, email); // 이메일
		IfFieldUtil.putAN(b, 406, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 426, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 427, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 429, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 444, 13, juminNo); // 주민등록번호
		IfFieldUtil.putN(b, 457, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 465, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 480, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 483, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 496, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 536, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 537, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 543, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 549, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 559, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 574, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 614, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 617, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 620, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 660, 8, lapseDt); // 실효일
		IfFieldUtil.putN(b, 668, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 676, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 716, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 718, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 778, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		addr2 = IfFieldUtil.getAN(b, 0, 100);
		payCycleCd = IfFieldUtil.getAN(b, 100, 2);
		expDt = IfFieldUtil.getN(b, 102, 8);
		insuredJuminNo = IfFieldUtil.getAN(b, 110, 13);
		prodCd = IfFieldUtil.getAN(b, 123, 10);
		ciNo = IfFieldUtil.getAN(b, 133, 88);
		prodTypeCd = IfFieldUtil.getAN(b, 221, 2);
		contStatCd = IfFieldUtil.getAN(b, 223, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 225, 13);
		birthDt = IfFieldUtil.getN(b, 238, 8);
		addr1 = IfFieldUtil.getAN(b, 246, 100);
		email = IfFieldUtil.getAN(b, 346, 60);
		contNo = IfFieldUtil.getAN(b, 406, 20);
		foreignYn = IfFieldUtil.getAN(b, 426, 1);
		cancelReasonCd = IfFieldUtil.getAN(b, 427, 2);
		telNo = IfFieldUtil.getAN(b, 429, 15);
		juminNo = IfFieldUtil.getAN(b, 444, 13);
		cancelDt = IfFieldUtil.getN(b, 457, 8);
		sumAssured = IfFieldUtil.getN(b, 465, 15);
		payTermYy = IfFieldUtil.getN(b, 480, 3);
		premium = IfFieldUtil.getN(b, 483, 13);
		custNm = IfFieldUtil.getAN(b, 496, 40);
		sexCd = IfFieldUtil.getAN(b, 536, 1);
		jobCd = IfFieldUtil.getAN(b, 537, 6);
		zipCd = IfFieldUtil.getAN(b, 543, 6);
		mainRiderCd = IfFieldUtil.getAN(b, 549, 10);
		mobileNo = IfFieldUtil.getAN(b, 559, 15);
		insuredNm = IfFieldUtil.getAN(b, 574, 40);
		insTermYy = IfFieldUtil.getN(b, 614, 3);
		riderCnt = IfFieldUtil.getN(b, 617, 3);
		contractorNm = IfFieldUtil.getAN(b, 620, 40);
		lapseDt = IfFieldUtil.getN(b, 660, 8);
		contDt = IfFieldUtil.getN(b, 668, 8);
		benefNm = IfFieldUtil.getAN(b, 676, 40);
		custGradeCd = IfFieldUtil.getAN(b, 716, 2);
		prodNm = IfFieldUtil.getAN(b, 718, 60);
		filler = IfFieldUtil.getAN(b, 778, 50);
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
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

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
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

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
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

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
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

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC02ReqMsg[");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
