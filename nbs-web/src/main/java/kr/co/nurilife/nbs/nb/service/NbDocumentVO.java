package kr.co.nurilife.nbs.nb.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbDocumentVO.java
 * @Description : 구비서류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     강민호         최초생성
 * @ 2023.06.07     최동욱         CSR-2023-0591 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbDocumentVO extends CmmDefaultVO {

	private static final long serialVersionUID = 547804887050820413L;

	/** 청약번호 */
	private String contNo;

	/** 서류순번 */
	private String docSeq;

	/** 서류유형 */
	private String docTypeCd;

	/** 제출여부 */
	private String submitYn;

	/** 제출일 */
	private String submitDt;

	/** 첨부파일ID */
	private String atchFileId;

	/** 확인자 */
	private String checkUserId;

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

	public String getDocSeq() {
		return docSeq;
	}

	public void setDocSeq(String docSeq) {
		this.docSeq = docSeq;
	}

	public String getDocTypeCd() {
		return docTypeCd;
	}

	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
	}

	public String getSubmitYn() {
		return submitYn;
	}

	public void setSubmitYn(String submitYn) {
		this.submitYn = submitYn;
	}

	public String getSubmitDt() {
		return submitDt;
	}

	public void setSubmitDt(String submitDt) {
		this.submitDt = submitDt;
	}

	public String getAtchFileId() {
		return atchFileId;
	}

	public void setAtchFileId(String atchFileId) {
		this.atchFileId = atchFileId;
	}

	public String getCheckUserId() {
		return checkUserId;
	}

	public void setCheckUserId(String checkUserId) {
		this.checkUserId = checkUserId;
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
