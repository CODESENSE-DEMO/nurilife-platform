package kr.co.nurilife.nbs.nb.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbInsuredVO.java
 * @Description : 피보험자 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.13     한승우         최초생성
 * @ 2019.09.27     강민호         CSR-2019-0755 상품 개정 반영
 * @ 2023.06.26     정수진         CSR-2023-0470 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbInsuredVO extends CmmDefaultVO {

	private static final long serialVersionUID = 701163348867943999L;

	/** 청약번호 */
	private String contNo;

	/** 피보험자순번 */
	private String insuredSeq;

	/** 고객번호 */
	private String custNo;

	/** 계약자와의관계 */
	private String relCd;

	/** 피보험자유형 */
	private String insuredTypeCd;

	/** 직업코드 */
	private String jobCd;

	/** 직업위험등급 */
	private String jobGrade;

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

	public String getInsuredSeq() {
		return insuredSeq;
	}

	public void setInsuredSeq(String insuredSeq) {
		this.insuredSeq = insuredSeq;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getRelCd() {
		return relCd;
	}

	public void setRelCd(String relCd) {
		this.relCd = relCd;
	}

	public String getInsuredTypeCd() {
		return insuredTypeCd;
	}

	public void setInsuredTypeCd(String insuredTypeCd) {
		this.insuredTypeCd = insuredTypeCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getJobGrade() {
		return jobGrade;
	}

	public void setJobGrade(String jobGrade) {
		this.jobGrade = jobGrade;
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
