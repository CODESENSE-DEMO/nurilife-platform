package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqInquiryAtchVO.java
 * @Description : 온라인문의 첨부 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     임재현         최초생성
 * @ 2019.04.28     김성훈         CSR-2019-0859 불필요 로그 정리
 * @ 2020.02.18     신미경         CSR-2020-0026 금감원 지적사항 반영
 * @ 2021.03.25     신미경         CSR-2021-0888 페이징 오류 수정
 * @ 2023.11.15     박지영         CSR-2023-0413 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqInquiryAtchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 395966405805775420L;

	/** 문의번호 */
	private String inquiryNo;

	/** 첨부순번 */
	private String atchSeq;

	/** 회원명 */
	private String memberNm;

	/** 문의일자 */
	private String inquiryDt;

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
	 * 문의번호을(를) 반환한다.
	 * @return inquiryNo
	 */
	public String getInquiryNo() {
		return inquiryNo;
	}

	/**
	 * 문의번호을(를) 설정한다.
	 * @param inquiryNo
	 */
	public void setInquiryNo(String inquiryNo) {
		this.inquiryNo = inquiryNo;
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
	 * 회원명을(를) 반환한다.
	 * @return memberNm
	 */
	public String getMemberNm() {
		return memberNm;
	}

	/**
	 * 회원명을(를) 설정한다.
	 * @param memberNm
	 */
	public void setMemberNm(String memberNm) {
		this.memberNm = memberNm;
	}

	/**
	 * 문의일자을(를) 반환한다.
	 * @return inquiryDt
	 */
	public String getInquiryDt() {
		return inquiryDt;
	}

	/**
	 * 문의일자을(를) 설정한다.
	 * @param inquiryDt
	 */
	public void setInquiryDt(String inquiryDt) {
		this.inquiryDt = inquiryDt;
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
