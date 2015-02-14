package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL02ResMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 변경 응답 전문 (전문코드 L0210, 본문 237 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.02.24     임재현        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  소속조직                 AN    10    118
 *   6  위반건수                 N      3    128
 *   7  설계사등록번호              AN    12    131
 *   8  해촉일                  N      8    143
 *   9  GA코드                 AN    10    151
 *  10  교육이수여부               AN     1    161
 *  11  설계사명                 AN    30    162
 *  12  자격구분                 AN     2    192
 *  13  설계사주민번호              AN    13    194
 *  14  위촉일                  N      8    207
 *  15  설계사유형                AN     2    215
 *  16  예비                   AN    20    217
 * </pre>
 */
public class KliaL02ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L0210";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 237;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putANOld(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putANOld(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putANOld(b, 118, 10, orgCd); // 소속조직
		IfFieldUtil.putN(b, 128, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 131, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putN(b, 143, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 151, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 161, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 162, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 192, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 194, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putN(b, 207, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 215, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 217, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		orgCd = IfFieldUtil.getAN(b, 118, 10);
		violationCnt = IfFieldUtil.getN(b, 128, 3);
		agentRegNo = IfFieldUtil.getAN(b, 131, 12);
		retireDt = IfFieldUtil.getN(b, 143, 8);
		gaCd = IfFieldUtil.getAN(b, 151, 10);
		educationYn = IfFieldUtil.getAN(b, 161, 1);
		agentNm = IfFieldUtil.getAN(b, 162, 30);
		licenseTypeCd = IfFieldUtil.getAN(b, 192, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 194, 13);
		entryDt = IfFieldUtil.getN(b, 207, 8);
		agentTypeCd = IfFieldUtil.getAN(b, 215, 2);
		filler = IfFieldUtil.getAN(b, 217, 20);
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

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getAgentJuminNo() {
		return agentJuminNo;
	}

	public void setAgentJuminNo(String agentJuminNo) {
		this.agentJuminNo = agentJuminNo;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL02ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
