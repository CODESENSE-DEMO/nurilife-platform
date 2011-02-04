package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC06ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 보험금 지급정보 등록 요청 전문 (전문코드 C0600, 본문 1202 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.02.28     윤태식        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  보험료                  N     13     14
 *   4  기본주소                 AN   100     27
 *   5  청구금액                 N     13    127
 *   6  상품명                  AN    60    140
 *   7  생년월일                 N      8    200
 *   8  고객명                  AN    40    208
 *   9  주민등록번호               AN    13    248
 *  10  사고내용                 AN   200    261
 *  11  상세주소                 AN   100    461
 *  12  지급금액                 N     13    561
 *  13  증권번호                 AN    20    574
 *  14  청구일                  N      8    594
 *  15  전화번호                 AN    15    602
 *  16  외국인여부                AN     1    617
 *  17  피보험자주민번호             AN    13    618
 *  18  상품분류                 AN     2    631
 *  19  조사여부                 AN     1    633
 *  20  청구유형                 AN     2    634
 *  21  계약상태                 AN     2    636
 *  22  사고일                  N      8    638
 *  23  청구번호                 AN    20    646
 *  24  휴대폰번호                AN    15    666
 *  25  고객등급                 AN     2    681
 *  26  납입기간                 N      3    683
 *  27  계약자명                 AN    40    686
 *  28  실효일                  N      8    726
 *  29  우편번호                 AN     6    734
 *  30  이메일                  AN    60    740
 *  31  지급일                  N      8    800
 *  32  보험기간                 N      3    808
 *  33  특약수                  N      3    811
 *  34  상품코드                 AN    10    814
 *  35  연계정보(CI)             AN    88    824
 *  36  사고장소                 AN    60    912
 *  37  납입주기                 AN     2    972
 *  38  성별                   AN     1    974
 *  39  계약일                  N      8    975
 *  40  대표특약코드               AN    10    983
 *  41  계약자주민번호              AN    13    993
 *  42  해지일                  N      8   1006
 *  43  수익자명                 AN    40   1014
 *  44  만기일                  N      8   1054
 *  45  피보험자명                AN    40   1062
 *  46  예비                   AN   100   1102
 * </pre>
 */
public class KcisC06ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0600";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 1202;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 예비 (AN 100) */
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
		IfFieldUtil.putAN(b, 27, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 127, 13, claimAmt); // 청구금액
		IfFieldUtil.putAN(b, 140, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 200, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 208, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 248, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 261, 200, accidentCn); // 사고내용
		IfFieldUtil.putAN(b, 461, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 561, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 574, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 594, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 602, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 617, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 618, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 631, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 633, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 634, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putAN(b, 636, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 638, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 646, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 666, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 681, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 683, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 686, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 726, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 734, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 740, 60, email); // 이메일
		IfFieldUtil.putN(b, 800, 8, payDt); // 지급일
		IfFieldUtil.putN(b, 808, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 811, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 814, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 824, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 912, 60, accidentPlace); // 사고장소
		IfFieldUtil.putAN(b, 972, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 974, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 975, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 983, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 993, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 1006, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 1014, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 1054, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 1062, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 1102, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		premium = IfFieldUtil.getN(b, 14, 13);
		addr1 = IfFieldUtil.getAN(b, 27, 100);
		claimAmt = IfFieldUtil.getN(b, 127, 13);
		prodNm = IfFieldUtil.getAN(b, 140, 60);
		birthDt = IfFieldUtil.getN(b, 200, 8);
		custNm = IfFieldUtil.getAN(b, 208, 40);
		juminNo = IfFieldUtil.getAN(b, 248, 13);
		accidentCn = IfFieldUtil.getAN(b, 261, 200);
		addr2 = IfFieldUtil.getAN(b, 461, 100);
		payAmt = IfFieldUtil.getN(b, 561, 13);
		contNo = IfFieldUtil.getAN(b, 574, 20);
		claimDt = IfFieldUtil.getN(b, 594, 8);
		telNo = IfFieldUtil.getAN(b, 602, 15);
		foreignYn = IfFieldUtil.getAN(b, 617, 1);
		insuredJuminNo = IfFieldUtil.getAN(b, 618, 13);
		prodTypeCd = IfFieldUtil.getAN(b, 631, 2);
		investYn = IfFieldUtil.getAN(b, 633, 1);
		claimTypeCd = IfFieldUtil.getAN(b, 634, 2);
		contStatCd = IfFieldUtil.getAN(b, 636, 2);
		accidentDt = IfFieldUtil.getN(b, 638, 8);
		claimNo = IfFieldUtil.getAN(b, 646, 20);
		mobileNo = IfFieldUtil.getAN(b, 666, 15);
		custGradeCd = IfFieldUtil.getAN(b, 681, 2);
		payTermYy = IfFieldUtil.getN(b, 683, 3);
		contractorNm = IfFieldUtil.getAN(b, 686, 40);
		lapseDt = IfFieldUtil.getN(b, 726, 8);
		zipCd = IfFieldUtil.getAN(b, 734, 6);
		email = IfFieldUtil.getAN(b, 740, 60);
		payDt = IfFieldUtil.getN(b, 800, 8);
		insTermYy = IfFieldUtil.getN(b, 808, 3);
		riderCnt = IfFieldUtil.getN(b, 811, 3);
		prodCd = IfFieldUtil.getAN(b, 814, 10);
		ciNo = IfFieldUtil.getAN(b, 824, 88);
		accidentPlace = IfFieldUtil.getAN(b, 912, 60);
		payCycleCd = IfFieldUtil.getAN(b, 972, 2);
		sexCd = IfFieldUtil.getAN(b, 974, 1);
		contDt = IfFieldUtil.getN(b, 975, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 983, 10);
		contractorJuminNo = IfFieldUtil.getAN(b, 993, 13);
		cancelDt = IfFieldUtil.getN(b, 1006, 8);
		benefNm = IfFieldUtil.getAN(b, 1014, 40);
		expDt = IfFieldUtil.getN(b, 1054, 8);
		insuredNm = IfFieldUtil.getAN(b, 1062, 40);
		filler = IfFieldUtil.getAN(b, 1102, 100);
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

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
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

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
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

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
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

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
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

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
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
		StringBuilder sb = new StringBuilder("KcisC06ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
