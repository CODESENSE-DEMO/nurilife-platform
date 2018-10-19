package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL01ReqMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 등록 요청 전문 (전문코드 L0100, 본문 598 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.10.27     장혜린        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  연계정보(CI)             AN    88     14
 *   4  기본주소                 AN   100    102
 *   5  설계사등록번호              AN    12    202
 *   6  소속조직                 AN    10    214
 *   7  고객명                  AN    40    224
 *   8  위촉일                  N      8    264
 *   9  설계사명                 AN    30    272
 *  10  설계사유형                AN     2    302
 *  11  전화번호                 AN    15    304
 *  12  직업코드                 AN     6    319
 *  13  외국인여부                AN     1    325
 *  14  상세주소                 AN   100    326
 *  15  생년월일                 N      8    426
 *  16  휴대폰번호                AN    15    434
 *  17  자격구분                 AN     2    449
 *  18  해촉일                  N      8    451
 *  19  교육이수여부               AN     1    459
 *  20  설계사주민번호              AN    13    460
 *  21  주민등록번호               AN    13    473
 *  22  GA코드                 AN    10    486
 *  23  이메일                  AN    60    496
 *  24  성별                   AN     1    556
 *  25  우편번호                 AN     6    557
 *  26  위반건수                 N      3    563
 *  27  고객등급                 AN     2    566
 *  28  예비                   AN    30    568
 * </pre>
 */
public class KliaL01ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "L0100";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 598;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putANOld(b, 14, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putANOld(b, 102, 100, addr1); // 기본주소
		IfFieldUtil.putANOld(b, 202, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 214, 10, orgCd); // 소속조직
		IfFieldUtil.putANOld(b, 224, 40, custNm); // 고객명
		IfFieldUtil.putN(b, 264, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 272, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 302, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 304, 15, telNo); // 전화번호
		IfFieldUtil.putANOld(b, 319, 6, jobCd); // 직업코드
		IfFieldUtil.putANOld(b, 325, 1, foreignYn); // 외국인여부
		IfFieldUtil.putANOld(b, 326, 100, addr2); // 상세주소
		IfFieldUtil.putN(b, 426, 8, birthDt); // 생년월일
		IfFieldUtil.putANOld(b, 434, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putANOld(b, 449, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putN(b, 451, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 459, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 460, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 473, 13, juminNo); // 주민등록번호
		IfFieldUtil.putANOld(b, 486, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 496, 60, email); // 이메일
		IfFieldUtil.putANOld(b, 556, 1, sexCd); // 성별
		IfFieldUtil.putANOld(b, 557, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 563, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 566, 2, custGradeCd); // 고객등급
		IfFieldUtil.putANOld(b, 568, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		ciNo = IfFieldUtil.getAN(b, 14, 88);
		addr1 = IfFieldUtil.getAN(b, 102, 100);
		agentRegNo = IfFieldUtil.getAN(b, 202, 12);
		orgCd = IfFieldUtil.getAN(b, 214, 10);
		custNm = IfFieldUtil.getAN(b, 224, 40);
		entryDt = IfFieldUtil.getN(b, 264, 8);
		agentNm = IfFieldUtil.getAN(b, 272, 30);
		agentTypeCd = IfFieldUtil.getAN(b, 302, 2);
		telNo = IfFieldUtil.getAN(b, 304, 15);
		jobCd = IfFieldUtil.getAN(b, 319, 6);
		foreignYn = IfFieldUtil.getAN(b, 325, 1);
		addr2 = IfFieldUtil.getAN(b, 326, 100);
		birthDt = IfFieldUtil.getN(b, 426, 8);
		mobileNo = IfFieldUtil.getAN(b, 434, 15);
		licenseTypeCd = IfFieldUtil.getAN(b, 449, 2);
		retireDt = IfFieldUtil.getN(b, 451, 8);
		educationYn = IfFieldUtil.getAN(b, 459, 1);
		agentJuminNo = IfFieldUtil.getAN(b, 460, 13);
		juminNo = IfFieldUtil.getAN(b, 473, 13);
		gaCd = IfFieldUtil.getAN(b, 486, 10);
		email = IfFieldUtil.getAN(b, 496, 60);
		sexCd = IfFieldUtil.getAN(b, 556, 1);
		zipCd = IfFieldUtil.getAN(b, 557, 6);
		violationCnt = IfFieldUtil.getN(b, 563, 3);
		custGradeCd = IfFieldUtil.getAN(b, 566, 2);
		filler = IfFieldUtil.getAN(b, 568, 30);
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

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getAgentTypeCd() {
		return agentTypeCd;
	}

	public void setAgentTypeCd(String agentTypeCd) {
		this.agentTypeCd = agentTypeCd;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getAgentJuminNo() {
		return agentJuminNo;
	}

	public void setAgentJuminNo(String agentJuminNo) {
		this.agentJuminNo = agentJuminNo;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL01ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
