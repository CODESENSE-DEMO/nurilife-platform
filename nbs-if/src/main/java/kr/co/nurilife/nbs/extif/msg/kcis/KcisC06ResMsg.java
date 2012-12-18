package kr.co.nurilife.nbs.extif.msg.kcis;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KcisC06ResMsg.java
 * @Description : [KCIS 한국신용정보원] 보험금 지급정보 등록 응답 전문 (전문코드 C0610, 본문 785 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.12.15     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  이메일                  AN    60    104
 *   4  해지일                  N      8    164
 *   5  지급일                  N      8    172
 *   6  부지급사유                AN     3    180
 *   7  특약수                  N      3    183
 *   8  실효일                  N      8    186
 *   9  증권번호                 AN    20    194
 *  10  성별                   AN     1    214
 *  11  계약상태                 AN     2    215
 *  12  우편번호                 AN     6    217
 *  13  계약자주민번호              AN    13    223
 *  14  고객명                  AN    40    236
 *  15  고객등급                 AN     2    276
 *  16  해지사유                 AN     2    278
 *  17  사고내용                 AN   200    280
 *  18  생년월일                 N      8    480
 *  19  납입기간                 N      3    488
 *  20  대표특약코드               AN    10    491
 *  21  피보험자주민번호             AN    13    501
 *  22  피보험자명                AN    40    514
 *  23  사고장소                 AN    60    554
 *  24  사고일                  N      8    614
 *  25  청구번호                 AN    20    622
 *  26  외국인여부                AN     1    642
 *  27  납입주기                 AN     2    643
 *  28  주민등록번호               AN    13    645
 *  29  계약자명                 AN    40    658
 *  30  보험료                  N     13    698
 *  31  휴대폰번호                AN    15    711
 *  32  전화번호                 AN    15    726
 *  33  보험기간                 N      3    741
 *  34  지급금액                 N     13    744
 *  35  만기일                  N      8    757
 *  36  예비                   AN    20    765
 * </pre>
 */
public class KcisC06ResMsg extends IfMsgBase {

	public static final String MSG_CD = "C0610";
	public static final String INST_CD = "510";
	public static final int BODY_LEN = 785;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 해지일 (N 8) */
	private String cancelDt = "";

	/** 지급일 (N 8) */
	private String payDt = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 사고내용 (AN 200) */
	private String accidentCn = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 보험기간 (N 3) */
	private String insTermYy = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 만기일 (N 8) */
	private String expDt = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 60, email); // 이메일
		IfFieldUtil.putN(b, 164, 8, cancelDt); // 해지일
		IfFieldUtil.putN(b, 172, 8, payDt); // 지급일
		IfFieldUtil.putAN(b, 180, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putN(b, 183, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 186, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 194, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 214, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 215, 2, contStatCd); // 계약상태
		IfFieldUtil.putAN(b, 217, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 223, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putAN(b, 236, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 276, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 278, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putAN(b, 280, 200, accidentCn); // 사고내용
		IfFieldUtil.putN(b, 480, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 488, 3, payTermYy); // 납입기간
		IfFieldUtil.putAN(b, 491, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 501, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 514, 40, insuredNm); // 피보험자명
		IfFieldUtil.putAN(b, 554, 60, accidentPlace); // 사고장소
		IfFieldUtil.putN(b, 614, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 622, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 642, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 643, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 645, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 658, 40, contractorNm); // 계약자명
		IfFieldUtil.putN(b, 698, 13, premium); // 보험료
		IfFieldUtil.putAN(b, 711, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 726, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 741, 3, insTermYy); // 보험기간
		IfFieldUtil.putN(b, 744, 13, payAmt); // 지급금액
		IfFieldUtil.putN(b, 757, 8, expDt); // 만기일
		IfFieldUtil.putAN(b, 765, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		email = IfFieldUtil.getAN(b, 104, 60);
		cancelDt = IfFieldUtil.getN(b, 164, 8);
		payDt = IfFieldUtil.getN(b, 172, 8);
		denyReasonCd = IfFieldUtil.getAN(b, 180, 3);
		riderCnt = IfFieldUtil.getN(b, 183, 3);
		lapseDt = IfFieldUtil.getN(b, 186, 8);
		contNo = IfFieldUtil.getAN(b, 194, 20);
		sexCd = IfFieldUtil.getAN(b, 214, 1);
		contStatCd = IfFieldUtil.getAN(b, 215, 2);
		zipCd = IfFieldUtil.getAN(b, 217, 6);
		contractorJuminNo = IfFieldUtil.getAN(b, 223, 13);
		custNm = IfFieldUtil.getAN(b, 236, 40);
		custGradeCd = IfFieldUtil.getAN(b, 276, 2);
		cancelReasonCd = IfFieldUtil.getAN(b, 278, 2);
		accidentCn = IfFieldUtil.getAN(b, 280, 200);
		birthDt = IfFieldUtil.getN(b, 480, 8);
		payTermYy = IfFieldUtil.getN(b, 488, 3);
		mainRiderCd = IfFieldUtil.getAN(b, 491, 10);
		insuredJuminNo = IfFieldUtil.getAN(b, 501, 13);
		insuredNm = IfFieldUtil.getAN(b, 514, 40);
		accidentPlace = IfFieldUtil.getAN(b, 554, 60);
		accidentDt = IfFieldUtil.getN(b, 614, 8);
		claimNo = IfFieldUtil.getAN(b, 622, 20);
		foreignYn = IfFieldUtil.getAN(b, 642, 1);
		payCycleCd = IfFieldUtil.getAN(b, 643, 2);
		juminNo = IfFieldUtil.getAN(b, 645, 13);
		contractorNm = IfFieldUtil.getAN(b, 658, 40);
		premium = IfFieldUtil.getN(b, 698, 13);
		mobileNo = IfFieldUtil.getAN(b, 711, 15);
		telNo = IfFieldUtil.getAN(b, 726, 15);
		insTermYy = IfFieldUtil.getN(b, 741, 3);
		payAmt = IfFieldUtil.getN(b, 744, 13);
		expDt = IfFieldUtil.getN(b, 757, 8);
		filler = IfFieldUtil.getAN(b, 765, 20);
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCancelDt() {
		return cancelDt;
	}

	public void setCancelDt(String cancelDt) {
		this.cancelDt = cancelDt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getRiderCnt() {
		return riderCnt;
	}

	public void setRiderCnt(String riderCnt) {
		this.riderCnt = riderCnt;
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

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getContStatCd() {
		return contStatCd;
	}

	public void setContStatCd(String contStatCd) {
		this.contStatCd = contStatCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getContractorJuminNo() {
		return contractorJuminNo;
	}

	public void setContractorJuminNo(String contractorJuminNo) {
		this.contractorJuminNo = contractorJuminNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getAccidentCn() {
		return accidentCn;
	}

	public void setAccidentCn(String accidentCn) {
		this.accidentCn = accidentCn;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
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

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KcisC06ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("cancelDt=").append(cancelDt).append(", ");
		sb.append("payDt=").append(payDt).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("accidentCn=").append(accidentCn).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("insTermYy=").append(insTermYy).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("expDt=").append(expDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
