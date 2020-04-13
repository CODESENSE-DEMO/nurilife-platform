package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC08ResMsg.java
 * @Description : [KCIS 한국신용정보원] 실손 중복가입 조회 응답 전문 (전문코드 C0810, 본문 932 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.04.15     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  상품명                  AN    60    104
 *   4  계약일                  N      8    164
 *   5  피보험자주민번호             AN    13    172
 *   6  대표특약코드               AN    10    185
 *   7  우편번호                 AN     6    195
 *   8  이메일                  AN    60    201
 *   9  해지일                  N      8    261
 *  10  계약자주민번호              AN    13    269
 *  11  납입주기                 AN     2    282
 *  12  성별                   AN     1    284
 *  13  주민등록번호               AN    13    285
 *  14  생년월일                 N      8    298
 *  15  납입기간                 N      3    306
 *  16  기본주소                 AN   100    309
 *  17  휴대폰번호                AN    15    409
 *  18  해지사유                 AN     2    424
 *  19  상품코드                 AN    10    426
 *  20  고객등급                 AN     2    436
 *  21  계약자명                 AN    40    438
 *  22  고객명                  AN    40    478
 *  23  상품분류                 AN     2    518
 *  24  만기일                  N      8    520
 *  25  수익자명                 AN    40    528
 *  26  상세주소                 AN   100    568
 *  27  보험료                  N     13    668
 *  28  전화번호                 AN    15    681
 *  29  계약상태                 AN     2    696
 *  30  피보험자명                AN    40    698
 *  31  외국인여부                AN     1    738
 *  32  특약수                  N      3    739
 *  33  연계정보(CI)             AN    88    742
 *  34  가입금액                 N     15    830
 *  35  직업코드                 AN     6    845
 *  36  보험기간                 N      3    851
 *  37  증권번호                 AN    20    854
 *  38  실효일                  N      8    874
 *  39  예비                   AN    50    882
 * </pre>
 */
public class KcisC08ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0810";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 932;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 164, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 172, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 185, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 195, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 201, 60, email); // 이메일
		IfFieldUtil.putN(b, 261, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 269, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 282, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 284, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 285, 13, juminNo); // 주민등록번호
		IfFieldUtil.putN(b, 298, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 306, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 309, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 409, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 424, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 426, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 436, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 438, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 478, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 518, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 520, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 528, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 568, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 668, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 681, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 696, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 698, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 738, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 739, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 742, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 830, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 845, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 851, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 854, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 874, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 882, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		prodNm = IfFieldUtil.getAN(b, 104, 60);
		contDt = IfFieldUtil.getN(b, 164, 8);
		insuredJuminNo = IfFieldUtil.getAN(b, 172, 13);
		mainRiderCd = IfFieldUtil.getAN(b, 185, 10);
		zipCd = IfFieldUtil.getAN(b, 195, 6);
		email = IfFieldUtil.getAN(b, 201, 60);
		cancelDt = IfFieldUtil.getN(b, 261, 8);
		contractorJuminNo = IfFieldUtil.getAN(b, 269, 13);
		payCycleCd = IfFieldUtil.getAN(b, 282, 2);
		sexCd = IfFieldUtil.getAN(b, 284, 1);
		juminNo = IfFieldUtil.getAN(b, 285, 13);
		birthDt = IfFieldUtil.getN(b, 298, 8);
		payTermYy = IfFieldUtil.getN(b, 306, 3);
		addr1 = IfFieldUtil.getAN(b, 309, 100);
		mobileNo = IfFieldUtil.getAN(b, 409, 15);
		cancelReasonCd = IfFieldUtil.getAN(b, 424, 2);
		prodCd = IfFieldUtil.getAN(b, 426, 10);
		custGradeCd = IfFieldUtil.getAN(b, 436, 2);
		contractorNm = IfFieldUtil.getAN(b, 438, 40);
		custNm = IfFieldUtil.getAN(b, 478, 40);
		prodTypeCd = IfFieldUtil.getAN(b, 518, 2);
		expDt = IfFieldUtil.getN(b, 520, 8);
		benefNm = IfFieldUtil.getAN(b, 528, 40);
		addr2 = IfFieldUtil.getAN(b, 568, 100);
		premium = IfFieldUtil.getN(b, 668, 13);
		telNo = IfFieldUtil.getAN(b, 681, 15);
		contStatCd = IfFieldUtil.getAN(b, 696, 2);
		insuredNm = IfFieldUtil.getAN(b, 698, 40);
		foreignYn = IfFieldUtil.getAN(b, 738, 1);
		riderCnt = IfFieldUtil.getN(b, 739, 3);
		ciNo = IfFieldUtil.getAN(b, 742, 88);
		sumAssured = IfFieldUtil.getN(b, 830, 15);
		jobCd = IfFieldUtil.getAN(b, 845, 6);
		insTermYy = IfFieldUtil.getN(b, 851, 3);
		contNo = IfFieldUtil.getAN(b, 854, 20);
		lapseDt = IfFieldUtil.getN(b, 874, 8);
		filler = IfFieldUtil.getAN(b, 882, 50);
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

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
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

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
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

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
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

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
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

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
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
		StringBuilder sb = new StringBuilder("KcisC08ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
