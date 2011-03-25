package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwExclusionVO.java
 * @Description : 부담보 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.09     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwExclusionVO extends CmmDefaultVO {

	private static final long serialVersionUID = 424440799773927514L;

	/** 청약번호 */
	private String contNo;

	/** 부담보순번 */
	private String exclSeq;

	/** 부담보부위 */
	private String exclPartCd;

	/** 부담보부위명 */
	private String exclPartNm;

	/** 부담보기간 */
	private String exclPeriodYy;

	/** 시작일 */
	private String exclStartDt;

	/** 종료일 */
	private String exclEndDt;

	/** 대상특약 */
	private String riderCd;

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

	public String getExclSeq() {
		return exclSeq;
	}

	public void setExclSeq(String exclSeq) {
		this.exclSeq = exclSeq;
	}

	public String getExclPartCd() {
		return exclPartCd;
	}

	public void setExclPartCd(String exclPartCd) {
		this.exclPartCd = exclPartCd;
	}

	public String getExclPartNm() {
		return exclPartNm;
	}

	public void setExclPartNm(String exclPartNm) {
		this.exclPartNm = exclPartNm;
	}

	public String getExclPeriodYy() {
		return exclPeriodYy;
	}

	public void setExclPeriodYy(String exclPeriodYy) {
		this.exclPeriodYy = exclPeriodYy;
	}

	public String getExclStartDt() {
		return exclStartDt;
	}

	public void setExclStartDt(String exclStartDt) {
		this.exclStartDt = exclStartDt;
	}

	public String getExclEndDt() {
		return exclEndDt;
	}

	public void setExclEndDt(String exclEndDt) {
		this.exclEndDt = exclEndDt;
	}

	public String getRiderCd() {
		return riderCd;
	}

	public void setRiderCd(String riderCd) {
		this.riderCd = riderCd;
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
