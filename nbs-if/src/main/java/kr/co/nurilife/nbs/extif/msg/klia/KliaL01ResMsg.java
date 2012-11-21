package kr.co.nurilife.nbs.extif.msg.klia;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KliaL01ResMsg.java
 * @Description : [KLIA 생명보험협회] 모집인 등록 응답 전문 (전문코드 L0110, 본문 678 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.11.26     임재현        최초생성
 * @ 2013.08.12     윤태식        협회 전문 개정 (구 패딩 유틸 사용 유지)
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  직업코드                 AN     6    104
 *   4  자격구분                 AN     2    110
 *   5  주민등록번호               AN    13    112
 *   6  설계사주민번호              AN    13    125
 *   7  연계정보(CI)             AN    88    138
 *   8  교육이수여부               AN     1    226
 *   9  외국인여부                AN     1    227
 *  10  고객등급                 AN     2    228
 *  11  위반건수                 N      3    230
 *  12  기본주소                 AN   100    233
 *  13  해촉일                  N      8    333
 *  14  휴대폰번호                AN    15    341
 *  15  설계사명                 AN    30    356
 *  16  성별                   AN     1    386
 *  17  위촉일                  N      8    387
 *  18  이메일                  AN    60    395
 *  19  상세주소                 AN   100    455
 *  20  GA코드                 AN    10    555
 *  21  우편번호                 AN     6    565
 *  22  생년월일                 N      8    571
 *  23  소속조직                 AN    10    579
 *  24  설계사유형                AN     2    589
 *  25  설계사등록번호              AN    12    591
 *  26  고객명                  AN    40    603
 *  27  전화번호                 AN    15    643
 *  28  예비                   AN    20    658
 * </pre>
 */
public class KliaL01ResMsg extends IfMsgBase {

	public static final String MSG_CD = "L0110";
	public static final String INST_CD = "520";
	public static final int BODY_LEN = 678;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 자격구분 (AN 2) */
	private String licenseTypeCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 설계사주민번호 (AN 13) */
	private String agentJuminNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 교육이수여부 (AN 1) */
	private String educationYn = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 위반건수 (N 3) */
	private String violationCnt = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 해촉일 (N 8) */
	private String retireDt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 설계사명 (AN 30) */
	private String agentNm = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 위촉일 (N 8) */
	private String entryDt = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** GA코드 (AN 10) */
	private String gaCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 소속조직 (AN 10) */
	private String orgCd = "";

	/** 설계사유형 (AN 2) */
	private String agentTypeCd = "";

	/** 설계사등록번호 (AN 12) */
	private String agentRegNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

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
		IfFieldUtil.putANOld(b, 104, 6, jobCd); // 직업코드
		IfFieldUtil.putANOld(b, 110, 2, licenseTypeCd); // 자격구분
		IfFieldUtil.putANOld(b, 112, 13, juminNo); // 주민등록번호
		IfFieldUtil.putANOld(b, 125, 13, agentJuminNo); // 설계사주민번호
		IfFieldUtil.putANOld(b, 138, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putANOld(b, 226, 1, educationYn); // 교육이수여부
		IfFieldUtil.putANOld(b, 227, 1, foreignYn); // 외국인여부
		IfFieldUtil.putANOld(b, 228, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 230, 3, violationCnt); // 위반건수
		IfFieldUtil.putANOld(b, 233, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 333, 8, retireDt); // 해촉일
		IfFieldUtil.putANOld(b, 341, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putANOld(b, 356, 30, agentNm); // 설계사명
		IfFieldUtil.putANOld(b, 386, 1, sexCd); // 성별
		IfFieldUtil.putN(b, 387, 8, entryDt); // 위촉일
		IfFieldUtil.putANOld(b, 395, 60, email); // 이메일
		IfFieldUtil.putANOld(b, 455, 100, addr2); // 상세주소
		IfFieldUtil.putANOld(b, 555, 10, gaCd); // GA코드
		IfFieldUtil.putANOld(b, 565, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 571, 8, birthDt); // 생년월일
		IfFieldUtil.putANOld(b, 579, 10, orgCd); // 소속조직
		IfFieldUtil.putANOld(b, 589, 2, agentTypeCd); // 설계사유형
		IfFieldUtil.putANOld(b, 591, 12, agentRegNo); // 설계사등록번호
		IfFieldUtil.putANOld(b, 603, 40, custNm); // 고객명
		IfFieldUtil.putANOld(b, 643, 15, telNo); // 전화번호
		IfFieldUtil.putANOld(b, 658, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		jobCd = IfFieldUtil.getAN(b, 104, 6);
		licenseTypeCd = IfFieldUtil.getAN(b, 110, 2);
		juminNo = IfFieldUtil.getAN(b, 112, 13);
		agentJuminNo = IfFieldUtil.getAN(b, 125, 13);
		ciNo = IfFieldUtil.getAN(b, 138, 88);
		educationYn = IfFieldUtil.getAN(b, 226, 1);
		foreignYn = IfFieldUtil.getAN(b, 227, 1);
		custGradeCd = IfFieldUtil.getAN(b, 228, 2);
		violationCnt = IfFieldUtil.getN(b, 230, 3);
		addr1 = IfFieldUtil.getAN(b, 233, 100);
		retireDt = IfFieldUtil.getN(b, 333, 8);
		mobileNo = IfFieldUtil.getAN(b, 341, 15);
		agentNm = IfFieldUtil.getAN(b, 356, 30);
		sexCd = IfFieldUtil.getAN(b, 386, 1);
		entryDt = IfFieldUtil.getN(b, 387, 8);
		email = IfFieldUtil.getAN(b, 395, 60);
		addr2 = IfFieldUtil.getAN(b, 455, 100);
		gaCd = IfFieldUtil.getAN(b, 555, 10);
		zipCd = IfFieldUtil.getAN(b, 565, 6);
		birthDt = IfFieldUtil.getN(b, 571, 8);
		orgCd = IfFieldUtil.getAN(b, 579, 10);
		agentTypeCd = IfFieldUtil.getAN(b, 589, 2);
		agentRegNo = IfFieldUtil.getAN(b, 591, 12);
		custNm = IfFieldUtil.getAN(b, 603, 40);
		telNo = IfFieldUtil.getAN(b, 643, 15);
		filler = IfFieldUtil.getAN(b, 658, 20);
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

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getLicenseTypeCd() {
		return licenseTypeCd;
	}

	public void setLicenseTypeCd(String licenseTypeCd) {
		this.licenseTypeCd = licenseTypeCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getAgentJuminNo() {
		return agentJuminNo;
	}

	public void setAgentJuminNo(String agentJuminNo) {
		this.agentJuminNo = agentJuminNo;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getEducationYn() {
		return educationYn;
	}

	public void setEducationYn(String educationYn) {
		this.educationYn = educationYn;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getViolationCnt() {
		return violationCnt;
	}

	public void setViolationCnt(String violationCnt) {
		this.violationCnt = violationCnt;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getRetireDt() {
		return retireDt;
	}

	public void setRetireDt(String retireDt) {
		this.retireDt = retireDt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getEntryDt() {
		return entryDt;
	}

	public void setEntryDt(String entryDt) {
		this.entryDt = entryDt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getGaCd() {
		return gaCd;
	}

	public void setGaCd(String gaCd) {
		this.gaCd = gaCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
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

	public String getAgentRegNo() {
		return agentRegNo;
	}

	public void setAgentRegNo(String agentRegNo) {
		this.agentRegNo = agentRegNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KliaL01ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("licenseTypeCd=").append(licenseTypeCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("agentJuminNo=").append(agentJuminNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("educationYn=").append(educationYn).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("violationCnt=").append(violationCnt).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("retireDt=").append(retireDt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("agentNm=").append(agentNm).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("entryDt=").append(entryDt).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("gaCd=").append(gaCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("orgCd=").append(orgCd).append(", ");
		sb.append("agentTypeCd=").append(agentTypeCd).append(", ");
		sb.append("agentRegNo=").append(agentRegNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
