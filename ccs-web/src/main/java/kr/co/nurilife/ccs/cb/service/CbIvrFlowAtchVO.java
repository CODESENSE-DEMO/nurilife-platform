package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowAtchVO.java
 * @Description : ARS시나리오 첨부 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     조은비         최초생성
 * @ 2015.06.23     오지은         CSR-2015-0179 예외처리 보완
 * @ 2017.10.22     임재현         CSR-2017-0228 불필요 로그 정리
 * @ 2019.04.08     서준호         CSR-2019-0033 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbIvrFlowAtchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 832118027461649520L;

	/** 시나리오번호 */
	private String ivrFlowNo;

	/** 첨부순번 */
	private String atchSeq;

	/** 시나리오명 */
	private String ivrFlowNm;

	/** 적용시작일자 */
	private String applyStartDt;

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

	public String getIvrFlowNo() {
		return ivrFlowNo;
	}

	public void setIvrFlowNo(String ivrFlowNo) {
		this.ivrFlowNo = ivrFlowNo;
	}

	public String getAtchSeq() {
		return atchSeq;
	}

	public void setAtchSeq(String atchSeq) {
		this.atchSeq = atchSeq;
	}

	public String getIvrFlowNm() {
		return ivrFlowNm;
	}

	public void setIvrFlowNm(String ivrFlowNm) {
		this.ivrFlowNm = ivrFlowNm;
	}

	public String getApplyStartDt() {
		return applyStartDt;
	}

	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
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
