package kr.co.nurilife.sfa.ac.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcCustNoteAtchVO.java
 * @Description : 고객메모 첨부 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     오지은         최초생성
 * @ 2020.05.20     강민호         CSR-2020-0809 개인정보 마스킹 적용
 * @ 2024.08.03     정수진         CSR-2024-0649 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcCustNoteAtchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 901465358129093062L;

	/** 메모번호 */
	private String noteNo;

	/** 첨부순번 */
	private String atchSeq;

	/** 고객명 */
	private String custNm;

	/** 작성일자 */
	private String noteDt;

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

	/**
	 * 메모번호을(를) 반환한다.
	 * @return noteNo
	 */
	public String getNoteNo() {
		return noteNo;
	}

	/**
	 * 메모번호을(를) 설정한다.
	 * @param noteNo
	 */
	public void setNoteNo(String noteNo) {
		this.noteNo = noteNo;
	}

	/**
	 * 첨부순번을(를) 반환한다.
	 * @return atchSeq
	 */
	public String getAtchSeq() {
		return atchSeq;
	}

	/**
	 * 첨부순번을(를) 설정한다.
	 * @param atchSeq
	 */
	public void setAtchSeq(String atchSeq) {
		this.atchSeq = atchSeq;
	}

	/**
	 * 고객명을(를) 반환한다.
	 * @return custNm
	 */
	public String getCustNm() {
		return custNm;
	}

	/**
	 * 고객명을(를) 설정한다.
	 * @param custNm
	 */
	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	/**
	 * 작성일자을(를) 반환한다.
	 * @return noteDt
	 */
	public String getNoteDt() {
		return noteDt;
	}

	/**
	 * 작성일자을(를) 설정한다.
	 * @param noteDt
	 */
	public void setNoteDt(String noteDt) {
		this.noteDt = noteDt;
	}

	/**
	 * 첨부유형을(를) 반환한다.
	 * @return atchTypeCd
	 */
	public String getAtchTypeCd() {
		return atchTypeCd;
	}

	/**
	 * 첨부유형을(를) 설정한다.
	 * @param atchTypeCd
	 */
	public void setAtchTypeCd(String atchTypeCd) {
		this.atchTypeCd = atchTypeCd;
	}

	/**
	 * 첨부파일ID을(를) 반환한다.
	 * @return atchFileId
	 */
	public String getAtchFileId() {
		return atchFileId;
	}

	/**
	 * 첨부파일ID을(를) 설정한다.
	 * @param atchFileId
	 */
	public void setAtchFileId(String atchFileId) {
		this.atchFileId = atchFileId;
	}

	/**
	 * 원파일명을(를) 반환한다.
	 * @return orignlFileNm
	 */
	public String getOrignlFileNm() {
		return orignlFileNm;
	}

	/**
	 * 원파일명을(를) 설정한다.
	 * @param orignlFileNm
	 */
	public void setOrignlFileNm(String orignlFileNm) {
		this.orignlFileNm = orignlFileNm;
	}

	/**
	 * 확장자을(를) 반환한다.
	 * @return fileExtsn
	 */
	public String getFileExtsn() {
		return fileExtsn;
	}

	/**
	 * 확장자을(를) 설정한다.
	 * @param fileExtsn
	 */
	public void setFileExtsn(String fileExtsn) {
		this.fileExtsn = fileExtsn;
	}

	/**
	 * 파일크기을(를) 반환한다.
	 * @return fileSize
	 */
	public String getFileSize() {
		return fileSize;
	}

	/**
	 * 파일크기을(를) 설정한다.
	 * @param fileSize
	 */
	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}

	/**
	 * 등록자을(를) 반환한다.
	 * @return uploadUserId
	 */
	public String getUploadUserId() {
		return uploadUserId;
	}

	/**
	 * 등록자을(를) 설정한다.
	 * @param uploadUserId
	 */
	public void setUploadUserId(String uploadUserId) {
		this.uploadUserId = uploadUserId;
	}

	/**
	 * 등록일자을(를) 반환한다.
	 * @return uploadDt
	 */
	public String getUploadDt() {
		return uploadDt;
	}

	/**
	 * 등록일자을(를) 설정한다.
	 * @param uploadDt
	 */
	public void setUploadDt(String uploadDt) {
		this.uploadDt = uploadDt;
	}

	/**
	 * 삭제여부을(를) 반환한다.
	 * @return delYn
	 */
	public String getDelYn() {
		return delYn;
	}

	/**
	 * 삭제여부을(를) 설정한다.
	 * @param delYn
	 */
	public void setDelYn(String delYn) {
		this.delYn = delYn;
	}

	/**
	 * 등록자ID을(를) 반환한다.
	 * @return regId
	 */
	public String getRegId() {
		return regId;
	}

	/**
	 * 등록자ID을(를) 설정한다.
	 * @param regId
	 */
	public void setRegId(String regId) {
		this.regId = regId;
	}

	/**
	 * 등록일시을(를) 반환한다.
	 * @return regDt
	 */
	public String getRegDt() {
		return regDt;
	}

	/**
	 * 등록일시을(를) 설정한다.
	 * @param regDt
	 */
	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	/**
	 * 수정자ID을(를) 반환한다.
	 * @return updId
	 */
	public String getUpdId() {
		return updId;
	}

	/**
	 * 수정자ID을(를) 설정한다.
	 * @param updId
	 */
	public void setUpdId(String updId) {
		this.updId = updId;
	}

	/**
	 * 수정일시을(를) 반환한다.
	 * @return updDt
	 */
	public String getUpdDt() {
		return updDt;
	}

	/**
	 * 수정일시을(를) 설정한다.
	 * @param updDt
	 */
	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
