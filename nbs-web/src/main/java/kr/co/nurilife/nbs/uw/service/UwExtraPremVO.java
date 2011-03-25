package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwExtraPremVO.java
 * @Description : 할증 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.13     윤태식         최초생성
 * @ 2015.05.09     조은비         CSR-2015-0314 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwExtraPremVO extends CmmDefaultVO {

	private static final long serialVersionUID = 932790039219868516L;

	/** 청약번호 */
	private String contNo;

	/** 할증순번 */
	private String extraSeq;

	/** 할증유형 */
	private String extraTypeCd;

	/** 할증률 */
	private String extraRate;

	/** 할증보험료 */
	private String extraAmt;

	/** 사유코드 */
	private String reasonCd;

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

	public String getExtraSeq() {
		return extraSeq;
	}

	public void setExtraSeq(String extraSeq) {
		this.extraSeq = extraSeq;
	}

	public String getExtraTypeCd() {
		return extraTypeCd;
	}

	public void setExtraTypeCd(String extraTypeCd) {
		this.extraTypeCd = extraTypeCd;
	}

	public String getExtraRate() {
		return extraRate;
	}

	public void setExtraRate(String extraRate) {
		this.extraRate = extraRate;
	}

	public String getExtraAmt() {
		return extraAmt;
	}

	public void setExtraAmt(String extraAmt) {
		this.extraAmt = extraAmt;
	}

	public String getReasonCd() {
		return reasonCd;
	}

	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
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
