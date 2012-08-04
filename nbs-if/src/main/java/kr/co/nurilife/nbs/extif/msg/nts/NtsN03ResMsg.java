package kr.co.nurilife.nbs.extif.msg.nts;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : NtsN03ResMsg.java
 * @Description : [NTS 국세청] 해약환급금 이자소득 지급명세 응답 전문 (전문코드 N0310, 본문 527 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.08.25     이정민        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  상품명                  AN    60    104
 *   4  계약자명                 AN    40    164
 *   5  피보험자주민번호             AN    13    204
 *   6  계약상태                 AN     2    217
 *   7  특약수                  N      3    219
 *   8  지방소득세                N     13    222
 *   9  상세주소                 AN   100    235
 *  10  납입주기                 AN     2    335
 *  11  주민등록번호               AN    13    337
 *  12  대표특약코드               AN    10    350
 *  13  증권번호                 AN    20    360
 *  14  외국인여부                AN     1    380
 *  15  귀속년도                 N      4    381
 *  16  직업코드                 AN     6    385
 *  17  공제대상금액               N     13    391
 *  18  실효일                  N      8    404
 *  19  휴대폰번호                AN    15    412
 *  20  예비                   AN   100    427
 * </pre>
 */
public class NtsN03ResMsg extends IfMsgBase {

	public static final String MSG_CD = "N0310";
	public static final String INST_CD = "540";
	public static final int BODY_LEN = 527;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 상품명 (AN 60) */
	private String prodNm = "";

	/** 계약자명 (AN 40) */
	private String contractorNm = "";

	/** 피보험자주민번호 (AN 13) */
	private String insuredJuminNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

	/** 특약수 (N 3) */
	private String riderCnt = "";

	/** 지방소득세 (N 13) */
	private String localTaxAmt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 납입주기 (AN 2) */
	private String payCycleCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 증권번호 (AN 20) */
	private String contNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 귀속년도 (N 4) */
	private String taxYear = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 공제대상금액 (N 13) */
	private String deductAmt = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 104, 60, prodNm); // 상품명
		IfFieldUtil.putAN(b, 164, 40, contractorNm); // 계약자명
		IfFieldUtil.putAN(b, 204, 13, insuredJuminNo); // 피보험자주민번호
		IfFieldUtil.putAN(b, 217, 2, contStatCd); // 계약상태
		IfFieldUtil.putN(b, 219, 3, riderCnt); // 특약수
		IfFieldUtil.putN(b, 222, 13, localTaxAmt); // 지방소득세
		IfFieldUtil.putAN(b, 235, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 335, 2, payCycleCd); // 납입주기
		IfFieldUtil.putAN(b, 337, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 350, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putAN(b, 360, 20, contNo); // 증권번호
		IfFieldUtil.putAN(b, 380, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 381, 4, taxYear); // 귀속년도
		IfFieldUtil.putAN(b, 385, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 391, 13, deductAmt); // 공제대상금액
		IfFieldUtil.putN(b, 404, 8, lapseDt); // 실효일
		IfFieldUtil.putAN(b, 412, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 427, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		prodNm = IfFieldUtil.getAN(b, 104, 60);
		contractorNm = IfFieldUtil.getAN(b, 164, 40);
		insuredJuminNo = IfFieldUtil.getAN(b, 204, 13);
		contStatCd = IfFieldUtil.getAN(b, 217, 2);
		riderCnt = IfFieldUtil.getN(b, 219, 3);
		localTaxAmt = IfFieldUtil.getN(b, 222, 13);
		addr2 = IfFieldUtil.getAN(b, 235, 100);
		payCycleCd = IfFieldUtil.getAN(b, 335, 2);
		juminNo = IfFieldUtil.getAN(b, 337, 13);
		mainRiderCd = IfFieldUtil.getAN(b, 350, 10);
		contNo = IfFieldUtil.getAN(b, 360, 20);
		foreignYn = IfFieldUtil.getAN(b, 380, 1);
		taxYear = IfFieldUtil.getN(b, 381, 4);
		jobCd = IfFieldUtil.getAN(b, 385, 6);
		deductAmt = IfFieldUtil.getN(b, 391, 13);
		lapseDt = IfFieldUtil.getN(b, 404, 8);
		mobileNo = IfFieldUtil.getAN(b, 412, 15);
		filler = IfFieldUtil.getAN(b, 427, 100);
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

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getContractorNm() {
		return contractorNm;
	}

	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	public String getInsuredJuminNo() {
		return insuredJuminNo;
	}

	public void setInsuredJuminNo(String insuredJuminNo) {
		this.insuredJuminNo = insuredJuminNo;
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

	public String getLocalTaxAmt() {
		return localTaxAmt;
	}

	public void setLocalTaxAmt(String localTaxAmt) {
		this.localTaxAmt = localTaxAmt;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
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

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(String taxYear) {
		this.taxYear = taxYear;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getDeductAmt() {
		return deductAmt;
	}

	public void setDeductAmt(String deductAmt) {
		this.deductAmt = deductAmt;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("NtsN03ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("prodNm=").append(prodNm).append(", ");
		sb.append("contractorNm=").append(contractorNm).append(", ");
		sb.append("insuredJuminNo=").append(insuredJuminNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("riderCnt=").append(riderCnt).append(", ");
		sb.append("localTaxAmt=").append(localTaxAmt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("payCycleCd=").append(payCycleCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("contNo=").append(contNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("taxYear=").append(taxYear).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("deductAmt=").append(deductAmt).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
