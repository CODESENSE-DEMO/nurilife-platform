package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC04ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 조회 요청 전문 (전문코드 C0400, 본문 842 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.10.28     장혜린        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  생년월일                 N      8     14
 *   4  상세주소                 AN   100     22
 *   5  보험기간                 N      3    122
 *   6  대표특약코드               AN    10    125
 *   7  기본주소                 AN   100    135
 *   8  계약일                  N      8    235
 *   9  해지일                  N      8    243
 *  10  납입주기                 AN     2    251
 *  11  외국인여부                AN     1    253
 *  12  상품코드                 AN    10    254
 *  13  휴대폰번호                AN    15    264
 *  14  해지사유                 AN     2    279
 *  15  계약상태                 AN     2    281
 *  16  특약수                  N      3    283
 *  17  피보험자주민번호             AN    13    286
 *  18  증권번호                 AN    20    299
 *  19  납입기간                 N      3    319
 *  20  상품명                  AN    60    322
 *  21  실효일                  N      8    382
 *  22  주민등록번호               AN    13    390
 *  23  직업코드                 AN     6    403
 *  24  고객등급                 AN     2    409
 *  25  수익자명                 AN    40    411
 *  26  이메일                  AN    60    451
 *  27  계약자주민번호              AN    13    511
 *  28  성별                   AN     1    524
 *  29  전화번호                 AN    15    525
 *  30  우편번호                 AN     6    540
 *  31  만기일                  N      8    546
 *  32  연계정보(CI)             AN    88    554
 *  33  고객명                  AN    40    642
 *  34  상품분류                 AN     2    682
 *  35  보험료                  N     13    684
 *  36  계약자명                 AN    40    697
 *  37  가입금액                 N     15    737
 *  38  피보험자명                AN    40    752
 *  39  예비                   AN    50    792
 * </pre>
 */
public class KcisC04ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0400";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 842;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putN(b, 14, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 22, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 122, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 125, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 135, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 235, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 243, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 251, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 253, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 254, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 264, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 279, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 281, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 283, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 286, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 299, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 319, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 322, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 382, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 390, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 403, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 409, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 411, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 451, 60, email); // 이메일
		IfFieldUtil.putAN(b, 511, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 524, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 525, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 540, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 546, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 554, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 642, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 682, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 684, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 697, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 737, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 752, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 792, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		birthDt = IfFieldUtil.getN(b, 14, 8);
		addr2 = IfFieldUtil.getAN(b, 22, 100);
		insTermYy = IfFieldUtil.getN(b, 122, 3);
		mainRiderCd = IfFieldUtil.getAN(b, 125, 10);
		addr1 = IfFieldUtil.getAN(b, 135, 100);
		contDt = IfFieldUtil.getN(b, 235, 8);
		cancelDt = IfFieldUtil.getN(b, 243, 8);
		payCycleCd = IfFieldUtil.getAN(b, 251, 2);
		foreignYn = IfFieldUtil.getAN(b, 253, 1);
		prodCd = IfFieldUtil.getAN(b, 254, 10);
		mobileNo = IfFieldUtil.getAN(b, 264, 15);
		cancelReasonCd = IfFieldUtil.getAN(b, 279, 2);
		contStatCd = IfFieldUtil.getAN(b, 281, 2);
		riderCnt = IfFieldUtil.getN(b, 283, 3);
		insuredJuminNo = IfFieldUtil.getAN(b, 286, 13);
		contNo = IfFieldUtil.getAN(b, 299, 20);
		payTermYy = IfFieldUtil.getN(b, 319, 3);
		prodNm = IfFieldUtil.getAN(b, 322, 60);
		lapseDt = IfFieldUtil.getN(b, 382, 8);
		juminNo = IfFieldUtil.getAN(b, 390, 13);
		jobCd = IfFieldUtil.getAN(b, 403, 6);
		custGradeCd = IfFieldUtil.getAN(b, 409, 2);
		benefNm = IfFieldUtil.getAN(b, 411, 40);
		email = IfFieldUtil.getAN(b, 451, 60);
		contractorJuminNo = IfFieldUtil.getAN(b, 511, 13);
		sexCd = IfFieldUtil.getAN(b, 524, 1);
		telNo = IfFieldUtil.getAN(b, 525, 15);
		zipCd = IfFieldUtil.getAN(b, 540, 6);
		expDt = IfFieldUtil.getN(b, 546, 8);
		ciNo = IfFieldUtil.getAN(b, 554, 88);
		custNm = IfFieldUtil.getAN(b, 642, 40);
		prodTypeCd = IfFieldUtil.getAN(b, 682, 2);
		premium = IfFieldUtil.getN(b, 684, 13);
		contractorNm = IfFieldUtil.getAN(b, 697, 40);
		sumAssured = IfFieldUtil.getN(b, 737, 15);
		insuredNm = IfFieldUtil.getAN(b, 752, 40);
		filler = IfFieldUtil.getAN(b, 792, 50);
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

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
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

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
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

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC04ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
