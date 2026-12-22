package kr.co.nurilife.dws.gv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnAtchVO.java
 * @Description : 컬럼메타 첨부 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     임재현         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GvMetaColumnAtchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 177188582556115593L;

	/** 메타번호 */
	private String metaNo;

	/** 첨부순번 */
	private String atchSeq;

	/** 테이블명 */
	private String tableNm;

	/** 등록일자 */
	private String registDt;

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
	 * 메타번호을(를) 반환한다.
	 * @return metaNo
	 */
	public String getMetaNo() {
		return metaNo;
	}

	/**
	 * 메타번호을(를) 설정한다.
	 * @param metaNo
	 */
	public void setMetaNo(String metaNo) {
		this.metaNo = metaNo;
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
	 * 테이블명을(를) 반환한다.
	 * @return tableNm
	 */
	public String getTableNm() {
		return tableNm;
	}

	/**
	 * 테이블명을(를) 설정한다.
	 * @param tableNm
	 */
	public void setTableNm(String tableNm) {
		this.tableNm = tableNm;
	}

	/**
	 * 등록일자을(를) 반환한다.
	 * @return registDt
	 */
	public String getRegistDt() {
		return registDt;
	}

	/**
	 * 등록일자을(를) 설정한다.
	 * @param registDt
	 */
	public void setRegistDt(String registDt) {
		this.registDt = registDt;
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
