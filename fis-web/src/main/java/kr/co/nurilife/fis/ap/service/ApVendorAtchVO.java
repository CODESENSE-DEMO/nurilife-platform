package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApVendorAtchVO.java
 * @Description : 거래처 첨부 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     장혜린         최초생성
 * @ 2016.03.24     정수진         CSR-2016-0389 불필요 로그 정리
 * @ 2020.07.25     박지영         CSR-2020-0028 불필요 로그 정리
 * @ 2024.11.03     박지영         CSR-2024-0730 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApVendorAtchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 568341626264715353L;

	/** 거래처코드 */
	private String vendorCd;

	/** 첨부순번 */
	private String atchSeq;

	/** 거래처명 */
	private String vendorNm;

	/** 여신한도금액 */
	private String creditLimitAmt;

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

	public String getVendorCd() {
		return vendorCd;
	}

	public void setVendorCd(String vendorCd) {
		this.vendorCd = vendorCd;
	}

	public String getAtchSeq() {
		return atchSeq;
	}

	public void setAtchSeq(String atchSeq) {
		this.atchSeq = atchSeq;
	}

	public String getVendorNm() {
		return vendorNm;
	}

	public void setVendorNm(String vendorNm) {
		this.vendorNm = vendorNm;
	}

	public String getCreditLimitAmt() {
		return creditLimitAmt;
	}

	public void setCreditLimitAmt(String creditLimitAmt) {
		this.creditLimitAmt = creditLimitAmt;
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
