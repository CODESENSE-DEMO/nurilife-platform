package kr.co.nurilife.nbs.nb.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbBeneficiaryVO.java
 * @Description : 수익자 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.25     서준호         최초생성
 * @ 2019.08.22     윤태식         CSR-2019-0736 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbBeneficiaryVO extends CmmDefaultVO {

	private static final long serialVersionUID = 985062290586995025L;

	/** 청약번호 */
	private String contNo;

	/** 수익자순번 */
	private String benefSeq;

	/** 수익자유형 */
	private String benefTypeCd;

	/** 고객번호 */
	private String custNo;

	/** 수익자명 */
	private String benefNm;

	/** 관계 */
	private String relCd;

	/** 지분율 */
	private String shareRate;

	/** 법정상속인여부 */
	private String legalHeirYn;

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

	public String getBenefSeq() {
		return benefSeq;
	}

	public void setBenefSeq(String benefSeq) {
		this.benefSeq = benefSeq;
	}

	public String getBenefTypeCd() {
		return benefTypeCd;
	}

	public void setBenefTypeCd(String benefTypeCd) {
		this.benefTypeCd = benefTypeCd;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getBenefNm() {
		return benefNm;
	}

	public void setBenefNm(String benefNm) {
		this.benefNm = benefNm;
	}

	public String getRelCd() {
		return relCd;
	}

	public void setRelCd(String relCd) {
		this.relCd = relCd;
	}

	public String getShareRate() {
		return shareRate;
	}

	public void setShareRate(String shareRate) {
		this.shareRate = shareRate;
	}

	public String getLegalHeirYn() {
		return legalHeirYn;
	}

	public void setLegalHeirYn(String legalHeirYn) {
		this.legalHeirYn = legalHeirYn;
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
