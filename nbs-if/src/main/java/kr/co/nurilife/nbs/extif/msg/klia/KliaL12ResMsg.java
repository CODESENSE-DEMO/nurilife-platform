package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL12ResMsg.java
 * @Description : [KLIA 생명보험협회] 계약 이첩 응답 전문 (전문코드 L1210, 본문 364 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.06.06     박지영        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  납입기간                 N      3    104
 *   4  소속조직                 AN    10    107
 *   5  해지사유                 AN     2    117
 *   6  설계사등록번호              AN    12    119
 *   7  설계사명                 AN    30    131
 *   8  설계사주민번호              AN    13    161
 *   9  GA코드                 AN    10    174
 *  10  위촉일                  N      8    184
 *  11  계약일                  N      8    192
 *  12  대표특약코드               AN    10    200
 *  13  실효일                  N      8    210
 *  14  수익자명                 AN    40    218
 *  15  상품코드                 AN    10    258
 *  16  피보험자명                AN    40    268
 *  17  보험료                  N     13    308
 *  18  해촉일                  N      8    321
 *  19  계약자주민번호              AN    13    329
 *  20  계약상태                 AN     2    342
 *  21  예비                   AN    20    344
 * </pre>
 */
public class KliaL12ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L1210";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 364;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 납입기간 (N 3) */
	private String payTermYy = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 해지사유 (AN 2) */
	private String cancelReasonCd = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 계약일 (N 8) */
	private String contDt = "";

	/** 대표특약코드 (AN 10) */
	private String mainRiderCd = "";

	/** 실효일 (N 8) */
	private String lapseDt = "";

	/** 수익자명 (AN 40) */
	private String benefNm = "";

	/** 상품코드 (AN 10) */
	private String prodCd = "";

	/** 피보험자명 (AN 40) */
	private String insuredNm = "";

	/** 보험료 (N 13) */
	private String premium = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 계약자주민번호 (AN 13) */
	private String contractorJuminNo = "";

	/** 계약상태 (AN 2) */
	private String contStatCd = "";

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
		IfFieldUtil.putN(b, 104, 3, payTermYy); // 납입기간
		IfFieldUtil.putANOld(b, 107, 10, orgCd); // 소속조직
		IfFieldUtil.putANOld(b, 117, 2, cancelReasonCd); // 해지사유
		IfFieldUtil.putANOld(b, 119, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 131, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 161, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 174, 10, gaCd); // GA코드
		IfFieldUtil.putN(b, 184, 8, entryDt); // 위촉일
		IfFieldUtil.putN(b, 192, 8, contDt); // 계약일
		IfFieldUtil.putANOld(b, 200, 10, mainRiderCd); // 대표특약코드
		IfFieldUtil.putN(b, 210, 8, lapseDt); // 실효일
		IfFieldUtil.putANOld(b, 218, 40, benefNm); // 수익자명
		IfFieldUtil.putANOld(b, 258, 10, prodCd); // 상품코드
		IfFieldUtil.putANOld(b, 268, 40, insuredNm); // 피보험자명
		IfFieldUtil.putN(b, 308, 13, premium); // 보험료
		IfFieldUtil.putN(b, 321, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 329, 13, contractorJuminNo); // 계약자주민번호
		IfFieldUtil.putANOld(b, 342, 2, contStatCd); // 계약상태
		IfFieldUtil.putANOld(b, 344, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		payTermYy = IfFieldUtil.getN(b, 104, 3);
		orgCd = IfFieldUtil.getAN(b, 107, 10);
		cancelReasonCd = IfFieldUtil.getAN(b, 117, 2);
		agentRegNo = IfFieldUtil.getAN(b, 119, 12);
		agentNm = IfFieldUtil.getAN(b, 131, 30);
		agentJuminNo = IfFieldUtil.getAN(b, 161, 13);
		gaCd = IfFieldUtil.getAN(b, 174, 10);
		entryDt = IfFieldUtil.getN(b, 184, 8);
		contDt = IfFieldUtil.getN(b, 192, 8);
		mainRiderCd = IfFieldUtil.getAN(b, 200, 10);
		lapseDt = IfFieldUtil.getN(b, 210, 8);
		benefNm = IfFieldUtil.getAN(b, 218, 40);
		prodCd = IfFieldUtil.getAN(b, 258, 10);
		insuredNm = IfFieldUtil.getAN(b, 268, 40);
		premium = IfFieldUtil.getN(b, 308, 13);
		retireDt = IfFieldUtil.getN(b, 321, 8);
		contractorJuminNo = IfFieldUtil.getAN(b, 329, 13);
		contStatCd = IfFieldUtil.getAN(b, 342, 2);
		filler = IfFieldUtil.getAN(b, 344, 20);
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

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getCancelReasonCd() {
		return cancelReasonCd;
	}

	public void setCancelReasonCd(String cancelReasonCd) {
		this.cancelReasonCd = cancelReasonCd;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getAgentJuminNo() {
		return agentJuminNo;
	}

	public void setAgentJuminNo(String agentJuminNo) {
		this.agentJuminNo = agentJuminNo;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getMainRiderCd() {
		return mainRiderCd;
	}

	public void setMainRiderCd(String mainRiderCd) {
		this.mainRiderCd = mainRiderCd;
	}

	public String getLapseDt() {
		return lapseDt;
	}

	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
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

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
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

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL12ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("payTermYy=").append(payTermYy).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("cancelReasonCd=").append(cancelReasonCd).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("contDt=").append(contDt).append(", ");
		sb.append("mainRiderCd=").append(mainRiderCd).append(", ");
		sb.append("lapseDt=").append(lapseDt).append(", ");
		sb.append("benefNm=").append(benefNm).append(", ");
		sb.append("prodCd=").append(prodCd).append(", ");
		sb.append("insuredNm=").append(insuredNm).append(", ");
		sb.append("premium=").append(premium).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("contractorJuminNo=").append(contractorJuminNo).append(", ");
		sb.append("contStatCd=").append(contStatCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
