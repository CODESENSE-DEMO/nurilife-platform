package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC05ResMsg.java
 * @Description : [KCIS 한국신용정보원] 다수계약 조회 응답 전문 (전문코드 C0510, 본문 916 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.04.22     오지은        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  고객명                  AN    40    118
 *   6  고객등급                 AN     2    158
 *   7  외국인여부                AN     1    160
 *   8  납입기간                 N      3    161
 *   9  이메일                  AN    60    164
 *  10  계약상태                 AN     2    224
 *  11  연계정보(CI)             AN    88    226
 *  12  만기일                  N      8    314
 *  13  해지사유                 AN     2    322
 *  14  피보험자명                AN    40    324
 *  15  상품명                  AN    60    364
 *  16  증권번호                 AN    20    424
 *  17  가입금액                 N     15    444
 *  18  납입주기                 AN     2    459
 *  19  전화번호                 AN    15    461
 *  20  기본주소                 AN   100    476
 *  21  우편번호                 AN     6    576
 *  22  상품분류                 AN     2    582
 *  23  생년월일                 N      8    584
 *  24  상세주소                 AN   100    592
 *  25  피보험자주민번호             AN    13    692
 *  26  계약자명                 AN    40    705
 *  27  실효일                  N      8    745
 *  28  계약일                  N      8    753
 *  29  주민등록번호               AN    13    761
 *  30  해지일                  N      8    774
 *  31  휴대폰번호                AN    15    782
 *  32  성별                   AN     1    797
 *  33  직업코드                 AN     6    798
 *  34  대표특약코드               AN    10    804
 *  35  보험기간                 N      3    814
 *  36  상품코드                 AN    10    817
 *  37  수익자명                 AN    40    827
 *  38  특약수                  N      3    867
 *  39  보험료                  N     13    870
 *  40  계약자주민번호              AN    13    883
 *  41  예비                   AN    20    896
 * </pre>
 */
public class KcisC05ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0510";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 916;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 예비 (AN 20) */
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
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 158, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 160, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 161, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 164, 60, email); // 이메일
		IfFieldUtil.putAN(b, 224, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 226, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 314, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 322, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 324, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 364, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 424, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 444, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 459, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 461, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 476, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 576, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 582, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 584, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 592, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 692, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 705, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 745, 8, lapseDt); // 실효일
		IfFieldUtil.putN(b, 753, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 761, 13, juminNo); // 주민등록번호
		IfFieldUtil.putN(b, 774, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 782, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 797, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 798, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 804, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 814, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 817, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 827, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 867, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 870, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 883, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 896, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		custNm = IfFieldUtil.getAN(b, 118, 40);
		custGradeCd = IfFieldUtil.getAN(b, 158, 2);
		foreignYn = IfFieldUtil.getAN(b, 160, 1);
		payTermYy = IfFieldUtil.getN(b, 161, 3);
		email = IfFieldUtil.getAN(b, 164, 60);
		contStatCd = IfFieldUtil.getAN(b, 224, 2);
		ciNo = IfFieldUtil.getAN(b, 226, 88);
		expDt = IfFieldUtil.getN(b, 314, 8);
		cancelReasonCd = IfFieldUtil.getAN(b, 322, 2);
		insuredNm = IfFieldUtil.getAN(b, 324, 40);
		prodNm = IfFieldUtil.getAN(b, 364, 60);
		contNo = IfFieldUtil.getAN(b, 424, 20);
		sumAssured = IfFieldUtil.getN(b, 444, 15);
		payCycleCd = IfFieldUtil.getAN(b, 459, 2);
		telNo = IfFieldUtil.getAN(b, 461, 15);
		addr1 = IfFieldUtil.getAN(b, 476, 100);
		zipCd = IfFieldUtil.getAN(b, 576, 6);
		prodTypeCd = IfFieldUtil.getAN(b, 582, 2);
		birthDt = IfFieldUtil.getN(b, 584, 8);
		addr2 = IfFieldUtil.getAN(b, 592, 100);
		insuredJuminNo = IfFieldUtil.getAN(b, 692, 13);
		contractorNm = IfFieldUtil.getAN(b, 705, 40);
		lapseDt = IfFieldUtil.getN(b, 745, 8);
		contDt = IfFieldUtil.getN(b, 753, 8);
		juminNo = IfFieldUtil.getAN(b, 761, 13);
		cancelDt = IfFieldUtil.getN(b, 774, 8);
		mobileNo = IfFieldUtil.getAN(b, 782, 15);
		sexCd = IfFieldUtil.getAN(b, 797, 1);
		jobCd = IfFieldUtil.getAN(b, 798, 6);
		mainRiderCd = IfFieldUtil.getAN(b, 804, 10);
		insTermYy = IfFieldUtil.getN(b, 814, 3);
		prodCd = IfFieldUtil.getAN(b, 817, 10);
		benefNm = IfFieldUtil.getAN(b, 827, 40);
		riderCnt = IfFieldUtil.getN(b, 867, 3);
		premium = IfFieldUtil.getN(b, 870, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 883, 13);
		filler = IfFieldUtil.getAN(b, 896, 20);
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

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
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

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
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

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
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

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC05ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
