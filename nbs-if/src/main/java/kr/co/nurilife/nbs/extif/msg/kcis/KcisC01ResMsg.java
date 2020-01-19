package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC01ResMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 등록 응답 전문 (전문코드 C0110, 본문 1013 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.01.02     권혁진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  해지사유                 AN     2    104
 *   4  전화번호                 AN    15    106
 *   5  특약수                  N      3    121
 *   6  대표특약코드               AN    10    124
 *   7  기본주소                 AN   100    134
 *   8  상품명                  AN    60    234
 *   9  납입기간                 N      3    294
 *  10  설계사유형                AN     2    297
 *  11  보험료                  N     13    299
 *  12  해촉일                  N      8    312
 *  13  성별                   AN     1    320
 *  14  실효일                  N      8    321
 *  15  납입주기                 AN     2    329
 *  16  생년월일                 N      8    331
 *  17  보험기간                 N      3    339
 *  18  가입금액                 N     15    342
 *  19  설계사명                 AN    30    357
 *  20  계약일                  N      8    387
 *  21  연계정보(CI)             AN    88    395
 *  22  해지일                  N      8    483
 *  23  직업코드                 AN     6    491
 *  24  계약자명                 AN    40    497
 *  25  고객명                  AN    40    537
 *  26  상세주소                 AN   100    577
 *  27  GA코드                 AN    10    677
 *  28  고객등급                 AN     2    687
 *  29  상품분류                 AN     2    689
 *  30  피보험자명                AN    40    691
 *  31  위반건수                 N      3    731
 *  32  상품코드                 AN    10    734
 *  33  이메일                  AN    60    744
 *  34  자격구분                 AN     2    804
 *  35  휴대폰번호                AN    15    806
 *  36  계약상태                 AN     2    821
 *  37  설계사주민번호              AN    13    823
 *  38  주민등록번호               AN    13    836
 *  39  위촉일                  N      8    849
 *  40  증권번호                 AN    20    857
 *  41  외국인여부                AN     1    877
 *  42  피보험자주민번호             AN    13    878
 *  43  소속조직                 AN    10    891
 *  44  설계사등록번호              AN    12    901
 *  45  예비                   AN   100    913
 * </pre>
 */
public class KcisC01ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0110";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 1013;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 106, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 121, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 124, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 134, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 234, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 294, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 297, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putN(b, 299, 13, premium); // 보험료
		IfFieldUtil.putN(b, 312, 8, retireDt); // 해촉일
		IfFieldUtil.putAN(b, 320, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 321, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 329, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 331, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 339, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 342, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 357, 30, agentNm); // 설계사명
		IfFieldUtil.putN(b, 387, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 395, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putN(b, 483, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 491, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 497, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 537, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 577, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 677, 10, gaCd); // GA코드
		IfFieldUtil.putAN(b, 687, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 689, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 691, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 731, 3, violationCnt); // 위반건수
		IfFieldUtil.putAN(b, 734, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 744, 60, email); // 이메일
		IfFieldUtil.putAN(b, 804, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putAN(b, 806, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 821, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 823, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putAN(b, 836, 13, juminNo); // 주민등록번호
		IfFieldUtil.putN(b, 849, 8, entryDt); // 위촉일
		IfFieldUtil.putAN(b, 857, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 877, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 878, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 891, 10, orgCd); // 소속조직
		IfFieldUtil.putAN(b, 901, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putAN(b, 913, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		cancelReasonCd = IfFieldUtil.getAN(b, 104, 2);
		telNo = IfFieldUtil.getAN(b, 106, 15);
		riderCnt = IfFieldUtil.getN(b, 121, 3);
		mainRiderCd = IfFieldUtil.getAN(b, 124, 10);
		addr1 = IfFieldUtil.getAN(b, 134, 100);
		prodNm = IfFieldUtil.getAN(b, 234, 60);
		payTermYy = IfFieldUtil.getN(b, 294, 3);
		agentTypeCd = IfFieldUtil.getAN(b, 297, 2);
		premium = IfFieldUtil.getN(b, 299, 13);
		retireDt = IfFieldUtil.getN(b, 312, 8);
		sexCd = IfFieldUtil.getAN(b, 320, 1);
		lapseDt = IfFieldUtil.getN(b, 321, 8);
		payCycleCd = IfFieldUtil.getAN(b, 329, 2);
		birthDt = IfFieldUtil.getN(b, 331, 8);
		insTermYy = IfFieldUtil.getN(b, 339, 3);
		sumAssured = IfFieldUtil.getN(b, 342, 15);
		agentNm = IfFieldUtil.getAN(b, 357, 30);
		contDt = IfFieldUtil.getN(b, 387, 8);
		ciNo = IfFieldUtil.getAN(b, 395, 88);
		cancelDt = IfFieldUtil.getN(b, 483, 8);
		jobCd = IfFieldUtil.getAN(b, 491, 6);
		contractorNm = IfFieldUtil.getAN(b, 497, 40);
		custNm = IfFieldUtil.getAN(b, 537, 40);
		addr2 = IfFieldUtil.getAN(b, 577, 100);
		gaCd = IfFieldUtil.getAN(b, 677, 10);
		custGradeCd = IfFieldUtil.getAN(b, 687, 2);
		prodTypeCd = IfFieldUtil.getAN(b, 689, 2);
		insuredNm = IfFieldUtil.getAN(b, 691, 40);
		violationCnt = IfFieldUtil.getN(b, 731, 3);
		prodCd = IfFieldUtil.getAN(b, 734, 10);
		email = IfFieldUtil.getAN(b, 744, 60);
		licenseTypeCd = IfFieldUtil.getAN(b, 804, 2);
		mobileNo = IfFieldUtil.getAN(b, 806, 15);
		contStatCd = IfFieldUtil.getAN(b, 821, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 823, 13);
		juminNo = IfFieldUtil.getAN(b, 836, 13);
		entryDt = IfFieldUtil.getN(b, 849, 8);
		contNo = IfFieldUtil.getAN(b, 857, 20);
		foreignYn = IfFieldUtil.getAN(b, 877, 1);
		insuredJuminNo = IfFieldUtil.getAN(b, 878, 13);
		orgCd = IfFieldUtil.getAN(b, 891, 10);
		agentRegNo = IfFieldUtil.getAN(b, 901, 12);
		filler = IfFieldUtil.getAN(b, 913, 100);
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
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

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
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

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getAgentJuminNo() {
		return agentJuminNo;
	}

	public void setAgentJuminNo(String agentJuminNo) {
		this.agentJuminNo = agentJuminNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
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

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC01ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
