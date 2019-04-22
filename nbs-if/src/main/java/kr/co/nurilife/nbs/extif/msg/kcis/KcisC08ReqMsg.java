package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC08ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 실손 중복가입 조회 요청 전문 (전문코드 C0800, 본문 828 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2019.04.19     신미경        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  계약자명                 AN    40      0
 *   2  직업코드                 AN     6     40
 *   3  피보험자주민번호             AN    13     46
 *   4  주민등록번호               AN    13     59
 *   5  상품명                  AN    60     72
 *   6  상세주소                 AN   100    132
 *   7  피보험자명                AN    40    232
 *   8  대표특약코드               AN    10    272
 *   9  납입기간                 N      3    282
 *  10  기본주소                 AN   100    285
 *  11  가입금액                 N     15    385
 *  12  상품코드                 AN    10    400
 *  13  보험기간                 N      3    410
 *  14  계약자주민번호              AN    13    413
 *  15  해지사유                 AN     2    426
 *  16  고객명                  AN    40    428
 *  17  휴대폰번호                AN    15    468
 *  18  우편번호                 AN     6    483
 *  19  보험료                  N     13    489
 *  20  전화번호                 AN    15    502
 *  21  특약수                  N      3    517
 *  22  수익자명                 AN    40    520
 *  23  상품분류                 AN     2    560
 *  24  증권번호                 AN    20    562
 *  25  연계정보(CI)             AN    88    582
 *  26  고객등급                 AN     2    670
 *  27  성별                   AN     1    672
 *  28  계약일                  N      8    673
 *  29  생년월일                 N      8    681
 *  30  납입주기                 AN     2    689
 *  31  해지일                  N      8    691
 *  32  계약상태                 AN     2    699
 *  33  만기일                  N      8    701
 *  34  외국인여부                AN     1    709
 *  35  이메일                  AN    60    710
 *  36  실효일                  N      8    770
 *  37  예비                   AN    50    778
 * </pre>
 */
public class KcisC08ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0800";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 828;

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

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
		IfFieldUtil.putAN(b, 0, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 40, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 46, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 59, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 72, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 132, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 232, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 272, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 282, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 285, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 385, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 400, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 410, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 413, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 426, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 428, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 468, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 483, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 489, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 502, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 517, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 520, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 560, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 562, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 582, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 670, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 672, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 673, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 681, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 689, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 691, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 699, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 701, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 709, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 710, 60, email); // 이메일
		IfFieldUtil.putN(b, 770, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 778, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		contractorNm = IfFieldUtil.getAN(b, 0, 40);
		jobCd = IfFieldUtil.getAN(b, 40, 6);
		insuredJuminNo = IfFieldUtil.getAN(b, 46, 13);
		juminNo = IfFieldUtil.getAN(b, 59, 13);
		prodNm = IfFieldUtil.getAN(b, 72, 60);
		addr2 = IfFieldUtil.getAN(b, 132, 100);
		insuredNm = IfFieldUtil.getAN(b, 232, 40);
		mainRiderCd = IfFieldUtil.getAN(b, 272, 10);
		payTermYy = IfFieldUtil.getN(b, 282, 3);
		addr1 = IfFieldUtil.getAN(b, 285, 100);
		sumAssured = IfFieldUtil.getN(b, 385, 15);
		prodCd = IfFieldUtil.getAN(b, 400, 10);
		insTermYy = IfFieldUtil.getN(b, 410, 3);
		contractorJuminNo = IfFieldUtil.getAN(b, 413, 13);
		cancelReasonCd = IfFieldUtil.getAN(b, 426, 2);
		custNm = IfFieldUtil.getAN(b, 428, 40);
		mobileNo = IfFieldUtil.getAN(b, 468, 15);
		zipCd = IfFieldUtil.getAN(b, 483, 6);
		premium = IfFieldUtil.getN(b, 489, 13);
		telNo = IfFieldUtil.getAN(b, 502, 15);
		riderCnt = IfFieldUtil.getN(b, 517, 3);
		benefNm = IfFieldUtil.getAN(b, 520, 40);
		prodTypeCd = IfFieldUtil.getAN(b, 560, 2);
		contNo = IfFieldUtil.getAN(b, 562, 20);
		ciNo = IfFieldUtil.getAN(b, 582, 88);
		custGradeCd = IfFieldUtil.getAN(b, 670, 2);
		sexCd = IfFieldUtil.getAN(b, 672, 1);
		contDt = IfFieldUtil.getN(b, 673, 8);
		birthDt = IfFieldUtil.getN(b, 681, 8);
		payCycleCd = IfFieldUtil.getAN(b, 689, 2);
		cancelDt = IfFieldUtil.getN(b, 691, 8);
		contStatCd = IfFieldUtil.getAN(b, 699, 2);
		expDt = IfFieldUtil.getN(b, 701, 8);
		foreignYn = IfFieldUtil.getAN(b, 709, 1);
		email = IfFieldUtil.getAN(b, 710, 60);
		lapseDt = IfFieldUtil.getN(b, 770, 8);
		filler = IfFieldUtil.getAN(b, 778, 50);
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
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

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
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

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC08ReqMsg[");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
