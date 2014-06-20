package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL03ResMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 해촉 응답 전문 (전문코드 L0310, 본문 233 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.06.28     최동욱        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  설계사명                 AN    30    104
 *   4  위반건수                 N      3    134
 *   5  설계사등록번호              AN    12    137
 *   6  자격구분                 AN     2    149
 *   7  설계사주민번호              AN    13    151
 *   8  위촉일                  N      8    164
 *   9  설계사유형                AN     2    172
 *  10  교육이수여부               AN     1    174
 *  11  GA코드                 AN    10    175
 *  12  소속조직                 AN    10    185
 *  13  해촉일                  N      8    195
 *  14  예비                   AN    30    203
 * </pre>
 */
public class KliaL03ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L0310";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 233;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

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
		IfFieldUtil.putANOld(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putANOld(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putANOld(b, 104, 30, agentNm); // 설계사명
		IfFieldUtil.putN(b, 134, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 137, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 149, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 151, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putN(b, 164, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 172, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 174, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 175, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 185, 10, orgCd); // 소속조직
		IfFieldUtil.putN(b, 195, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 203, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		agentNm = IfFieldUtil.getAN(b, 104, 30);
		violationCnt = IfFieldUtil.getN(b, 134, 3);
		agentRegNo = IfFieldUtil.getAN(b, 137, 12);
		licenseTypeCd = IfFieldUtil.getAN(b, 149, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 151, 13);
		entryDt = IfFieldUtil.getN(b, 164, 8);
		agentTypeCd = IfFieldUtil.getAN(b, 172, 2);
		educationYn = IfFieldUtil.getAN(b, 174, 1);
		gaCd = IfFieldUtil.getAN(b, 175, 10);
		orgCd = IfFieldUtil.getAN(b, 185, 10);
		retireDt = IfFieldUtil.getN(b, 195, 8);
		filler = IfFieldUtil.getAN(b, 203, 30);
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

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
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

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL03ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
