package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL12ReqMsg.java
 * @Description : [KLIA 생명보험협회] 계약 이첩 요청 전문 (전문코드 L1200, 본문 472 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.12.26     임재현        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  피보험자주민번호             AN    13      0
 *   2  보험기간                 N      3     13
 *   3  수익자명                 AN    40     16
 *   4  납입주기                 AN     2     56
 *   5  위반건수                 N      3     58
 *   6  실효일                  N      8     61
 *   7  자격구분                 AN     2     69
 *   8  계약자주민번호              AN    13     71
 *   9  피보험자명                AN    40     84
 *  10  GA코드                 AN    10    124
 *  11  설계사유형                AN     2    134
 *  12  상품분류                 AN     2    136
 *  13  설계사주민번호              AN    13    138
 *  14  증권번호                 AN    20    151
 *  15  해지사유                 AN     2    171
 *  16  보험료                  N     13    173
 *  17  계약상태                 AN     2    186
 *  18  특약수                  N      3    188
 *  19  계약자명                 AN    40    191
 *  20  설계사명                 AN    30    231
 *  21  가입금액                 N     15    261
 *  22  해촉일                  N      8    276
 *  23  설계사등록번호              AN    12    284
 *  24  납입기간                 N      3    296
 *  25  계약일                  N      8    299
 *  26  대표특약코드               AN    10    307
 *  27  해지일                  N      8    317
 *  28  만기일                  N      8    325
 *  29  상품코드                 AN    10    333
 *  30  교육이수여부               AN     1    343
 *  31  위촉일                  N      8    344
 *  32  소속조직                 AN    10    352
 *  33  상품명                  AN    60    362
 *  34  예비                   AN    50    422
 * </pre>
 */
public class KliaL12ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L1200";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 472;

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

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
		IfFieldUtil.putANOld(b, 0, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 13, 3, insTermYy); // 보험기간
		IfFieldUtil.putANOld(b, 16, 40, benefNm); // 수익자명
		IfFieldUtil.putANOld(b, 56, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 58, 3, violationCnt); // 위반건수
		IfFieldUtil.putN(b, 61, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 69, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 71, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putANOld(b, 84, 40, insuredNm); // 피보험자명
		IfFieldUtil.putANOld(b, 124, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 134, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 136, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putANOld(b, 138, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 151, 20, contNo); // 증권번호
		IfFieldUtil.putANOld(b, 171, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 173, 13, premium); // 보험료
		IfFieldUtil.putANOld(b, 186, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 188, 3, riderCnt); // 특약수
		IfFieldUtil.putANOld(b, 191, 40, contractorNm); // 계약자명
		IfFieldUtil.putANOld(b, 231, 30, agentNm); // 설계사명
		IfFieldUtil.putN(b, 261, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 276, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 284, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putN(b, 296, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 299, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 307, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 317, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 325, 8, expDt); // 만기일
		IfFieldUtil.putANOld(b, 333, 10, prodCd); // 상품코드
		IfFieldUtil.putANOld(b, 343, 1, educationYn); // 교육이수여부
		IfFieldUtil.putN(b, 344, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 352, 10, orgCd); // 소속조직
		IfFieldUtil.putANOld(b, 362, 60, prodNm); // 상품명
		IfFieldUtil.putANOld(b, 422, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		insuredJuminNo = IfFieldUtil.getAN(b, 0, 13);
		insTermYy = IfFieldUtil.getN(b, 13, 3);
		benefNm = IfFieldUtil.getAN(b, 16, 40);
		payCycleCd = IfFieldUtil.getAN(b, 56, 2);
		violationCnt = IfFieldUtil.getN(b, 58, 3);
		lapseDt = IfFieldUtil.getN(b, 61, 8);
		licenseTypeCd = IfFieldUtil.getAN(b, 69, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 71, 13);
		insuredNm = IfFieldUtil.getAN(b, 84, 40);
		gaCd = IfFieldUtil.getAN(b, 124, 10);
		agentTypeCd = IfFieldUtil.getAN(b, 134, 2);
		prodTypeCd = IfFieldUtil.getAN(b, 136, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 138, 13);
		contNo = IfFieldUtil.getAN(b, 151, 20);
		cancelReasonCd = IfFieldUtil.getAN(b, 171, 2);
		premium = IfFieldUtil.getN(b, 173, 13);
		contStatCd = IfFieldUtil.getAN(b, 186, 2);
		riderCnt = IfFieldUtil.getN(b, 188, 3);
		contractorNm = IfFieldUtil.getAN(b, 191, 40);
		agentNm = IfFieldUtil.getAN(b, 231, 30);
		sumAssured = IfFieldUtil.getN(b, 261, 15);
		retireDt = IfFieldUtil.getN(b, 276, 8);
		agentRegNo = IfFieldUtil.getAN(b, 284, 12);
		payTermYy = IfFieldUtil.getN(b, 296, 3);
		contDt = IfFieldUtil.getN(b, 299, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 307, 10);
		cancelDt = IfFieldUtil.getN(b, 317, 8);
		expDt = IfFieldUtil.getN(b, 325, 8);
		prodCd = IfFieldUtil.getAN(b, 333, 10);
		educationYn = IfFieldUtil.getAN(b, 343, 1);
		entryDt = IfFieldUtil.getN(b, 344, 8);
		orgCd = IfFieldUtil.getAN(b, 352, 10);
		prodNm = IfFieldUtil.getAN(b, 362, 60);
		filler = IfFieldUtil.getAN(b, 422, 50);
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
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

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getAgentJuminNo() {
		return agentJuminNo;
	}

	public void setAgentJuminNo(String agentJuminNo) {
		this.agentJuminNo = agentJuminNo;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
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

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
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

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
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
		StringBuilder sb = new StringBuilder("KliaL12ReqMsg[");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
