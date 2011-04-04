package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE41ResMsg.java
 * @Description : [KFTC 금융결제원] 계좌 실명 조회 응답 전문 (전문코드 E4110, 본문 803 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.04.22     김성훈        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  고객명                  AN    40    118
 *   6  우편번호                 AN     6    158
 *   7  동의방법                 AN     2    164
 *   8  납부자번호                AN    20    166
 *   9  직업코드                 AN     6    186
 *  10  예금주생년월일/사업자번호        AN    13    192
 *  11  이체금액                 N     13    205
 *  12  계좌번호                 AN    16    218
 *  13  생년월일                 N      8    234
 *  14  수수료                  N      7    242
 *  15  은행코드                 AN     3    249
 *  16  동의일                  N      8    252
 *  17  주민등록번호               AN    13    260
 *  18  고객등급                 AN     2    273
 *  19  성별                   AN     1    275
 *  20  외국인여부                AN     1    276
 *  21  기본주소                 AN   100    277
 *  22  휴대폰번호                AN    15    377
 *  23  이체일                  N      8    392
 *  24  예금주명                 AN    30    400
 *  25  CMS이용기관코드            AN    10    430
 *  26  상세주소                 AN   100    440
 *  27  이메일                  AN    60    540
 *  28  전화번호                 AN    15    600
 *  29  연계정보(CI)             AN    88    615
 *  30  예비                   AN   100    703
 * </pre>
 */
public class KftcE41ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E4110";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 803;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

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
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 158, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 164, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 166, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 186, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 192, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putN(b, 205, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 218, 16, acctNo); // 계좌번호
		IfFieldUtil.putN(b, 234, 8, birthDt); // 생년월일
		IfFieldUtil.putN(b, 242, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 249, 3, bankCd); // 은행코드
		IfFieldUtil.putN(b, 252, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 260, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 273, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 275, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 276, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 277, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 377, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putN(b, 392, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 400, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 430, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 440, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 540, 60, email); // 이메일
		IfFieldUtil.putAN(b, 600, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 615, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 703, 100, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		custNm = IfFieldUtil.getAN(b, 118, 40);
		zipCd = IfFieldUtil.getAN(b, 158, 6);
		agreeMethodCd = IfFieldUtil.getAN(b, 164, 2);
		payerNo = IfFieldUtil.getAN(b, 166, 20);
		jobCd = IfFieldUtil.getAN(b, 186, 6);
		depositorJuminNo = IfFieldUtil.getAN(b, 192, 13);
		transferAmt = IfFieldUtil.getN(b, 205, 13);
		acctNo = IfFieldUtil.getAN(b, 218, 16);
		birthDt = IfFieldUtil.getN(b, 234, 8);
		feeAmt = IfFieldUtil.getN(b, 242, 7);
		bankCd = IfFieldUtil.getAN(b, 249, 3);
		agreeDt = IfFieldUtil.getN(b, 252, 8);
		juminNo = IfFieldUtil.getAN(b, 260, 13);
		custGradeCd = IfFieldUtil.getAN(b, 273, 2);
		sexCd = IfFieldUtil.getAN(b, 275, 1);
		foreignYn = IfFieldUtil.getAN(b, 276, 1);
		addr1 = IfFieldUtil.getAN(b, 277, 100);
		mobileNo = IfFieldUtil.getAN(b, 377, 15);
		transferDt = IfFieldUtil.getN(b, 392, 8);
		depositorNm = IfFieldUtil.getAN(b, 400, 30);
		cmsInstCd = IfFieldUtil.getAN(b, 430, 10);
		addr2 = IfFieldUtil.getAN(b, 440, 100);
		email = IfFieldUtil.getAN(b, 540, 60);
		telNo = IfFieldUtil.getAN(b, 600, 15);
		ciNo = IfFieldUtil.getAN(b, 615, 88);
		filler = IfFieldUtil.getAN(b, 703, 100);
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

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE41ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
