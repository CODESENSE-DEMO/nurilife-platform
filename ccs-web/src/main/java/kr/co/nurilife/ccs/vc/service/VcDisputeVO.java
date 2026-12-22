package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeVO.java
 * @Description : 분쟁조정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     최동욱         최초생성
 * @ 2016.02.27     최동욱         CSR-2016-0482 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcDisputeVO extends CmmDefaultVO {

	private static final long serialVersionUID = 945366291956433022L;

	/** 분쟁번호 */
	private String disputeNo;

	/** 민원번호 */
	private String complaintNo;

	/** 신청일자 */
	private String applyDt;

	/** 신청인명 */
	private String applicantNm;

	/** 분쟁유형 */
	private String disputeTypeCd;

	/** 청구금액 */
	private String claimAmt;

	/** 조정금액 */
	private String mediateAmt;

	/** 조정일자 */
	private String mediateDt;

	/** 수락여부 */
	private String acceptYn;

	/** 소송진행여부 */
	private String lawsuitYn;

	/** 상태 */
	private String statCd;

	/** 처리자 */
	private String procUserId;

	/** 비고 */
	private String rmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getDisputeNo() {
		return disputeNo;
	}

	public void setDisputeNo(String disputeNo) {
		this.disputeNo = disputeNo;
	}

	public String getComplaintNo() {
		return complaintNo;
	}

	public void setComplaintNo(String complaintNo) {
		this.complaintNo = complaintNo;
	}

	public String getApplyDt() {
		return applyDt;
	}

	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	public String getApplicantNm() {
		return applicantNm;
	}

	public void setApplicantNm(String applicantNm) {
		this.applicantNm = applicantNm;
	}

	public String getDisputeTypeCd() {
		return disputeTypeCd;
	}

	public void setDisputeTypeCd(String disputeTypeCd) {
		this.disputeTypeCd = disputeTypeCd;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getMediateAmt() {
		return mediateAmt;
	}

	public void setMediateAmt(String mediateAmt) {
		this.mediateAmt = mediateAmt;
	}

	public String getMediateDt() {
		return mediateDt;
	}

	public void setMediateDt(String mediateDt) {
		this.mediateDt = mediateDt;
	}

	public String getAcceptYn() {
		return acceptYn;
	}

	public void setAcceptYn(String acceptYn) {
		this.acceptYn = acceptYn;
	}

	public String getLawsuitYn() {
		return lawsuitYn;
	}

	public void setLawsuitYn(String lawsuitYn) {
		this.lawsuitYn = lawsuitYn;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
