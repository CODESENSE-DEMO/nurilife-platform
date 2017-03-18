package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL21ResMsg.java
 * @Description : [KLIA 생명보험협회] 보험금 청구 접수 공유 응답 전문 (전문코드 L2110, 본문 745 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.03.08     장혜린        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  특약수                  N      3    104
 *   4  사고내용                 AN   200    107
 *   5  사고일                  N      8    307
 *   6  청구금액                 N     13    315
 *   7  수익자명                 AN    40    328
 *   8  청구유형                 AN     2    368
 *   9  지급금액                 N     13    370
 *  10  보험기간                 N      3    383
 *  11  청구일                  N      8    386
 *  12  계약상태                 AN     2    394
 *  13  해지사유                 AN     2    396
 *  14  만기일                  N      8    398
 *  15  피보험자명                AN    40    406
 *  16  가입금액                 N     15    446
 *  17  지급일                  N      8    461
 *  18  계약자명                 AN    40    469
 *  19  납입주기                 AN     2    509
 *  20  해지일                  N      8    511
 *  21  사고장소                 AN    60    519
 *  22  상품코드                 AN    10    579
 *  23  상품명                  AN    60    589
 *  24  증권번호                 AN    20    649
 *  25  부지급사유                AN     3    669
 *  26  실효일                  N      8    672
 *  27  납입기간                 N      3    680
 *  28  청구번호                 AN    20    683
 *  29  계약일                  N      8    703
 *  30  조사여부                 AN     1    711
 *  31  계약자주민번호              AN    13    712
 *  32  예비                   AN    20    725
 * </pre>
 */
public class KliaL21ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L2110";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 745;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 청구금액 (N 13) */
	private String claimAmt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 청구유형 (AN 2) */
	private String claimTypeCd = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 만기일 (N 8) */
	private String expDt = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 가입금액 (N 15) */
	private String sumAssured = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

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
		IfFieldUtil.putN(b, 104, 3, riderCnt); // 특약수
		IfFieldUtil.putANOld(b, 107, 200, accidentCn); // 사고내용
		IfFieldUtil.putN(b, 307, 8, accidentDt); // 사고일
		IfFieldUtil.putN(b, 315, 13, claimAmt); // 청구금액
		IfFieldUtil.putANOld(b, 328, 40, benefNm); // 수익자명
		IfFieldUtil.putANOld(b, 368, 2, claimTypeCd); // 청구유형
		IfFieldUtil.putN(b, 370, 13, payAmt); // 지급금액
		IfFieldUtil.putN(b, 383, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 386, 8, claimDt); // 청구일
		IfFieldUtil.putANOld(b, 394, 2, contStatCd); // 계약상태
		IfFieldUtil.putANOld(b, 396, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putN(b, 398, 8, expDt); // 만기일
		IfFieldUtil.putANOld(b, 406, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 446, 15, sumAssured); // 가입금액
		IfFieldUtil.putN(b, 461, 8, payDt); // 지급일
		IfFieldUtil.putANOld(b, 469, 40, contractorNm); // 계약자명
		IfFieldUtil.putANOld(b, 509, 2, payCycleCd); // 납입주기
		IfFieldUtil.putN(b, 511, 8, cancelDt); // 해지일
		IfFieldUtil.putANOld(b, 519, 60, accidentPlace); // 사고장소
		IfFieldUtil.putANOld(b, 579, 10, prodCd); // 상품코드
		IfFieldUtil.putANOld(b, 589, 60, prodNm); // 상품명
		IfFieldUtil.putANOld(b, 649, 20, contNo); // 증권번호
		IfFieldUtil.putANOld(b, 669, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 672, 8, lapseDt); // 실효일
		IfFieldUtil.putN(b, 680, 3, payTermYy); // 납입기간
		IfFieldUtil.putANOld(b, 683, 20, claimNo); // 청구번호
		IfFieldUtil.putN(b, 703, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 711, 1, investYn); // 조사여부
		IfFieldUtil.putANOld(b, 712, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putANOld(b, 725, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		riderCnt = IfFieldUtil.getN(b, 104, 3);
		accidentCn = IfFieldUtil.getAN(b, 107, 200);
		accidentDt = IfFieldUtil.getN(b, 307, 8);
		claimAmt = IfFieldUtil.getN(b, 315, 13);
		benefNm = IfFieldUtil.getAN(b, 328, 40);
		claimTypeCd = IfFieldUtil.getAN(b, 368, 2);
		payAmt = IfFieldUtil.getN(b, 370, 13);
		insTermYy = IfFieldUtil.getN(b, 383, 3);
		claimDt = IfFieldUtil.getN(b, 386, 8);
		contStatCd = IfFieldUtil.getAN(b, 394, 2);
		cancelReasonCd = IfFieldUtil.getAN(b, 396, 2);
		expDt = IfFieldUtil.getN(b, 398, 8);
		insuredNm = IfFieldUtil.getAN(b, 406, 40);
		sumAssured = IfFieldUtil.getN(b, 446, 15);
		payDt = IfFieldUtil.getN(b, 461, 8);
		contractorNm = IfFieldUtil.getAN(b, 469, 40);
		payCycleCd = IfFieldUtil.getAN(b, 509, 2);
		cancelDt = IfFieldUtil.getN(b, 511, 8);
		accidentPlace = IfFieldUtil.getAN(b, 519, 60);
		prodCd = IfFieldUtil.getAN(b, 579, 10);
		prodNm = IfFieldUtil.getAN(b, 589, 60);
		contNo = IfFieldUtil.getAN(b, 649, 20);
		denyReasonCd = IfFieldUtil.getAN(b, 669, 3);
		lapseDt = IfFieldUtil.getN(b, 672, 8);
		payTermYy = IfFieldUtil.getN(b, 680, 3);
		claimNo = IfFieldUtil.getAN(b, 683, 20);
		contDt = IfFieldUtil.getN(b, 703, 8);
		investYn = IfFieldUtil.getAN(b, 711, 1);
		contractorJuminNo = IfFieldUtil.getAN(b, 712, 13);
		filler = IfFieldUtil.getAN(b, 725, 20);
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

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getClaimTypeCd() {
		return claimTypeCd;
	}

	public void setClaimTypeCd(String claimTypeCd) {
		this.claimTypeCd = claimTypeCd;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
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

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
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

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL21ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("claimAmt=").append(claimAmt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("claimTypeCd=").append(claimTypeCd).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("sumAssured=").append(sumAssured).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
