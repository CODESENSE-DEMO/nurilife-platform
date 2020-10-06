package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE41ReqMsg.java
 * @Description : [KFTC 금융결제원] 계좌 실명 조회 요청 전문 (전문코드 E4100, 본문 619 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.10.18     임재현        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  동의방법                 AN     2     14
 *   4  성별                   AN     1     16
 *   5  고객등급                 AN     2     17
 *   6  이체일                  N      8     19
 *   7  CMS이용기관코드            AN    10     27
 *   8  수수료                  N      7     37
 *   9  이체금액                 N     13     44
 *  10  예금주명                 AN    30     57
 *  11  이메일                  AN    60     87
 *  12  생년월일                 N      8    147
 *  13  예금주생년월일/사업자번호        AN    13    155
 *  14  외국인여부                AN     1    168
 *  15  동의일                  N      8    169
 *  16  직업코드                 AN     6    177
 *  17  주민등록번호               AN    13    183
 *  18  계좌번호                 AN    16    196
 *  19  상세주소                 AN   100    212
 *  20  은행코드                 AN     3    312
 *  21  납부자번호                AN    20    315
 *  22  휴대폰번호                AN    15    335
 *  23  기본주소                 AN   100    350
 *  24  연계정보(CI)             AN    88    450
 *  25  우편번호                 AN     6    538
 *  26  고객명                  AN    40    544
 *  27  전화번호                 AN    15    584
 *  28  예비                   AN    20    599
 * </pre>
 */
public class KftcE41ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E4100";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 619;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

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
		IfFieldUtil.putN(b, 0, 7, totCnt); // 총건수
		IfFieldUtil.putN(b, 7, 7, seqNo); // 레코드일련번호
		IfFieldUtil.putAN(b, 14, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 16, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 17, 2, custGradeCd); // 고객등급
		IfFieldUtil.putN(b, 19, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 27, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putN(b, 37, 7, feeAmt); // 수수료
		IfFieldUtil.putN(b, 44, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 57, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 87, 60, email); // 이메일
		IfFieldUtil.putN(b, 147, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 155, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 168, 1, foreignYn); // 외국인여부
		IfFieldUtil.putN(b, 169, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 177, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 183, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 196, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 212, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 312, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 315, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 335, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 350, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 450, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 538, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 544, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 584, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 599, 20, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		agreeMethodCd = IfFieldUtil.getAN(b, 14, 2);
		sexCd = IfFieldUtil.getAN(b, 16, 1);
		custGradeCd = IfFieldUtil.getAN(b, 17, 2);
		transferDt = IfFieldUtil.getN(b, 19, 8);
		cmsInstCd = IfFieldUtil.getAN(b, 27, 10);
		feeAmt = IfFieldUtil.getN(b, 37, 7);
		transferAmt = IfFieldUtil.getN(b, 44, 13);
		depositorNm = IfFieldUtil.getAN(b, 57, 30);
		email = IfFieldUtil.getAN(b, 87, 60);
		birthDt = IfFieldUtil.getN(b, 147, 8);
		depositorJuminNo = IfFieldUtil.getAN(b, 155, 13);
		foreignYn = IfFieldUtil.getAN(b, 168, 1);
		agreeDt = IfFieldUtil.getN(b, 169, 8);
		jobCd = IfFieldUtil.getAN(b, 177, 6);
		juminNo = IfFieldUtil.getAN(b, 183, 13);
		acctNo = IfFieldUtil.getAN(b, 196, 16);
		addr2 = IfFieldUtil.getAN(b, 212, 100);
		bankCd = IfFieldUtil.getAN(b, 312, 3);
		payerNo = IfFieldUtil.getAN(b, 315, 20);
		mobileNo = IfFieldUtil.getAN(b, 335, 15);
		addr1 = IfFieldUtil.getAN(b, 350, 100);
		ciNo = IfFieldUtil.getAN(b, 450, 88);
		zipCd = IfFieldUtil.getAN(b, 538, 6);
		custNm = IfFieldUtil.getAN(b, 544, 40);
		telNo = IfFieldUtil.getAN(b, 584, 15);
		filler = IfFieldUtil.getAN(b, 599, 20);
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

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getDepositorJuminNo() {
		return depositorJuminNo;
	}

	public void setDepositorJuminNo(String depositorJuminNo) {
		this.depositorJuminNo = depositorJuminNo;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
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

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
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
		StringBuilder sb = new StringBuilder("KftcE41ReqMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
