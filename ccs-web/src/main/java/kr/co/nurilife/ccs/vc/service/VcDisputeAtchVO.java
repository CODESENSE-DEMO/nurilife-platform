package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeAtchVO.java
 * @Description : 분쟁조정 첨부 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     권혁진         최초생성
 * @ 2014.05.25     이정민         CSR-2014-0553 정렬순서 변경
 * @ 2019.04.12     최동욱         CSR-2019-0162 조회조건 추가
 * @ 2024.07.19     김성훈         CSR-2024-0165 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcDisputeAtchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 907517690382343184L;

	/** 분쟁번호 */
	private String disputeNo;

	/** 첨부순번 */
	private String atchSeq;

	/** 신청인명 */
	private String applicantNm;

	/** 청구금액 */
	private String claimAmt;

	/** 첨부유형 */
	private String atchTypeCd;

	/** 첨부파일ID */
	private String atchFileId;

	/** 원파일명 */
	private String orignlFileNm;

	/** 확장자 */
	private String fileExtsn;

	/** 파일크기 */
	private String fileSize;

	/** 등록자 */
	private String uploadUserId;

	/** 등록일자 */
	private String uploadDt;

	/** 삭제여부 */
	private String delYn;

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

	public String getAtchSeq() {
		return atchSeq;
	}

	public void setAtchSeq(String atchSeq) {
		this.atchSeq = atchSeq;
	}

	public String getApplicantNm() {
		return applicantNm;
	}

	public void setApplicantNm(String applicantNm) {
		this.applicantNm = applicantNm;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getAtchTypeCd() {
		return atchTypeCd;
	}

	public void setAtchTypeCd(String atchTypeCd) {
		this.atchTypeCd = atchTypeCd;
	}

	public String getAtchFileId() {
		return atchFileId;
	}

	public void setAtchFileId(String atchFileId) {
		this.atchFileId = atchFileId;
	}

	public String getOrignlFileNm() {
		return orignlFileNm;
	}

	public void setOrignlFileNm(String orignlFileNm) {
		this.orignlFileNm = orignlFileNm;
	}

	public String getFileExtsn() {
		return fileExtsn;
	}

	public void setFileExtsn(String fileExtsn) {
		this.fileExtsn = fileExtsn;
	}

	public String getFileSize() {
		return fileSize;
	}

	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}

	public String getUploadUserId() {
		return uploadUserId;
	}

	public void setUploadUserId(String uploadUserId) {
		this.uploadUserId = uploadUserId;
	}

	public String getUploadDt() {
		return uploadDt;
	}

	public void setUploadDt(String uploadDt) {
		this.uploadDt = uploadDt;
	}

	public String getDelYn() {
		return delYn;
	}

	public void setDelYn(String delYn) {
		this.delYn = delYn;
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
