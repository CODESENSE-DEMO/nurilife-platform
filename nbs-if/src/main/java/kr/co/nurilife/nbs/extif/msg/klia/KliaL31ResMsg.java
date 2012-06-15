package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL31ResMsg.java
 * @Description : [KLIA 생명보험협회] 상품 공시정보 등록 응답 전문 (전문코드 L3110, 본문 410 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.06.20     서준호        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  대표특약코드               AN    10    104
 *   4  계약자주민번호              AN    13    114
 *   5  수익자명                 AN    40    127
 *   6  실효일                  N      8    167
 *   7  계약자명                 AN    40    175
 *   8  보험료                  N     13    215
 *   9  계약일                  N      8    228
 *  10  피보험자명                AN    40    236
 *  11  특약수                  N      3    276
 *  12  상품명                  AN    60    279
 *  13  증권번호                 AN    20    339
 *  14  가입금액                 N     15    359
 *  15  납입주기                 AN     2    374
 *  16  보험기간                 N      3    376
 *  17  납입기간                 N      3    379
 *  18  해지일                  N      8    382
 *  19  예비                   AN    20    390
 * </pre>
 */
public class KliaL31ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L3110";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 410;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 예비 (AN 20) */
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
		IfFieldUtil.putANOld(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putANOld(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putANOld(b, 104, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putANOld(b, 114, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putANOld(b, 127, 40, benefNm); // 수익자명
		IfFieldUtil.putN(b, 167, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 175, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 215, 13, premium); // 보험료
		IfFieldUtil.putN(b, 228, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 236, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 276, 3, riderCnt); // 특약수
		IfFieldUtil.putANOld(b, 279, 60, prodNm); // 상품명
		IfFieldUtil.putANOld(b, 339, 20, contNo); // 증권번호
		IfFieldUtil.putN(b, 359, 15, sumAssured); // 가입금액
		IfFieldUtil.putANOld(b, 374, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 376, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 379, 3, payTermYy); // 납입기간
		IfFieldUtil.putN(b, 382, 8, cancelDt); // 해지일
		IfFieldUtil.putANOld(b, 390, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		mainRiderCd = IfFieldUtil.getAN(b, 104, 10);
		contractorJuminNo = IfFieldUtil.getAN(b, 114, 13);
		benefNm = IfFieldUtil.getAN(b, 127, 40);
		lapseDt = IfFieldUtil.getN(b, 167, 8);
		contractorNm = IfFieldUtil.getAN(b, 175, 40);
		premium = IfFieldUtil.getN(b, 215, 13);
		contDt = IfFieldUtil.getN(b, 228, 8);
		insuredNm = IfFieldUtil.getAN(b, 236, 40);
		riderCnt = IfFieldUtil.getN(b, 276, 3);
		prodNm = IfFieldUtil.getAN(b, 279, 60);
		contNo = IfFieldUtil.getAN(b, 339, 20);
		sumAssured = IfFieldUtil.getN(b, 359, 15);
		payCycleCd = IfFieldUtil.getAN(b, 374, 2);
		insTermYy = IfFieldUtil.getN(b, 376, 3);
		payTermYy = IfFieldUtil.getN(b, 379, 3);
		cancelDt = IfFieldUtil.getN(b, 382, 8);
		filler = IfFieldUtil.getAN(b, 390, 20);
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

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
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

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL31ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
