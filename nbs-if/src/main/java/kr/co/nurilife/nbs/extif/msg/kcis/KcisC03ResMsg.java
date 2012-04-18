package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC03ResMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 해지 응답 전문 (전문코드 C0310, 본문 412 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  상품분류                 AN     2    118
 *   6  실효일                  N      8    120
 *   7  납입주기                 AN     2    128
 *   8  수익자명                 AN    40    130
 *   9  계약자주민번호              AN    13    170
 *  10  만기일                  N      8    183
 *  11  상품코드                 AN    10    191
 *  12  납입기간                 N      3    201
 *  13  계약상태                 AN     2    204
 *  14  피보험자명                AN    40    206
 *  15  해지사유                 AN     2    246
 *  16  해지일                  N      8    248
 *  17  증권번호                 AN    20    256
 *  18  특약수                  N      3    276
 *  19  상품명                  AN    60    279
 *  20  대표특약코드               AN    10    339
 *  21  보험료                  N     13    349
 *  22  예비                   AN    50    362
 * </pre>
 */
public class KcisC03ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0310";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 412;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 보험료 (N 13) */
	private String premium = "";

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
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putN(b, 120, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 128, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 130, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 170, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 183, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 191, 10, prodCd); // 상품코드
		IfFieldUtil.putN(b, 201, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 204, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 206, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 246, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 248, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 256, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 276, 3, riderCnt); // 특약수
		IfFieldUtil.putAN(b, 279, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 339, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 349, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 362, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		prodTypeCd = IfFieldUtil.getAN(b, 118, 2);
		lapseDt = IfFieldUtil.getN(b, 120, 8);
		payCycleCd = IfFieldUtil.getAN(b, 128, 2);
		benefNm = IfFieldUtil.getAN(b, 130, 40);
		contractorJuminNo = IfFieldUtil.getAN(b, 170, 13);
		expDt = IfFieldUtil.getN(b, 183, 8);
		prodCd = IfFieldUtil.getAN(b, 191, 10);
		payTermYy = IfFieldUtil.getN(b, 201, 3);
		contStatCd = IfFieldUtil.getAN(b, 204, 2);
		insuredNm = IfFieldUtil.getAN(b, 206, 40);
		cancelReasonCd = IfFieldUtil.getAN(b, 246, 2);
		cancelDt = IfFieldUtil.getN(b, 248, 8);
		contNo = IfFieldUtil.getAN(b, 256, 20);
		riderCnt = IfFieldUtil.getN(b, 276, 3);
		prodNm = IfFieldUtil.getAN(b, 279, 60);
		mainRiderCd = IfFieldUtil.getAN(b, 339, 10);
		premium = IfFieldUtil.getN(b, 349, 13);
		filler = IfFieldUtil.getAN(b, 362, 50);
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

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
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

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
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

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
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

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC03ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
