package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileVO.java
 * @Description : 이체파일 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     임재현         최초생성
 * @ 2015.02.20     임재현         CSR-2015-0320 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApTransferFileVO extends CmmDefaultVO {

	private static final long serialVersionUID = 607136887996377418L;

	/** 이체번호 */
	private String transferNo;

	/** 이체일자 */
	private String transferDt;

	/** 은행코드 */
	private String bankCd;

	/** 파일명 */
	private String fileNm;

	/** 총건수 */
	private String totCnt;

	/** 총금액 */
	private String totAmt;

	/** 정상건수 */
	private String normCnt;

	/** 정상금액 */
	private String normAmt;

	/** 불능건수 */
	private String errCnt;

	/** 전송여부 */
	private String sendYn;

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

	public String getTransferNo() {
		return transferNo;
	}

	public void setTransferNo(String transferNo) {
		this.transferNo = transferNo;
	}

	public String getTransferDt() {
		return transferDt;
	}

	public void setTransferDt(String transferDt) {
		this.transferDt = transferDt;
	}

	public String getBankCd() {
		return bankCd;
	}

	public void setBankCd(String bankCd) {
		this.bankCd = bankCd;
	}

	public String getFileNm() {
		return fileNm;
	}

	public void setFileNm(String fileNm) {
		this.fileNm = fileNm;
	}

	public String getTotCnt() {
		return totCnt;
	}

	public void setTotCnt(String totCnt) {
		this.totCnt = totCnt;
	}

	public String getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(String totAmt) {
		this.totAmt = totAmt;
	}

	public String getNormCnt() {
		return normCnt;
	}

	public void setNormCnt(String normCnt) {
		this.normCnt = normCnt;
	}

	public String getNormAmt() {
		return normAmt;
	}

	public void setNormAmt(String normAmt) {
		this.normAmt = normAmt;
	}

	public String getErrCnt() {
		return errCnt;
	}

	public void setErrCnt(String errCnt) {
		this.errCnt = errCnt;
	}

	public String getSendYn() {
		return sendYn;
	}

	public void setSendYn(String sendYn) {
		this.sendYn = sendYn;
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
