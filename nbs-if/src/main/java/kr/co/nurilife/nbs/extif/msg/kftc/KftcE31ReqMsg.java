package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE31ReqMsg.java
 * @Description : [KFTC 금융결제원] 출금동의 증빙자료 등록 요청 전문 (전문코드 E3100, 본문 615 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.09.16     임재현        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  전화번호                 AN    15      0
 *   2  동의일                  N      8     15
 *   3  고객등급                 AN     2     23
 *   4  휴대폰번호                AN    15     25
 *   5  고객명                  AN    40     40
 *   6  예금주생년월일/사업자번호        AN    13     80
 *   7  외국인여부                AN     1     93
 *   8  이메일                  AN    60     94
 *   9  주민등록번호               AN    13    154
 *  10  기본주소                 AN   100    167
 *  11  수수료                  N      7    267
 *  12  예금주명                 AN    30    274
 *  13  CMS이용기관코드            AN    10    304
 *  14  연계정보(CI)             AN    88    314
 *  15  성별                   AN     1    402
 *  16  은행코드                 AN     3    403
 *  17  이체일                  N      8    406
 *  18  직업코드                 AN     6    414
 *  19  생년월일                 N      8    420
 *  20  상세주소                 AN   100    428
 *  21  계좌번호                 AN    16    528
 *  22  동의방법                 AN     2    544
 *  23  이체금액                 N     13    546
 *  24  납부자번호                AN    20    559
 *  25  우편번호                 AN     6    579
 *  26  예비                   AN    30    585
 * </pre>
 */
public class KftcE31ReqMsg extends IfMsgBase {

	public static final String MSG_CD = "E3100";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 615;

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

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
		IfFieldUtil.putAN(b, 0, 15, telNo); // 전화번호
		IfFieldUtil.putN(b, 15, 8, agreeDt); // 동의일
		IfFieldUtil.putAN(b, 23, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 25, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 40, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 80, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putAN(b, 93, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 94, 60, email); // 이메일
		IfFieldUtil.putAN(b, 154, 13, juminNo); // 주민등록번호
		IfFieldUtil.putAN(b, 167, 100, addr1); // 기본주소
		IfFieldUtil.putN(b, 267, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 274, 30, depositorNm); // 예금주명
		IfFieldUtil.putAN(b, 304, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 314, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 402, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 403, 3, bankCd); // 은행코드
		IfFieldUtil.putN(b, 406, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 414, 6, jobCd); // 직업코드
		IfFieldUtil.putN(b, 420, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 428, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 528, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 544, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putN(b, 546, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 559, 20, payerNo); // 납부자번호
		IfFieldUtil.putAN(b, 579, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 585, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		telNo = IfFieldUtil.getAN(b, 0, 15);
		agreeDt = IfFieldUtil.getN(b, 15, 8);
		custGradeCd = IfFieldUtil.getAN(b, 23, 2);
		mobileNo = IfFieldUtil.getAN(b, 25, 15);
		custNm = IfFieldUtil.getAN(b, 40, 40);
		depositorJuminNo = IfFieldUtil.getAN(b, 80, 13);
		foreignYn = IfFieldUtil.getAN(b, 93, 1);
		email = IfFieldUtil.getAN(b, 94, 60);
		juminNo = IfFieldUtil.getAN(b, 154, 13);
		addr1 = IfFieldUtil.getAN(b, 167, 100);
		feeAmt = IfFieldUtil.getN(b, 267, 7);
		depositorNm = IfFieldUtil.getAN(b, 274, 30);
		cmsInstCd = IfFieldUtil.getAN(b, 304, 10);
		ciNo = IfFieldUtil.getAN(b, 314, 88);
		sexCd = IfFieldUtil.getAN(b, 402, 1);
		bankCd = IfFieldUtil.getAN(b, 403, 3);
		transferDt = IfFieldUtil.getN(b, 406, 8);
		jobCd = IfFieldUtil.getAN(b, 414, 6);
		birthDt = IfFieldUtil.getN(b, 420, 8);
		addr2 = IfFieldUtil.getAN(b, 428, 100);
		acctNo = IfFieldUtil.getAN(b, 528, 16);
		agreeMethodCd = IfFieldUtil.getAN(b, 544, 2);
		transferAmt = IfFieldUtil.getN(b, 546, 13);
		payerNo = IfFieldUtil.getAN(b, 559, 20);
		zipCd = IfFieldUtil.getAN(b, 579, 6);
		filler = IfFieldUtil.getAN(b, 585, 30);
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getCustGradeCd() {
		return custGradeCd;
	}

	public void setCustGradeCd(String custGradeCd) {
		this.custGradeCd = custGradeCd;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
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

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE31ReqMsg[");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
