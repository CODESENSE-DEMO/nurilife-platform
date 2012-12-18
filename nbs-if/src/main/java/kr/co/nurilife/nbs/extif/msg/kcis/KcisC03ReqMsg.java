package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC03ReqMsg.java
 * @Description : [KCIS 한국신용정보원] 계약정보 해지 요청 전문 (전문코드 C0300, 본문 353 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.12.25     정수진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  피보험자명                AN    40      0
 *   2  수익자명                 AN    40     40
 *   3  대표특약코드               AN    10     80
 *   4  계약일                  N      8     90
 *   5  납입주기                 AN     2     98
 *   6  상품분류                 AN     2    100
 *   7  피보험자주민번호             AN    13    102
 *   8  가입금액                 N     15    115
 *   9  해지사유                 AN     2    130
 *  10  특약수                  N      3    132
 *  11  해지일                  N      8    135
 *  12  계약상태                 AN     2    143
 *  13  계약자주민번호              AN    13    145
 *  14  보험기간                 N      3    158
 *  15  만기일                  N      8    161
 *  16  계약자명                 AN    40    169
 *  17  상품코드                 AN    10    209
 *  18  상품명                  AN    60    219
 *  19  납입기간                 N      3    279
 *  20  실효일                  N      8    282
 *  21  증권번호                 AN    20    290
 *  22  보험료                  N     13    310
 *  23  예비                   AN    30    323
 * </pre>
 */
public class KcisC03ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "C0300";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 353;

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 상품분류 (AN 2) */
	private String prodTypeCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 보험료 (N 13) */
	private String premium = "";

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
		IfFieldUtil.putAN(b, 0, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 40, 40, benefNm); // 수익자명
		IfFieldUtil.putAN(b, 80, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 90, 8, contDt); // 계약일
		IfFieldUtil.putAN(b, 98, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 100, 2, prodTypeCd); // 상품분류
		IfFieldUtil.putAN(b, 102, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putN(b, 115, 15, sumAssured); // 가입금액
		IfFieldUtil.putAN(b, 130, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 132, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 135, 8, cancelDt); // 해지일
		IfFieldUtil.putAN(b, 143, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 145, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putN(b, 158, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 161, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 169, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 209, 10, prodCd); // 상품코드
		IfFieldUtil.putAN(b, 219, 60, prodNm); // 상품명
		IfFieldUtil.putN(b, 279, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 282, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 290, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 310, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 323, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		insuredNm = IfFieldUtil.getAN(b, 0, 40);
		benefNm = IfFieldUtil.getAN(b, 40, 40);
		mainRiderCd = IfFieldUtil.getAN(b, 80, 10);
		contDt = IfFieldUtil.getN(b, 90, 8);
		payCycleCd = IfFieldUtil.getAN(b, 98, 2);
		prodTypeCd = IfFieldUtil.getAN(b, 100, 2);
		insuredJuminNo = IfFieldUtil.getAN(b, 102, 13);
		sumAssured = IfFieldUtil.getN(b, 115, 15);
		cancelReasonCd = IfFieldUtil.getAN(b, 130, 2);
		riderCnt = IfFieldUtil.getN(b, 132, 3);
		cancelDt = IfFieldUtil.getN(b, 135, 8);
		contStatCd = IfFieldUtil.getAN(b, 143, 2);
		contractorJuminNo = IfFieldUtil.getAN(b, 145, 13);
		insTermYy = IfFieldUtil.getN(b, 158, 3);
		expDt = IfFieldUtil.getN(b, 161, 8);
		contractorNm = IfFieldUtil.getAN(b, 169, 40);
		prodCd = IfFieldUtil.getAN(b, 209, 10);
		prodNm = IfFieldUtil.getAN(b, 219, 60);
		payTermYy = IfFieldUtil.getN(b, 279, 3);
		lapseDt = IfFieldUtil.getN(b, 282, 8);
		contNo = IfFieldUtil.getAN(b, 290, 20);
		premium = IfFieldUtil.getN(b, 310, 13);
		filler = IfFieldUtil.getAN(b, 323, 30);
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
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

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getProdTypeCd() {
		return prodTypeCd;
	}

	public void setProdTypeCd(String prodTypeCd) {
		this.prodTypeCd = prodTypeCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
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
		StringBuilder sb = new StringBuilder("KcisC03ReqMsg[");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("prodTypeCd=").append(prodTypeCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
