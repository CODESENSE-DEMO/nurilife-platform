package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL21ReqMsg.java
 * @Description : [KLIA 생명보험협회] 보험금 청구 접수 공유 요청 전문 (전문코드 L2100, 본문 773 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2021.09.28     서준호        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  지급금액                 N     13     14
 *   4  특약수                  N      3     27
 *   5  상품명                  AN    60     30
 *   6  증권번호                 AN    20     90
 *   7  조사여부                 AN     1    110
 *   8  부지급사유                AN     3    111
 *   9  상품분류                 AN     2    114
 *  10  사고장소                 AN    60    116
 *  11  상품코드                 AN    10    176
 *  12  해지일                  N      8    186
 *  13  납입기간                 N      3    194
 *  14  만기일                  N      8    197
 *  15  보험료                  N     13    205
 *  16  계약상태                 AN     2    218
 *  17  가입금액                 N     15    220
 *  18  사고일                  N      8    235
 *  19  보험기간                 N      3    243
 *  20  사고내용                 AN   200    246
 *  21  수익자명                 AN    40    446
 *  22  계약자주민번호              AN    13    486
 *  23  청구일                  N      8    499
 *  24  청구번호                 AN    20    507
 *  25  청구금액                 N     13    527
 *  26  피보험자명                AN    40    540
 *  27  실효일                  N      8    580
 *  28  청구유형                 AN     2    588
 *  29  납입주기                 AN     2    590
 *  30  대표특약코드               AN    10    592
 *  31  계약일                  N      8    602
 *  32  계약자명                 AN    40    610
 *  33  지급일                  N      8    650
 *  34  해지사유                 AN     2    658
 *  35  피보험자주민번호             AN    13    660
 *  36  예비                   AN   100    673
 * </pre>
 */
public class KliaL21ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L2100";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 773;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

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
		IfFieldUtil.putN(b, 14, 13, payAmt); // 지급금액
		IfFieldUtil.putN(b, 27, 3, riderCnt); // 특약수
		IfFieldUtil.putANOld(b, 30, 60, prodNm); // 상품명
		IfFieldUtil.putANOld(b, 90, 20, contNo); // 증권번호
		IfFieldUtil.putANOld(b, 110, 1, investYn); // 조사여부
		IfFieldUtil.putANOld(b, 111, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putANOld(b, 114, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putANOld(b, 116, 60, accidentPlace); // 사고장소
		IfFieldUtil.putANOld(b, 176, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 186, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 194, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 197, 8, expDt); // 만기일
		IfFieldUtil.putN(b, 205, 13, premium); // 보험료
		IfFieldUtil.putANOld(b, 218, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 220, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 235, 8, accidentDt); // 사고일
		IfFieldUtil.putN(b, 243, 3, insTermYy); // 보험기간
		IfFieldUtil.putANOld(b, 246, 200, accidentCn); // 사고내용
		IfFieldUtil.putANOld(b, 446, 40, benefNm); // 수익자명
		IfFieldUtil.putANOld(b, 486, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 499, 8, claimDt); // 청구일
		IfFieldUtil.putANOld(b, 507, 20, claimNo); // 청구번호
		IfFieldUtil.putN(b, 527, 13, claimAmt); // 청구금액
		IfFieldUtil.putANOld(b, 540, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 580, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 588, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putANOld(b, 590, 2, payCycleCd); // 납입주기
		IfFieldUtil.putANOld(b, 592, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 602, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 610, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 650, 8, payDt); // 지급일
		IfFieldUtil.putANOld(b, 658, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putANOld(b, 660, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putANOld(b, 673, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		payAmt = IfFieldUtil.getN(b, 14, 13);
		riderCnt = IfFieldUtil.getN(b, 27, 3);
		prodNm = IfFieldUtil.getAN(b, 30, 60);
		contNo = IfFieldUtil.getAN(b, 90, 20);
		investYn = IfFieldUtil.getAN(b, 110, 1);
		denyReasonCd = IfFieldUtil.getAN(b, 111, 3);
		prodTypeCd = IfFieldUtil.getAN(b, 114, 2);
		accidentPlace = IfFieldUtil.getAN(b, 116, 60);
		prodCd = IfFieldUtil.getAN(b, 176, 10);
		cancelDt = IfFieldUtil.getN(b, 186, 8);
		payTermYy = IfFieldUtil.getN(b, 194, 3);
		expDt = IfFieldUtil.getN(b, 197, 8);
		premium = IfFieldUtil.getN(b, 205, 13);
		contStatCd = IfFieldUtil.getAN(b, 218, 2);
		sumAssured = IfFieldUtil.getN(b, 220, 15);
		accidentDt = IfFieldUtil.getN(b, 235, 8);
		insTermYy = IfFieldUtil.getN(b, 243, 3);
		accidentCn = IfFieldUtil.getAN(b, 246, 200);
		benefNm = IfFieldUtil.getAN(b, 446, 40);
		contractorJuminNo = IfFieldUtil.getAN(b, 486, 13);
		claimDt = IfFieldUtil.getN(b, 499, 8);
		claimNo = IfFieldUtil.getAN(b, 507, 20);
		claimAmt = IfFieldUtil.getN(b, 527, 13);
		insuredNm = IfFieldUtil.getAN(b, 540, 40);
		lapseDt = IfFieldUtil.getN(b, 580, 8);
		claimTypeCd = IfFieldUtil.getAN(b, 588, 2);
		payCycleCd = IfFieldUtil.getAN(b, 590, 2);
		mainRiderCd = IfFieldUtil.getAN(b, 592, 10);
		contDt = IfFieldUtil.getN(b, 602, 8);
		contractorNm = IfFieldUtil.getAN(b, 610, 40);
		payDt = IfFieldUtil.getN(b, 650, 8);
		cancelReasonCd = IfFieldUtil.getAN(b, 658, 2);
		insuredJuminNo = IfFieldUtil.getAN(b, 660, 13);
		filler = IfFieldUtil.getAN(b, 673, 100);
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

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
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

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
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

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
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

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL21ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
