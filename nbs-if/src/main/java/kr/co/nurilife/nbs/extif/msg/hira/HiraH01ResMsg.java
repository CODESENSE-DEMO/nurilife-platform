package kr.co.nurilife.nbs.extif.msg.hira;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : HiraH01ResMsg.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 실손 청구서 수신 응답 전문 (전문코드 H0110, 본문 611 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2019.06.19     권혁진        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  처리결과코드               AN     4      0
 *   2  처리결과메시지              AN   100      4
 *   3  지급금액                 N     13    104
 *   4  이메일                  AN    60    117
 *   5  기본주소                 AN   100    177
 *   6  청구번호                 AN    20    277
 *   7  우편번호                 AN     6    297
 *   8  청구일                  N      8    303
 *   9  연계정보(CI)             AN    88    311
 *  10  고객명                  AN    40    399
 *  11  사고장소                 AN    60    439
 *  12  급여본인부담금              N     13    499
 *  13  조사여부                 AN     1    512
 *  14  부지급사유                AN     3    513
 *  15  성별                   AN     1    516
 *  16  직업코드                 AN     6    517
 *  17  주민등록번호               AN    13    523
 *  18  외국인여부                AN     1    536
 *  19  부상병코드                AN     6    537
 *  20  진료과목                 AN     2    543
 *  21  약제비                  N     13    545
 *  22  휴대폰번호                AN    15    558
 *  23  사고일                  N      8    573
 *  24  예비                   AN    30    581
 * </pre>
 */
public class HiraH01ResMsg extends IfMsgBase {

	public static final String MSG_CD = "H0110";
	public static final String INST_CD = "530";
	public static final int BODY_LEN = 611;

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 지급금액 (N 13) */
	private String payAmt = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 청구번호 (AN 20) */
	private String claimNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 청구일 (N 8) */
	private String claimDt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 사고장소 (AN 60) */
	private String accidentPlace = "";

	/** 급여본인부담금 (N 13) */
	private String coveredAmt = "";

	/** 조사여부 (AN 1) */
	private String investYn = "";

	/** 부지급사유 (AN 3) */
	private String denyReasonCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 부상병코드 (AN 6) */
	private String subDiagCd = "";

	/** 진료과목 (AN 2) */
	private String deptCd = "";

	/** 약제비 (N 13) */
	private String drugAmt = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 사고일 (N 8) */
	private String accidentDt = "";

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
		IfFieldUtil.putAN(b, 0, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 4, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putN(b, 104, 13, payAmt); // 지급금액
		IfFieldUtil.putAN(b, 117, 60, email); // 이메일
		IfFieldUtil.putAN(b, 177, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 277, 20, claimNo); // 청구번호
		IfFieldUtil.putAN(b, 297, 6, zipCd); // 우편번호
		IfFieldUtil.putN(b, 303, 8, claimDt); // 청구일
		IfFieldUtil.putAN(b, 311, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 399, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 439, 60, accidentPlace); // 사고장소
		IfFieldUtil.putN(b, 499, 13, coveredAmt); // 급여본인부담금
		IfFieldUtil.putAN(b, 512, 1, investYn); // 조사여부
		IfFieldUtil.putAN(b, 513, 3, denyReasonCd); // 부지급사유
		IfFieldUtil.putAN(b, 516, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 517, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 523, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 536, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 537, 6, subDiagCd); // 부상병코드
		IfFieldUtil.putAN(b, 543, 2, deptCd); // 진료과목
		IfFieldUtil.putN(b, 545, 13, drugAmt); // 약제비
		IfFieldUtil.putAN(b, 558, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 573, 8, accidentDt); // 사고일
		IfFieldUtil.putAN(b, 581, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		resultCd = IfFieldUtil.getAN(b, 0, 4);
		resultMsg = IfFieldUtil.getAN(b, 4, 100);
		payAmt = IfFieldUtil.getN(b, 104, 13);
		email = IfFieldUtil.getAN(b, 117, 60);
		addr1 = IfFieldUtil.getAN(b, 177, 100);
		claimNo = IfFieldUtil.getAN(b, 277, 20);
		zipCd = IfFieldUtil.getAN(b, 297, 6);
		claimDt = IfFieldUtil.getN(b, 303, 8);
		ciNo = IfFieldUtil.getAN(b, 311, 88);
		custNm = IfFieldUtil.getAN(b, 399, 40);
		accidentPlace = IfFieldUtil.getAN(b, 439, 60);
		coveredAmt = IfFieldUtil.getN(b, 499, 13);
		investYn = IfFieldUtil.getAN(b, 512, 1);
		denyReasonCd = IfFieldUtil.getAN(b, 513, 3);
		sexCd = IfFieldUtil.getAN(b, 516, 1);
		jobCd = IfFieldUtil.getAN(b, 517, 6);
		juminNo = IfFieldUtil.getAN(b, 523, 13);
		foreignYn = IfFieldUtil.getAN(b, 536, 1);
		subDiagCd = IfFieldUtil.getAN(b, 537, 6);
		deptCd = IfFieldUtil.getAN(b, 543, 2);
		drugAmt = IfFieldUtil.getN(b, 545, 13);
		mobileNo = IfFieldUtil.getAN(b, 558, 15);
		accidentDt = IfFieldUtil.getN(b, 573, 8);
		filler = IfFieldUtil.getAN(b, 581, 30);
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

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getClaimNo() {
		return claimNo;
	}

	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getClaimDt() {
		return claimDt;
	}

	public void setClaimDt(String claimDt) {
		this.claimDt = claimDt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getAccidentPlace() {
		return accidentPlace;
	}

	public void setAccidentPlace(String accidentPlace) {
		this.accidentPlace = accidentPlace;
	}

	public String getCoveredAmt() {
		return coveredAmt;
	}

	public void setCoveredAmt(String coveredAmt) {
		this.coveredAmt = coveredAmt;
	}

	public String getInvestYn() {
		return investYn;
	}

	public void setInvestYn(String investYn) {
		this.investYn = investYn;
	}

	public String getDenyReasonCd() {
		return denyReasonCd;
	}

	public void setDenyReasonCd(String denyReasonCd) {
		this.denyReasonCd = denyReasonCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getSubDiagCd() {
		return subDiagCd;
	}

	public void setSubDiagCd(String subDiagCd) {
		this.subDiagCd = subDiagCd;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getDrugAmt() {
		return drugAmt;
	}

	public void setDrugAmt(String drugAmt) {
		this.drugAmt = drugAmt;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAccidentDt() {
		return accidentDt;
	}

	public void setAccidentDt(String accidentDt) {
		this.accidentDt = accidentDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("HiraH01ResMsg[");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("payAmt=").append(payAmt).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("claimNo=").append(claimNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("claimDt=").append(claimDt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("accidentPlace=").append(accidentPlace).append(", ");
		sb.append("coveredAmt=").append(coveredAmt).append(", ");
		sb.append("investYn=").append(investYn).append(", ");
		sb.append("denyReasonCd=").append(denyReasonCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("subDiagCd=").append(subDiagCd).append(", ");
		sb.append("deptCd=").append(deptCd).append(", ");
		sb.append("drugAmt=").append(drugAmt).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("accidentDt=").append(accidentDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
