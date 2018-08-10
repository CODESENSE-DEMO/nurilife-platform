package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL02ReqMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 변경 요청 전문 (전문코드 L0200, 본문 213 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.08.12     신미경        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  위반건수                 N      3     14
 *   4  교육이수여부               AN     1     17
 *   5  소속조직                 AN    10     18
 *   6  설계사유형                AN     2     28
 *   7  설계사주민번호              AN    13     30
 *   8  설계사명                 AN    30     43
 *   9  설계사등록번호              AN    12     73
 *  10  해촉일                  N      8     85
 *  11  자격구분                 AN     2     93
 *  12  위촉일                  N      8     95
 *  13  GA코드                 AN    10    103
 *  14  예비                   AN   100    113
 * </pre>
 */
public class KliaL02ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L0200";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 213;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putN(b, 14, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 17, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 18, 10, orgCd); // 소속조직
		IfFieldUtil.putANOld(b, 28, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 30, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 43, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 73, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putN(b, 85, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 93, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putN(b, 95, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 103, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 113, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		violationCnt = IfFieldUtil.getN(b, 14, 3);
		educationYn = IfFieldUtil.getAN(b, 17, 1);
		orgCd = IfFieldUtil.getAN(b, 18, 10);
		agentTypeCd = IfFieldUtil.getAN(b, 28, 2);
		agentJuminNo = IfFieldUtil.getAN(b, 30, 13);
		agentNm = IfFieldUtil.getAN(b, 43, 30);
		agentRegNo = IfFieldUtil.getAN(b, 73, 12);
		retireDt = IfFieldUtil.getN(b, 85, 8);
		licenseTypeCd = IfFieldUtil.getAN(b, 93, 2);
		entryDt = IfFieldUtil.getN(b, 95, 8);
		gaCd = IfFieldUtil.getAN(b, 103, 10);
		filler = IfFieldUtil.getAN(b, 113, 100);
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

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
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
		StringBuilder sb = new StringBuilder("KliaL02ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
