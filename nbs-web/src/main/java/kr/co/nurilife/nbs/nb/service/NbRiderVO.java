package kr.co.nurilife.nbs.nb.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbRiderVO.java
 * @Description : 청약특약 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     장혜린         최초생성
 * @ 2023.08.27     이정민         CSR-2023-0465 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbRiderVO extends CmmDefaultVO {

	private static final long serialVersionUID = 605478746256257044L;

	/** 청약번호 */
	private String contNo;

	/** 특약순번 */
	private String riderSeq;

	/** 특약코드 */
	private String riderCd;

	/** 특약명 */
	private String riderNm;

	/** 특약유형 */
	private String riderTypeCd;

	/** 특약가입금액 */
	private String riderSumAssured;

	/** 특약보험료 */
	private String riderPremium;

	/** 보험기간 */
	private String insTermYy;

	/** 납입기간 */
	private String payTermYy;

	/** 상태 */
	private String statCd;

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

	public String getRiderSeq() {
		return riderSeq;
	}

	public void setRiderSeq(String riderSeq) {
		this.riderSeq = riderSeq;
	}

	public String getRiderCd() {
		return riderCd;
	}

	public void setRiderCd(String riderCd) {
		this.riderCd = riderCd;
	}

	public String getRiderNm() {
		return riderNm;
	}

	public void setRiderNm(String riderNm) {
		this.riderNm = riderNm;
	}

	public String getRiderTypeCd() {
		return riderTypeCd;
	}

	public void setRiderTypeCd(String riderTypeCd) {
		this.riderTypeCd = riderTypeCd;
	}

	public String getRiderSumAssured() {
		return riderSumAssured;
	}

	public void setRiderSumAssured(String riderSumAssured) {
		this.riderSumAssured = riderSumAssured;
	}

	public String getRiderPremium() {
		return riderPremium;
	}

	public void setRiderPremium(String riderPremium) {
		this.riderPremium = riderPremium;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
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
