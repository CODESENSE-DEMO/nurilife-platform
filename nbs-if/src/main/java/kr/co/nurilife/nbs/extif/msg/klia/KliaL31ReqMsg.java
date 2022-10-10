package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL31ReqMsg.java
 * @Description : [KLIA 생명보험협회] 상품 공시정보 등록 요청 전문 (전문코드 L3100, 본문 437 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2022.10.14     박지영        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  수익자명                 AN    40     14
 *   4  상품명                  AN    60     54
 *   5  피보험자명                AN    40    114
 *   6  보험료                  N     13    154
 *   7  계약자주민번호              AN    13    167
 *   8  계약상태                 AN     2    180
 *   9  가입금액                 N     15    182
 *  10  납입기간                 N      3    197
 *  11  특약수                  N      3    200
 *  12  보험기간                 N      3    203
 *  13  계약일                  N      8    206
 *  14  만기일                  N      8    214
 *  15  피보험자주민번호             AN    13    222
 *  16  해지일                  N      8    235
 *  17  대표특약코드               AN    10    243
 *  18  증권번호                 AN    20    253
 *  19  상품분류                 AN     2    273
 *  20  실효일                  N      8    275
 *  21  상품코드                 AN    10    283
 *  22  해지사유                 AN     2    293
 *  23  계약자명                 AN    40    295
 *  24  납입주기                 AN     2    335
 *  25  예비                   AN   100    337
 * </pre>
 */
public class KliaL31ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L3100";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 437;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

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
		IfFieldUtil.putANOld(b, 14, 40, benefNm); // 수익자명
		IfFieldUtil.putANOld(b, 54, 60, prodNm); // 상품명
		IfFieldUtil.putANOld(b, 114, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 154, 13, premium); // 보험료
		IfFieldUtil.putANOld(b, 167, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putANOld(b, 180, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 182, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 197, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 200, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 203, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 206, 8, contDt); // 계약일
		IfFieldUtil.putN(b, 214, 8, expDt); // 만기일
		IfFieldUtil.putANOld(b, 222, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 235, 8, cancelDt); // 해지일
		IfFieldUtil.putANOld(b, 243, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putANOld(b, 253, 20, contNo); // 증권번호
		IfFieldUtil.putANOld(b, 273, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 275, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 283, 10, prodCd); // 상품코드
		IfFieldUtil.putANOld(b, 293, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putANOld(b, 295, 40, contractorNm); // 계약자명
		IfFieldUtil.putANOld(b, 335, 2, payCycleCd); // 납입주기
		IfFieldUtil.putANOld(b, 337, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		benefNm = IfFieldUtil.getAN(b, 14, 40);
		prodNm = IfFieldUtil.getAN(b, 54, 60);
		insuredNm = IfFieldUtil.getAN(b, 114, 40);
		premium = IfFieldUtil.getN(b, 154, 13);
		contractorJuminNo = IfFieldUtil.getAN(b, 167, 13);
		contStatCd = IfFieldUtil.getAN(b, 180, 2);
		sumAssured = IfFieldUtil.getN(b, 182, 15);
		payTermYy = IfFieldUtil.getN(b, 197, 3);
		riderCnt = IfFieldUtil.getN(b, 200, 3);
		insTermYy = IfFieldUtil.getN(b, 203, 3);
		contDt = IfFieldUtil.getN(b, 206, 8);
		expDt = IfFieldUtil.getN(b, 214, 8);
		insuredJuminNo = IfFieldUtil.getAN(b, 222, 13);
		cancelDt = IfFieldUtil.getN(b, 235, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 243, 10);
		contNo = IfFieldUtil.getAN(b, 253, 20);
		prodTypeCd = IfFieldUtil.getAN(b, 273, 2);
		lapseDt = IfFieldUtil.getN(b, 275, 8);
		prodCd = IfFieldUtil.getAN(b, 283, 10);
		cancelReasonCd = IfFieldUtil.getAN(b, 293, 2);
		contractorNm = IfFieldUtil.getAN(b, 295, 40);
		payCycleCd = IfFieldUtil.getAN(b, 335, 2);
		filler = IfFieldUtil.getAN(b, 337, 100);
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

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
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

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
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

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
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

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL31ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
