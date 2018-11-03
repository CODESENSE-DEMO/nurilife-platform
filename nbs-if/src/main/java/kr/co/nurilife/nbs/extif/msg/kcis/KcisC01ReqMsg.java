package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC01ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 등록 요청 전문 (전문코드 C0100, 본문 921 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.11.02     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  고객등급                 AN     2     14
 *   4  전화번호                 AN    15     16
 *   5  피보험자주민번호             AN    13     31
 *   6  설계사유형                AN     2     44
 *   7  해촉일                  N      8     46
 *   8  성별                   AN     1     54
 *   9  피보험자명                AN    40     55
 *  10  GA코드                 AN    10     95
 *  11  계약일                  N      8    105
 *  12  계약자명                 AN    40    113
 *  13  증권번호                 AN    20    153
 *  14  소속조직                 AN    10    173
 *  15  보험기간                 N      3    183
 *  16  기본주소                 AN   100    186
 *  17  대표특약코드               AN    10    286
 *  18  상품명                  AN    60    296
 *  19  설계사등록번호              AN    12    356
 *  20  계약상태                 AN     2    368
 *  21  설계사주민번호              AN    13    370
 *  22  자격구분                 AN     2    383
 *  23  위촉일                  N      8    385
 *  24  휴대폰번호                AN    15    393
 *  25  해지일                  N      8    408
 *  26  특약수                  N      3    416
 *  27  직업코드                 AN     6    419
 *  28  만기일                  N      8    425
 *  29  상품분류                 AN     2    433
 *  30  우편번호                 AN     6    435
 *  31  가입금액                 N     15    441
 *  32  연계정보(CI)             AN    88    456
 *  33  주민등록번호               AN    13    544
 *  34  해지사유                 AN     2    557
 *  35  실효일                  N      8    559
 *  36  외국인여부                AN     1    567
 *  37  납입주기                 AN     2    568
 *  38  이메일                  AN    60    570
 *  39  상세주소                 AN   100    630
 *  40  위반건수                 N      3    730
 *  41  수익자명                 AN    40    733
 *  42  고객명                  AN    40    773
 *  43  상품코드                 AN    10    813
 *  44  납입기간                 N      3    823
 *  45  보험료                  N     13    826
 *  46  생년월일                 N      8    839
 *  47  설계사명                 AN    30    847
 *  48  계약자주민번호              AN    13    877
 *  49  교육이수여부               AN     1    890
 *  50  예비                   AN    30    891
 * </pre>
 */
public class KcisC01ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0100";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 921;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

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
		IfFieldUtil.putAN(b, 14, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 16, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 31, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 44, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putN(b, 46, 8, retireDt); // 해촉일
		IfFieldUtil.putAN(b, 54, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 55, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 95, 10, gaCd); // GA코드
		IfFieldUtil.putN(b, 105, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 113, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 153, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 173, 10, orgCd); // 소속조직
		IfFieldUtil.putN(b, 183, 3, insTermYy); // 보험기간
		IfFieldUtil.putAN(b, 186, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 286, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 296, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 356, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putAN(b, 368, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 370, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putAN(b, 383, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putN(b, 385, 8, entryDt); // 위촉일
		IfFieldUtil.putAN(b, 393, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 408, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 416, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 419, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 425, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 433, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 435, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 441, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 456, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 544, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 557, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 559, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 567, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 568, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 570, 60, email); // 이메일
		IfFieldUtil.putAN(b, 630, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 730, 3, violationCnt); // 위반건수
		IfFieldUtil.putAN(b, 733, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 773, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 813, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 823, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 826, 13, premium); // 보험료
		IfFieldUtil.putN(b, 839, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 847, 30, agentNm); // 설계사명
		IfFieldUtil.putAN(b, 877, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 890, 1, educationYn); // 교육이수여부
		IfFieldUtil.putAN(b, 891, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		custGradeCd = IfFieldUtil.getAN(b, 14, 2);
		telNo = IfFieldUtil.getAN(b, 16, 15);
		insuredJuminNo = IfFieldUtil.getAN(b, 31, 13);
		agentTypeCd = IfFieldUtil.getAN(b, 44, 2);
		retireDt = IfFieldUtil.getN(b, 46, 8);
		sexCd = IfFieldUtil.getAN(b, 54, 1);
		insuredNm = IfFieldUtil.getAN(b, 55, 40);
		gaCd = IfFieldUtil.getAN(b, 95, 10);
		contDt = IfFieldUtil.getN(b, 105, 8);
		contractorNm = IfFieldUtil.getAN(b, 113, 40);
		contNo = IfFieldUtil.getAN(b, 153, 20);
		orgCd = IfFieldUtil.getAN(b, 173, 10);
		insTermYy = IfFieldUtil.getN(b, 183, 3);
		addr1 = IfFieldUtil.getAN(b, 186, 100);
		mainRiderCd = IfFieldUtil.getAN(b, 286, 10);
		prodNm = IfFieldUtil.getAN(b, 296, 60);
		agentRegNo = IfFieldUtil.getAN(b, 356, 12);
		contStatCd = IfFieldUtil.getAN(b, 368, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 370, 13);
		licenseTypeCd = IfFieldUtil.getAN(b, 383, 2);
		entryDt = IfFieldUtil.getN(b, 385, 8);
		mobileNo = IfFieldUtil.getAN(b, 393, 15);
		cancelDt = IfFieldUtil.getN(b, 408, 8);
		riderCnt = IfFieldUtil.getN(b, 416, 3);
		jobCd = IfFieldUtil.getAN(b, 419, 6);
		expDt = IfFieldUtil.getN(b, 425, 8);
		prodTypeCd = IfFieldUtil.getAN(b, 433, 2);
		zipCd = IfFieldUtil.getAN(b, 435, 6);
		sumAssured = IfFieldUtil.getN(b, 441, 15);
		ciNo = IfFieldUtil.getAN(b, 456, 88);
		juminNo = IfFieldUtil.getAN(b, 544, 13);
		cancelReasonCd = IfFieldUtil.getAN(b, 557, 2);
		lapseDt = IfFieldUtil.getN(b, 559, 8);
		foreignYn = IfFieldUtil.getAN(b, 567, 1);
		payCycleCd = IfFieldUtil.getAN(b, 568, 2);
		email = IfFieldUtil.getAN(b, 570, 60);
		addr2 = IfFieldUtil.getAN(b, 630, 100);
		violationCnt = IfFieldUtil.getN(b, 730, 3);
		benefNm = IfFieldUtil.getAN(b, 733, 40);
		custNm = IfFieldUtil.getAN(b, 773, 40);
		prodCd = IfFieldUtil.getAN(b, 813, 10);
		payTermYy = IfFieldUtil.getN(b, 823, 3);
		premium = IfFieldUtil.getN(b, 826, 13);
		birthDt = IfFieldUtil.getN(b, 839, 8);
		agentNm = IfFieldUtil.getAN(b, 847, 30);
		contractorJuminNo = IfFieldUtil.getAN(b, 877, 13);
		educationYn = IfFieldUtil.getAN(b, 890, 1);
		filler = IfFieldUtil.getAN(b, 891, 30);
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

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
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

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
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

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC01ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
