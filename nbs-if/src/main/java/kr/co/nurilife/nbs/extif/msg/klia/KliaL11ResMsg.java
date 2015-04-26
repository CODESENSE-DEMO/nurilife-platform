package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL11ResMsg.java
 * @Description : [KLIA 생명보험협회] 불완전판매 정보 등록 응답 전문 (전문코드 L1110, 본문 554 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.04.16     임재현        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  설계사유형                AN     2    118
 *   6  피보험자주민번호             AN    13    120
 *   7  해촉일                  N      8    133
 *   8  설계사등록번호              AN    12    141
 *   9  교육이수여부               AN     1    153
 *  10  계약자주민번호              AN    13    154
 *  11  실효일                  N      8    167
 *  12  납입주기                 AN     2    175
 *  13  위반건수                 N      3    177
 *  14  계약상태                 AN     2    180
 *  15  계약자명                 AN    40    182
 *  16  자격구분                 AN     2    222
 *  17  상품분류                 AN     2    224
 *  18  보험료                  N     13    226
 *  19  특약수                  N      3    239
 *  20  계약일                  N      8    242
 *  21  증권번호                 AN    20    250
 *  22  피보험자명                AN    40    270
 *  23  위촉일                  N      8    310
 *  24  만기일                  N      8    318
 *  25  수익자명                 AN    40    326
 *  26  가입금액                 N     15    366
 *  27  해지사유                 AN     2    381
 *  28  해지일                  N      8    383
 *  29  설계사명                 AN    30    391
 *  30  대표특약코드               AN    10    421
 *  31  납입기간                 N      3    431
 *  32  GA코드                 AN    10    434
 *  33  상품명                  AN    60    444
 *  34  예비                   AN    50    504
 * </pre>
 */
public class KliaL11ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L1110";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 554;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putANOld(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putANOld(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putANOld(b, 118, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 120, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 133, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 141, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 153, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 154, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 167, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 175, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 177, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 180, 2, contStatCd); // 계약상태
		IfFieldUtil.putANOld(b, 182, 40, contractorNm); // 계약자명
		IfFieldUtil.putANOld(b, 222, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 224, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 226, 13, premium); // 보험료
		IfFieldUtil.putN(b, 239, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 242, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 250, 20, contNo); // 증권번호
		IfFieldUtil.putANOld(b, 270, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 310, 8, entryDt); // 위촉일
		IfFieldUtil.putN(b, 318, 8, expDt); // 만기일
		IfFieldUtil.putANOld(b, 326, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 366, 15, sumAssured); // 가입금액
		IfFieldUtil.putANOld(b, 381, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 383, 8, cancelDt); // 해지일
		IfFieldUtil.putANOld(b, 391, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 421, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 431, 3, payTermYy); // 납입기간
		IfFieldUtil.putANOld(b, 434, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 444, 60, prodNm); // 상품명
		IfFieldUtil.putANOld(b, 504, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		agentTypeCd = IfFieldUtil.getAN(b, 118, 2);
		insuredJuminNo = IfFieldUtil.getAN(b, 120, 13);
		retireDt = IfFieldUtil.getN(b, 133, 8);
		agentRegNo = IfFieldUtil.getAN(b, 141, 12);
		educationYn = IfFieldUtil.getAN(b, 153, 1);
		contractorJuminNo = IfFieldUtil.getAN(b, 154, 13);
		lapseDt = IfFieldUtil.getN(b, 167, 8);
		payCycleCd = IfFieldUtil.getAN(b, 175, 2);
		violationCnt = IfFieldUtil.getN(b, 177, 3);
		contStatCd = IfFieldUtil.getAN(b, 180, 2);
		contractorNm = IfFieldUtil.getAN(b, 182, 40);
		licenseTypeCd = IfFieldUtil.getAN(b, 222, 2);
		prodTypeCd = IfFieldUtil.getAN(b, 224, 2);
		premium = IfFieldUtil.getN(b, 226, 13);
		riderCnt = IfFieldUtil.getN(b, 239, 3);
		contDt = IfFieldUtil.getN(b, 242, 8);
		contNo = IfFieldUtil.getAN(b, 250, 20);
		insuredNm = IfFieldUtil.getAN(b, 270, 40);
		entryDt = IfFieldUtil.getN(b, 310, 8);
		expDt = IfFieldUtil.getN(b, 318, 8);
		benefNm = IfFieldUtil.getAN(b, 326, 40);
		sumAssured = IfFieldUtil.getN(b, 366, 15);
		cancelReasonCd = IfFieldUtil.getAN(b, 381, 2);
		cancelDt = IfFieldUtil.getN(b, 383, 8);
		agentNm = IfFieldUtil.getAN(b, 391, 30);
		mainRiderCd = IfFieldUtil.getAN(b, 421, 10);
		payTermYy = IfFieldUtil.getN(b, 431, 3);
		gaCd = IfFieldUtil.getAN(b, 434, 10);
		prodNm = IfFieldUtil.getAN(b, 444, 60);
		filler = IfFieldUtil.getAN(b, 504, 50);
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

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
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

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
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

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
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
		StringBuilder sb = new StringBuilder("KliaL11ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
