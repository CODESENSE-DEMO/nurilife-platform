package kr.co.nurilife.nbs.cl.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClClaimDocVO.java
 * @Description : 청구서류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     강민호         최초생성
 * @ 2021.02.25     최동욱         CSR-2021-0375 금감원 지적사항 반영
 * @ 2021.05.08     강민호         CSR-2021-0276 예외처리 보완
 * @ 2021.05.18     박지영         CSR-2021-0257 신규 상품 대응
 * @ 2023.03.11     조은비         CSR-2023-0204 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ClClaimDocVO extends CmmDefaultVO {

	private static final long serialVersionUID = 324626507191633258L;

	/** 청구번호 */
	private String claimNo;

	/** 서류순번 */
	private String docSeq;

	/** 서류유형 */
	private String docTypeCd;

	/** 첨부파일ID */
	private String atchFileId;

	/** 제출일 */
	private String submitDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 청구번호을(를) 반환한다.
	 * @return claimNo
	 */
	public String getClaimNo() {
		return claimNo;
	}

	/**
	 * 청구번호을(를) 설정한다.
	 * @param claimNo
	 */
	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	/**
	 * 서류순번을(를) 반환한다.
	 * @return docSeq
	 */
	public String getDocSeq() {
		return docSeq;
	}

	/**
	 * 서류순번을(를) 설정한다.
	 * @param docSeq
	 */
	public void setDocSeq(String docSeq) {
		this.docSeq = docSeq;
	}

	/**
	 * 서류유형을(를) 반환한다.
	 * @return docTypeCd
	 */
	public String getDocTypeCd() {
		return docTypeCd;
	}

	/**
	 * 서류유형을(를) 설정한다.
	 * @param docTypeCd
	 */
	public void setDocTypeCd(String docTypeCd) {
		this.docTypeCd = docTypeCd;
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
	 * 제출일을(를) 반환한다.
	 * @return submitDt
	 */
	public String getSubmitDt() {
		return submitDt;
	}

	/**
	 * 제출일을(를) 설정한다.
	 * @param submitDt
	 */
	public void setSubmitDt(String submitDt) {
		this.submitDt = submitDt;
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
