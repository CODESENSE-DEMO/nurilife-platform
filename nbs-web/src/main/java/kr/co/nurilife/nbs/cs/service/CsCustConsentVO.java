package kr.co.nurilife.nbs.cs.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustConsentVO.java
 * @Description : 고객동의 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     신미경         최초생성
 * @ 2016.05.18     장혜린         CSR-2016-0653 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CsCustConsentVO extends CmmDefaultVO {

	private static final long serialVersionUID = 255539677060823507L;

	/** 고객번호 */
	private String custNo;

	/** 동의유형 */
	private String consentTypeCd;

	/** 동의여부 */
	private String consentYn;

	/** 동의일 */
	private String consentDt;

	/** 만료일 */
	private String expireDt;

	/** 동의채널 */
	private String channelCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getConsentTypeCd() {
		return consentTypeCd;
	}

	public void setConsentTypeCd(String consentTypeCd) {
		this.consentTypeCd = consentTypeCd;
	}

	public String getConsentYn() {
		return consentYn;
	}

	public void setConsentYn(String consentYn) {
		this.consentYn = consentYn;
	}

	public String getConsentDt() {
		return consentDt;
	}

	public void setConsentDt(String consentDt) {
		this.consentDt = consentDt;
	}

	public String getExpireDt() {
		return expireDt;
	}

	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	public String getChannelCd() {
		return channelCd;
	}

	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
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
