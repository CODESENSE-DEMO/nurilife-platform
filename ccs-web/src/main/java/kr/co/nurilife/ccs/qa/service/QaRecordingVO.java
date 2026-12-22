package kr.co.nurilife.ccs.qa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingVO.java
 * @Description : 녹취 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     황보람         최초생성
 * @ 2022.09.13     강민호         CSR-2022-0086 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaRecordingVO extends CmmDefaultVO {

	private static final long serialVersionUID = 195811055355202272L;

	/** 녹취번호 */
	private String recordNo;

	/** 콜번호 */
	private String callNo;

	/** 녹취일자 */
	private String recordDt;

	/** 상담원명 */
	private String agentNm;

	/** 파일경로명 */
	private String filePathNm;

	/** 재생초 */
	private String playSec;

	/** 파일크기 */
	private String fileSize;

	/** 보존기한일자 */
	private String retentionDt;

	/** 암호화여부 */
	private String encryptYn;

	/** 문자변환여부 */
	private String sttYn;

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

	public String getRecordNo() {
		return recordNo;
	}

	public void setRecordNo(String recordNo) {
		this.recordNo = recordNo;
	}

	public String getCallNo() {
		return callNo;
	}

	public void setCallNo(String callNo) {
		this.callNo = callNo;
	}

	public String getRecordDt() {
		return recordDt;
	}

	public void setRecordDt(String recordDt) {
		this.recordDt = recordDt;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getFilePathNm() {
		return filePathNm;
	}

	public void setFilePathNm(String filePathNm) {
		this.filePathNm = filePathNm;
	}

	public String getPlaySec() {
		return playSec;
	}

	public void setPlaySec(String playSec) {
		this.playSec = playSec;
	}

	public String getFileSize() {
		return fileSize;
	}

	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}

	public String getRetentionDt() {
		return retentionDt;
	}

	public void setRetentionDt(String retentionDt) {
		this.retentionDt = retentionDt;
	}

	public String getEncryptYn() {
		return encryptYn;
	}

	public void setEncryptYn(String encryptYn) {
		this.encryptYn = encryptYn;
	}

	public String getSttYn() {
		return sttYn;
	}

	public void setSttYn(String sttYn) {
		this.sttYn = sttYn;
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
