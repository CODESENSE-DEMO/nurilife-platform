package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL03ReqMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 해촉 요청 전문 (전문코드 L0300, 본문 129 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.12.24     장혜린        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  위촉일                  N      8      0
 *   2  설계사등록번호              AN    12      8
 *   3  위반건수                 N      3     20
 *   4  해촉일                  N      8     23
 *   5  설계사주민번호              AN    13     31
 *   6  GA코드                 AN    10     44
 *   7  설계사명                 AN    30     54
 *   8  자격구분                 AN     2     84
 *   9  소속조직                 AN    10     86
 *  10  교육이수여부               AN     1     96
 *  11  설계사유형                AN     2     97
 *  12  예비                   AN    30     99
 * </pre>
 */
public class KliaL03ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L0300";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 129;

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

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
		IfFieldUtil.putN(b, 0, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 8, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putN(b, 20, 3, violationCnt); // 위반건수
		IfFieldUtil.putN(b, 23, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 31, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 44, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 54, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 84, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 86, 10, orgCd); // 소속조직
		IfFieldUtil.putANOld(b, 96, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 97, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 99, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		entryDt = IfFieldUtil.getN(b, 0, 8);
		agentRegNo = IfFieldUtil.getAN(b, 8, 12);
		violationCnt = IfFieldUtil.getN(b, 20, 3);
		retireDt = IfFieldUtil.getN(b, 23, 8);
		agentJuminNo = IfFieldUtil.getAN(b, 31, 13);
		gaCd = IfFieldUtil.getAN(b, 44, 10);
		agentNm = IfFieldUtil.getAN(b, 54, 30);
		licenseTypeCd = IfFieldUtil.getAN(b, 84, 2);
		orgCd = IfFieldUtil.getAN(b, 86, 10);
		educationYn = IfFieldUtil.getAN(b, 96, 1);
		agentTypeCd = IfFieldUtil.getAN(b, 97, 2);
		filler = IfFieldUtil.getAN(b, 99, 30);
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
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

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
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
		StringBuilder sb = new StringBuilder("KliaL03ReqMsg[");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
