package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC05ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 다수계약 조회 요청 전문 (전문코드 C0500, 본문 566 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.02.14     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  보험료                  N     13     14
 *   4  수익자명                 AN    40     27
 *   5  상품명                  AN    60     67
 *   6  성별                   AN     1    127
 *   7  휴대폰번호                AN    15    128
 *   8  계약일                  N      8    143
 *   9  납입주기                 AN     2    151
 *  10  전화번호                 AN    15    153
 *  11  특약수                  N      3    168
 *  12  가입금액                 N     15    171
 *  13  피보험자주민번호             AN    13    186
 *  14  외국인여부                AN     1    199
 *  15  상품분류                 AN     2    200
 *  16  대표특약코드               AN    10    202
 *  17  증권번호                 AN    20    212
 *  18  우편번호                 AN     6    232
 *  19  이메일                  AN    60    238
 *  20  만기일                  N      8    298
 *  21  직업코드                 AN     6    306
 *  22  피보험자명                AN    40    312
 *  23  실효일                  N      8    352
 *  24  상품코드                 AN    10    360
 *  25  계약자명                 AN    40    370
 *  26  해지일                  N      8    410
 *  27  납입기간                 N      3    418
 *  28  기본주소                 AN   100    421
 *  29  주민등록번호               AN    13    521
 *  30  계약상태                 AN     2    534
 *  31  예비                   AN    30    536
 * </pre>
 */
public class KcisC05ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0500";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 566;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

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
		IfFieldUtil.putN(b, 14, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 27, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 67, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 127, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 128, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 143, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 151, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 153, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 168, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 171, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 186, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 199, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 200, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 202, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 212, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 232, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 238, 60, email); // 이메일
		IfFieldUtil.putN(b, 298, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 306, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 312, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 352, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 360, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 370, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 410, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 418, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 421, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 521, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 534, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 536, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		premium = IfFieldUtil.getN(b, 14, 13);
		benefNm = IfFieldUtil.getAN(b, 27, 40);
		prodNm = IfFieldUtil.getAN(b, 67, 60);
		sexCd = IfFieldUtil.getAN(b, 127, 1);
		mobileNo = IfFieldUtil.getAN(b, 128, 15);
		contDt = IfFieldUtil.getN(b, 143, 8);
		payCycleCd = IfFieldUtil.getAN(b, 151, 2);
		telNo = IfFieldUtil.getAN(b, 153, 15);
		riderCnt = IfFieldUtil.getN(b, 168, 3);
		sumAssured = IfFieldUtil.getN(b, 171, 15);
		insuredJuminNo = IfFieldUtil.getAN(b, 186, 13);
		foreignYn = IfFieldUtil.getAN(b, 199, 1);
		prodTypeCd = IfFieldUtil.getAN(b, 200, 2);
		mainRiderCd = IfFieldUtil.getAN(b, 202, 10);
		contNo = IfFieldUtil.getAN(b, 212, 20);
		zipCd = IfFieldUtil.getAN(b, 232, 6);
		email = IfFieldUtil.getAN(b, 238, 60);
		expDt = IfFieldUtil.getN(b, 298, 8);
		jobCd = IfFieldUtil.getAN(b, 306, 6);
		insuredNm = IfFieldUtil.getAN(b, 312, 40);
		lapseDt = IfFieldUtil.getN(b, 352, 8);
		prodCd = IfFieldUtil.getAN(b, 360, 10);
		contractorNm = IfFieldUtil.getAN(b, 370, 40);
		cancelDt = IfFieldUtil.getN(b, 410, 8);
		payTermYy = IfFieldUtil.getN(b, 418, 3);
		addr1 = IfFieldUtil.getAN(b, 421, 100);
		juminNo = IfFieldUtil.getAN(b, 521, 13);
		contStatCd = IfFieldUtil.getAN(b, 534, 2);
		filler = IfFieldUtil.getAN(b, 536, 30);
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

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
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

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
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

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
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

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC05ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
