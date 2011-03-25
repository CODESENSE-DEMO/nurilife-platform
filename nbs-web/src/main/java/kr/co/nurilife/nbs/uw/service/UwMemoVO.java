package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwMemoVO.java
 * @Description : 심사메모 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.10     김성훈         최초생성
 * @ 2020.04.24     임재현         CSR-2020-0363 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwMemoVO extends CmmDefaultVO {

	private static final long serialVersionUID = 952302576552135237L;

	/** 청약번호 */
	private String contNo;

	/** 메모순번 */
	private String memoSeq;

	/** 메모내용 */
	private String memoCn;

	/** 비공개여부 */
	private String secretYn;

	/** 작성자 */
	private String writeUserId;

	/** 작성일시 */
	private String writeDt;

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

	public String getMemoSeq() {
		return memoSeq;
	}

	public void setMemoSeq(String memoSeq) {
		this.memoSeq = memoSeq;
	}

	public String getMemoCn() {
		return memoCn;
	}

	public void setMemoCn(String memoCn) {
		this.memoCn = memoCn;
	}

	public String getSecretYn() {
		return secretYn;
	}

	public void setSecretYn(String secretYn) {
		this.secretYn = secretYn;
	}

	public String getWriteUserId() {
		return writeUserId;
	}

	public void setWriteUserId(String writeUserId) {
		this.writeUserId = writeUserId;
	}

	public String getWriteDt() {
		return writeDt;
	}

	public void setWriteDt(String writeDt) {
		this.writeDt = writeDt;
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
