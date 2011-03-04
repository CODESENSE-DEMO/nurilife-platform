package kr.co.nurilife.nbs.nb.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbPayInfoVO.java
 * @Description : 초회보험료납입 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     박지영         최초생성
 * @ 2013.09.18     김성훈         CSR-2013-0424 금감원 지적사항 반영
 * @ 2018.11.14     김성훈         CSR-2018-0103 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbPayInfoVO extends CmmDefaultVO {

	private static final long serialVersionUID = 249265376369382206L;

	/** 청약번호 */
	private String contNo;

	/** 납입방법 */
	private String payMethodCd;

	/** 은행코드 */
	private String bankCd;

	/** 계좌번호 */
	private String acctNo;

	/** 카드번호 */
	private String cardNo;

	/** 납입금액 */
	private String payAmt;

	/** 납입일 */
	private String payDt;

	/** 납입상태 */
	private String payStatCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getPayMethodCd() {
		return payMethodCd;
	}

	public void setPayMethodCd(String payMethodCd) {
		this.payMethodCd = payMethodCd;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getCardNo() {
		return cardNo;
	}

	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getPayAmt() {
		return payAmt;
	}

	public void setPayAmt(String payAmt) {
		this.payAmt = payAmt;
	}

	public String getPayDt() {
		return payDt;
	}

	public void setPayDt(String payDt) {
		this.payDt = payDt;
	}

	public String getPayStatCd() {
		return payStatCd;
	}

	public void setPayStatCd(String payStatCd) {
		this.payStatCd = payStatCd;
	}

	public String getRegId() {
		return regId;
	}

	public void setRegId(String regId) {
		this.regId = regId;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getUpdId() {
		return updId;
	}

	public void setUpdId(String updId) {
		this.updId = updId;
	}

	public String getUpdDt() {
		return updDt;
	}

	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
