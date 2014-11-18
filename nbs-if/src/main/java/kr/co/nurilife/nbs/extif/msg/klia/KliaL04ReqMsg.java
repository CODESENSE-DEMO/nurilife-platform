package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL04ReqMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 조회 요청 전문 (전문코드 L0400, 본문 149 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.11.10     한승우        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  설계사등록번호              AN    12      0
 *   2  교육이수여부               AN     1     12
 *   3  위반건수                 N      3     13
 *   4  설계사명                 AN    30     16
 *   5  소속조직                 AN    10     46
 *   6  해촉일                  N      8     56
 *   7  자격구분                 AN     2     64
 *   8  설계사유형                AN     2     66
 *   9  설계사주민번호              AN    13     68
 *  10  위촉일                  N      8     81
 *  11  GA코드                 AN    10     89
 *  12  예비                   AN    50     99
 * </pre>
 */
public class KliaL04ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L0400";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 149;

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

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
		IfFieldUtil.putANOld(b, 0, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 12, 1, educationYn); // 교육이수여부
		IfFieldUtil.putN(b, 13, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 16, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 46, 10, orgCd); // 소속조직
		IfFieldUtil.putN(b, 56, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 64, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 66, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 68, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putN(b, 81, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 89, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 99, 50, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		agentRegNo = IfFieldUtil.getAN(b, 0, 12);
		educationYn = IfFieldUtil.getAN(b, 12, 1);
		violationCnt = IfFieldUtil.getN(b, 13, 3);
		agentNm = IfFieldUtil.getAN(b, 16, 30);
		orgCd = IfFieldUtil.getAN(b, 46, 10);
		retireDt = IfFieldUtil.getN(b, 56, 8);
		licenseTypeCd = IfFieldUtil.getAN(b, 64, 2);
		agentTypeCd = IfFieldUtil.getAN(b, 66, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 68, 13);
		entryDt = IfFieldUtil.getN(b, 81, 8);
		gaCd = IfFieldUtil.getAN(b, 89, 10);
		filler = IfFieldUtil.getAN(b, 99, 50);
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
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

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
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

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL04ReqMsg[");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
