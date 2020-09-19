package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL11ReqMsg.java
 * @Description : [KLIA 생명보험협회] 불완전판매 정보 등록 요청 전문 (전문코드 L1100, 본문 425 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.09.22     장혜린        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  대표특약코드               AN    10     14
 *   4  설계사유형                AN     2     24
 *   5  수익자명                 AN    40     26
 *   6  증권번호                 AN    20     66
 *   7  만기일                  N      8     86
 *   8  해지일                  N      8     94
 *   9  GA코드                 AN    10    102
 *  10  특약수                  N      3    112
 *  11  설계사명                 AN    30    115
 *  12  보험기간                 N      3    145
 *  13  상품분류                 AN     2    148
 *  14  설계사주민번호              AN    13    150
 *  15  계약자주민번호              AN    13    163
 *  16  계약일                  N      8    176
 *  17  설계사등록번호              AN    12    184
 *  18  자격구분                 AN     2    196
 *  19  해촉일                  N      8    198
 *  20  위반건수                 N      3    206
 *  21  피보험자주민번호             AN    13    209
 *  22  소속조직                 AN    10    222
 *  23  실효일                  N      8    232
 *  24  해지사유                 AN     2    240
 *  25  납입기간                 N      3    242
 *  26  보험료                  N     13    245
 *  27  상품명                  AN    60    258
 *  28  가입금액                 N     15    318
 *  29  피보험자명                AN    40    333
 *  30  계약상태                 AN     2    373
 *  31  예비                   AN    50    375
 * </pre>
 */
public class KliaL11ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L1100";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 425;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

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
		IfFieldUtil.putANOld(b, 14, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putANOld(b, 24, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 26, 40, benefNm); // 수익자명
		IfFieldUtil.putANOld(b, 66, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 86, 8, expDt); // 만기일
		IfFieldUtil.putN(b, 94, 8, cancelDt); // 해지일
		IfFieldUtil.putANOld(b, 102, 10, gaCd); // GA코드
		IfFieldUtil.putN(b, 112, 3, riderCnt); // 특약수
		IfFieldUtil.putANOld(b, 115, 30, agentNm); // 설계사명
		IfFieldUtil.putN(b, 145, 3, insTermYy); // 보험기간
		IfFieldUtil.putANOld(b, 148, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putANOld(b, 150, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 163, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 176, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 184, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 196, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putN(b, 198, 8, retireDt); // 해촉일
		IfFieldUtil.putN(b, 206, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 209, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putANOld(b, 222, 10, orgCd); // 소속조직
		IfFieldUtil.putN(b, 232, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 240, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 242, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 245, 13, premium); // 보험료
		IfFieldUtil.putANOld(b, 258, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 318, 15, sumAssured); // 가입금액
		IfFieldUtil.putANOld(b, 333, 40, insuredNm); // 피보험자명
		IfFieldUtil.putANOld(b, 373, 2, contStatCd); // 계약상태
		IfFieldUtil.putANOld(b, 375, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		mainRiderCd = IfFieldUtil.getAN(b, 14, 10);
		agentTypeCd = IfFieldUtil.getAN(b, 24, 2);
		benefNm = IfFieldUtil.getAN(b, 26, 40);
		contNo = IfFieldUtil.getAN(b, 66, 20);
		expDt = IfFieldUtil.getN(b, 86, 8);
		cancelDt = IfFieldUtil.getN(b, 94, 8);
		gaCd = IfFieldUtil.getAN(b, 102, 10);
		riderCnt = IfFieldUtil.getN(b, 112, 3);
		agentNm = IfFieldUtil.getAN(b, 115, 30);
		insTermYy = IfFieldUtil.getN(b, 145, 3);
		prodTypeCd = IfFieldUtil.getAN(b, 148, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 150, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 163, 13);
		contDt = IfFieldUtil.getN(b, 176, 8);
		agentRegNo = IfFieldUtil.getAN(b, 184, 12);
		licenseTypeCd = IfFieldUtil.getAN(b, 196, 2);
		retireDt = IfFieldUtil.getN(b, 198, 8);
		violationCnt = IfFieldUtil.getN(b, 206, 3);
		insuredJuminNo = IfFieldUtil.getAN(b, 209, 13);
		orgCd = IfFieldUtil.getAN(b, 222, 10);
		lapseDt = IfFieldUtil.getN(b, 232, 8);
		cancelReasonCd = IfFieldUtil.getAN(b, 240, 2);
		payTermYy = IfFieldUtil.getN(b, 242, 3);
		premium = IfFieldUtil.getN(b, 245, 13);
		prodNm = IfFieldUtil.getAN(b, 258, 60);
		sumAssured = IfFieldUtil.getN(b, 318, 15);
		insuredNm = IfFieldUtil.getAN(b, 333, 40);
		contStatCd = IfFieldUtil.getAN(b, 373, 2);
		filler = IfFieldUtil.getAN(b, 375, 50);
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

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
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

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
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

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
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

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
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
		StringBuilder sb = new StringBuilder("KliaL11ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
