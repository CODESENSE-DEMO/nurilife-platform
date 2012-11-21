package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL04ResMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 조회 응답 전문 (전문코드 L0410, 본문 233 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.11.13     서준호        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  교육이수여부               AN     1    104
 *   4  설계사명                 AN    30    105
 *   5  설계사등록번호              AN    12    135
 *   6  위촉일                  N      8    147
 *   7  소속조직                 AN    10    155
 *   8  해촉일                  N      8    165
 *   9  위반건수                 N      3    173
 *  10  설계사주민번호              AN    13    176
 *  11  GA코드                 AN    10    189
 *  12  설계사유형                AN     2    199
 *  13  자격구분                 AN     2    201
 *  14  예비                   AN    30    203
 * </pre>
 */
public class KliaL04ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L0410";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 233;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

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
		IfFieldUtil.putANOld(b, 104, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 105, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 135, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putN(b, 147, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 155, 10, orgCd); // 소속조직
		IfFieldUtil.putN(b, 165, 8, retireDt); // 해촉일
		IfFieldUtil.putN(b, 173, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 176, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 189, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 199, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 201, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 203, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		educationYn = IfFieldUtil.getAN(b, 104, 1);
		agentNm = IfFieldUtil.getAN(b, 105, 30);
		agentRegNo = IfFieldUtil.getAN(b, 135, 12);
		entryDt = IfFieldUtil.getN(b, 147, 8);
		orgCd = IfFieldUtil.getAN(b, 155, 10);
		retireDt = IfFieldUtil.getN(b, 165, 8);
		violationCnt = IfFieldUtil.getN(b, 173, 3);
		agentJuminNo = IfFieldUtil.getAN(b, 176, 13);
		gaCd = IfFieldUtil.getAN(b, 189, 10);
		agentTypeCd = IfFieldUtil.getAN(b, 199, 2);
		licenseTypeCd = IfFieldUtil.getAN(b, 201, 2);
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

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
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

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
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

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL04ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
