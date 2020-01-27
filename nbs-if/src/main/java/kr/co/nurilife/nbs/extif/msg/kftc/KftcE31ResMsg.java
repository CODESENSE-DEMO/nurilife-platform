package kr.co.nurilife.nbs.extif.msg.kftc;

import kr.co.nurilife.nbs.extif.IfFieldUtil;
import kr.co.nurilife.nbs.extif.IfMsgBase;

/**
 * @Class Name : KftcE31ResMsg.java
 * @Description : [KFTC 금융결제원] 출금동의 증빙자료 등록 응답 전문 (전문코드 E3110, 본문 733 byte)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2020.01.05     조은비        최초생성
 *
 * <pre>
 * [본문 레이아웃] (공통부 60 byte 뒤에 붙는다)
 *  No  항목명               속성  길이   위치
 *   1  총건수                  N      7      0
 *   2  레코드일련번호              N      7      7
 *   3  처리결과코드               AN     4     14
 *   4  처리결과메시지              AN   100     18
 *   5  CMS이용기관코드            AN    10    118
 *   6  직업코드                 AN     6    128
 *   7  외국인여부                AN     1    134
 *   8  상세주소                 AN   100    135
 *   9  기본주소                 AN   100    235
 *  10  은행코드                 AN     3    335
 *  11  이메일                  AN    60    338
 *  12  납부자번호                AN    20    398
 *  13  동의일                  N      8    418
 *  14  이체일                  N      8    426
 *  15  고객명                  AN    40    434
 *  16  예금주생년월일/사업자번호        AN    13    474
 *  17  이체금액                 N     13    487
 *  18  연계정보(CI)             AN    88    500
 *  19  예금주명                 AN    30    588
 *  20  수수료                  N      7    618
 *  21  계좌번호                 AN    16    625
 *  22  전화번호                 AN    15    641
 *  23  고객등급                 AN     2    656
 *  24  휴대폰번호                AN    15    658
 *  25  성별                   AN     1    673
 *  26  동의방법                 AN     2    674
 *  27  우편번호                 AN     6    676
 *  28  주민등록번호               AN    13    682
 *  29  생년월일                 N      8    695
 *  30  예비                   AN    30    703
 * </pre>
 */
public class KftcE31ResMsg extends IfMsgBase {

	public static final String MSG_CD = "E3110";
	public static final String INST_CD = "501";
	public static final int BODY_LEN = 733;

	/** 총건수 (N 7) */
	private String totCnt = "";

	/** 레코드일련번호 (N 7) */
	private String seqNo = "";

	/** 처리결과코드 (AN 4) */
	private String resultCd = "";

	/** 처리결과메시지 (AN 100) */
	private String resultMsg = "";

	/** CMS이용기관코드 (AN 10) */
	private String cmsInstCd = "";

	/** 직업코드 (AN 6) */
	private String jobCd = "";

	/** 외국인여부 (AN 1) */
	private String foreignYn = "";

	/** 상세주소 (AN 100) */
	private String addr2 = "";

	/** 기본주소 (AN 100) */
	private String addr1 = "";

	/** 은행코드 (AN 3) */
	private String bankCd = "";

	/** 이메일 (AN 60) */
	private String email = "";

	/** 납부자번호 (AN 20) */
	private String payerNo = "";

	/** 동의일 (N 8) */
	private String agreeDt = "";

	/** 이체일 (N 8) */
	private String transferDt = "";

	/** 고객명 (AN 40) */
	private String custNm = "";

	/** 예금주생년월일/사업자번호 (AN 13) */
	private String depositorJuminNo = "";

	/** 이체금액 (N 13) */
	private String transferAmt = "";

	/** 연계정보(CI) (AN 88) */
	private String ciNo = "";

	/** 예금주명 (AN 30) */
	private String depositorNm = "";

	/** 수수료 (N 7) */
	private String feeAmt = "";

	/** 계좌번호 (AN 16) */
	private String acctNo = "";

	/** 전화번호 (AN 15) */
	private String telNo = "";

	/** 고객등급 (AN 2) */
	private String custGradeCd = "";

	/** 휴대폰번호 (AN 15) */
	private String mobileNo = "";

	/** 성별 (AN 1) */
	private String sexCd = "";

	/** 동의방법 (AN 2) */
	private String agreeMethodCd = "";

	/** 우편번호 (AN 6) */
	private String zipCd = "";

	/** 주민등록번호 (AN 13) */
	private String juminNo = "";

	/** 생년월일 (N 8) */
	private String birthDt = "";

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
		IfFieldUtil.putAN(b, 14, 4, resultCd); // 처리결과코드
		IfFieldUtil.putAN(b, 18, 100, resultMsg); // 처리결과메시지
		IfFieldUtil.putAN(b, 118, 10, cmsInstCd); // CMS이용기관코드
		IfFieldUtil.putAN(b, 128, 6, jobCd); // 직업코드
		IfFieldUtil.putAN(b, 134, 1, foreignYn); // 외국인여부
		IfFieldUtil.putAN(b, 135, 100, addr2); // 상세주소
		IfFieldUtil.putAN(b, 235, 100, addr1); // 기본주소
		IfFieldUtil.putAN(b, 335, 3, bankCd); // 은행코드
		IfFieldUtil.putAN(b, 338, 60, email); // 이메일
		IfFieldUtil.putAN(b, 398, 20, payerNo); // 납부자번호
		IfFieldUtil.putN(b, 418, 8, agreeDt); // 동의일
		IfFieldUtil.putN(b, 426, 8, transferDt); // 이체일
		IfFieldUtil.putAN(b, 434, 40, custNm); // 고객명
		IfFieldUtil.putAN(b, 474, 13, depositorJuminNo); // 예금주생년월일/사업자번호
		IfFieldUtil.putN(b, 487, 13, transferAmt); // 이체금액
		IfFieldUtil.putAN(b, 500, 88, ciNo); // 연계정보(CI)
		IfFieldUtil.putAN(b, 588, 30, depositorNm); // 예금주명
		IfFieldUtil.putN(b, 618, 7, feeAmt); // 수수료
		IfFieldUtil.putAN(b, 625, 16, acctNo); // 계좌번호
		IfFieldUtil.putAN(b, 641, 15, telNo); // 전화번호
		IfFieldUtil.putAN(b, 656, 2, custGradeCd); // 고객등급
		IfFieldUtil.putAN(b, 658, 15, mobileNo); // 휴대폰번호
		IfFieldUtil.putAN(b, 673, 1, sexCd); // 성별
		IfFieldUtil.putAN(b, 674, 2, agreeMethodCd); // 동의방법
		IfFieldUtil.putAN(b, 676, 6, zipCd); // 우편번호
		IfFieldUtil.putAN(b, 682, 13, juminNo); // 주민등록번호
		IfFieldUtil.putN(b, 695, 8, birthDt); // 생년월일
		IfFieldUtil.putAN(b, 703, 30, filler); // 예비
	}

	@Override
	protected void decodeBody(byte[] b) {
		totCnt = IfFieldUtil.getN(b, 0, 7);
		seqNo = IfFieldUtil.getN(b, 7, 7);
		resultCd = IfFieldUtil.getAN(b, 14, 4);
		resultMsg = IfFieldUtil.getAN(b, 18, 100);
		cmsInstCd = IfFieldUtil.getAN(b, 118, 10);
		jobCd = IfFieldUtil.getAN(b, 128, 6);
		foreignYn = IfFieldUtil.getAN(b, 134, 1);
		addr2 = IfFieldUtil.getAN(b, 135, 100);
		addr1 = IfFieldUtil.getAN(b, 235, 100);
		bankCd = IfFieldUtil.getAN(b, 335, 3);
		email = IfFieldUtil.getAN(b, 338, 60);
		payerNo = IfFieldUtil.getAN(b, 398, 20);
		agreeDt = IfFieldUtil.getN(b, 418, 8);
		transferDt = IfFieldUtil.getN(b, 426, 8);
		custNm = IfFieldUtil.getAN(b, 434, 40);
		depositorJuminNo = IfFieldUtil.getAN(b, 474, 13);
		transferAmt = IfFieldUtil.getN(b, 487, 13);
		ciNo = IfFieldUtil.getAN(b, 500, 88);
		depositorNm = IfFieldUtil.getAN(b, 588, 30);
		feeAmt = IfFieldUtil.getN(b, 618, 7);
		acctNo = IfFieldUtil.getAN(b, 625, 16);
		telNo = IfFieldUtil.getAN(b, 641, 15);
		custGradeCd = IfFieldUtil.getAN(b, 656, 2);
		mobileNo = IfFieldUtil.getAN(b, 658, 15);
		sexCd = IfFieldUtil.getAN(b, 673, 1);
		agreeMethodCd = IfFieldUtil.getAN(b, 674, 2);
		zipCd = IfFieldUtil.getAN(b, 676, 6);
		juminNo = IfFieldUtil.getAN(b, 682, 13);
		birthDt = IfFieldUtil.getN(b, 695, 8);
		filler = IfFieldUtil.getAN(b, 703, 30);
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

	public String getCmsInstCd() {
		return cmsInstCd;
	}

	public void setCmsInstCd(String cmsInstCd) {
		this.cmsInstCd = cmsInstCd;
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

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPayerNo() {
		return payerNo;
	}

	public void setPayerNo(String payerNo) {
		this.payerNo = payerNo;
	}

	public String getAgreeDt() {
		return agreeDt;
	}

	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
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

	public String getTransferAmt() {
		return transferAmt;
	}

	public void setTransferAmt(String transferAmt) {
		this.transferAmt = transferAmt;
	}

	public String getCiNo() {
		return ciNo;
	}

	public void setCiNo(String ciNo) {
		this.ciNo = ciNo;
	}

	public String getDepositorNm() {
		return depositorNm;
	}

	public void setDepositorNm(String depositorNm) {
		this.depositorNm = depositorNm;
	}

	public String getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(String feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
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

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getAgreeMethodCd() {
		return agreeMethodCd;
	}

	public void setAgreeMethodCd(String agreeMethodCd) {
		this.agreeMethodCd = agreeMethodCd;
	}

	public String getZipCd() {
		return zipCd;
	}

	public void setZipCd(String zipCd) {
		this.zipCd = zipCd;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("KftcE31ResMsg[");
		sb.append("totCnt=").append(totCnt).append(", ");
		sb.append("seqNo=").append(seqNo).append(", ");
		sb.append("resultCd=").append(resultCd).append(", ");
		sb.append("resultMsg=").append(resultMsg).append(", ");
		sb.append("cmsInstCd=").append(cmsInstCd).append(", ");
		sb.append("jobCd=").append(jobCd).append(", ");
		sb.append("foreignYn=").append(foreignYn).append(", ");
		sb.append("addr2=").append(addr2).append(", ");
		sb.append("addr1=").append(addr1).append(", ");
		sb.append("bankCd=").append(bankCd).append(", ");
		sb.append("email=").append(email).append(", ");
		sb.append("payerNo=").append(payerNo).append(", ");
		sb.append("agreeDt=").append(agreeDt).append(", ");
		sb.append("transferDt=").append(transferDt).append(", ");
		sb.append("custNm=").append(custNm).append(", ");
		sb.append("depositorJuminNo=").append(depositorJuminNo).append(", ");
		sb.append("transferAmt=").append(transferAmt).append(", ");
		sb.append("ciNo=").append(ciNo).append(", ");
		sb.append("depositorNm=").append(depositorNm).append(", ");
		sb.append("feeAmt=").append(feeAmt).append(", ");
		sb.append("acctNo=").append(acctNo).append(", ");
		sb.append("telNo=").append(telNo).append(", ");
		sb.append("custGradeCd=").append(custGradeCd).append(", ");
		sb.append("mobileNo=").append(mobileNo).append(", ");
		sb.append("sexCd=").append(sexCd).append(", ");
		sb.append("agreeMethodCd=").append(agreeMethodCd).append(", ");
		sb.append("zipCd=").append(zipCd).append(", ");
		sb.append("juminNo=").append(juminNo).append(", ");
		sb.append("birthDt=").append(birthDt).append(", ");
		sb.append("filler=").append(filler).append(", ");
		return sb.append("]").toString();
	}
}
