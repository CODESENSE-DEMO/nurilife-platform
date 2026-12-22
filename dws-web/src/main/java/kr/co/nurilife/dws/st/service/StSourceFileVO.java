package kr.co.nurilife.dws.st.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StSourceFileVO.java
 * @Description : 원천파일 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     황보람         최초생성
 * @ 2024.02.16     황보람         CSR-2024-0374 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class StSourceFileVO extends CmmDefaultVO {

	private static final long serialVersionUID = 952192019182526010L;

	/** 원천파일번호 */
	private String srcFileNo;

	/** 파일명 */
	private String fileNm;

	/** 원천시스템 */
	private String srcSysCd;

	/** 수신일자 */
	private String receiveDt;

	/** 라인수 */
	private String lineCnt;

	/** 파일크기 */
	private String fileSize;

	/** 체크섬 */
	private String checksumVal;

	/** 인코딩 */
	private String encodingCd;

	/** 레이아웃버전 */
	private String layoutVer;

	/** 압축여부 */
	private String compressYn;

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

	/**
	 * 원천파일번호을(를) 반환한다.
	 * @return srcFileNo
	 */
	public String getSrcFileNo() {
		return srcFileNo;
	}

	/**
	 * 원천파일번호을(를) 설정한다.
	 * @param srcFileNo
	 */
	public void setSrcFileNo(String srcFileNo) {
		this.srcFileNo = srcFileNo;
	}

	/**
	 * 파일명을(를) 반환한다.
	 * @return fileNm
	 */
	public String getFileNm() {
		return fileNm;
	}

	/**
	 * 파일명을(를) 설정한다.
	 * @param fileNm
	 */
	public void setFileNm(String fileNm) {
		this.fileNm = fileNm;
	}

	/**
	 * 원천시스템을(를) 반환한다.
	 * @return srcSysCd
	 */
	public String getSrcSysCd() {
		return srcSysCd;
	}

	/**
	 * 원천시스템을(를) 설정한다.
	 * @param srcSysCd
	 */
	public void setSrcSysCd(String srcSysCd) {
		this.srcSysCd = srcSysCd;
	}

	/**
	 * 수신일자을(를) 반환한다.
	 * @return receiveDt
	 */
	public String getReceiveDt() {
		return receiveDt;
	}

	/**
	 * 수신일자을(를) 설정한다.
	 * @param receiveDt
	 */
	public void setReceiveDt(String receiveDt) {
		this.receiveDt = receiveDt;
	}

	/**
	 * 라인수을(를) 반환한다.
	 * @return lineCnt
	 */
	public String getLineCnt() {
		return lineCnt;
	}

	/**
	 * 라인수을(를) 설정한다.
	 * @param lineCnt
	 */
	public void setLineCnt(String lineCnt) {
		this.lineCnt = lineCnt;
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
	 * 체크섬을(를) 반환한다.
	 * @return checksumVal
	 */
	public String getChecksumVal() {
		return checksumVal;
	}

	/**
	 * 체크섬을(를) 설정한다.
	 * @param checksumVal
	 */
	public void setChecksumVal(String checksumVal) {
		this.checksumVal = checksumVal;
	}

	/**
	 * 인코딩을(를) 반환한다.
	 * @return encodingCd
	 */
	public String getEncodingCd() {
		return encodingCd;
	}

	/**
	 * 인코딩을(를) 설정한다.
	 * @param encodingCd
	 */
	public void setEncodingCd(String encodingCd) {
		this.encodingCd = encodingCd;
	}

	/**
	 * 레이아웃버전을(를) 반환한다.
	 * @return layoutVer
	 */
	public String getLayoutVer() {
		return layoutVer;
	}

	/**
	 * 레이아웃버전을(를) 설정한다.
	 * @param layoutVer
	 */
	public void setLayoutVer(String layoutVer) {
		this.layoutVer = layoutVer;
	}

	/**
	 * 압축여부을(를) 반환한다.
	 * @return compressYn
	 */
	public String getCompressYn() {
		return compressYn;
	}

	/**
	 * 압축여부을(를) 설정한다.
	 * @param compressYn
	 */
	public void setCompressYn(String compressYn) {
		this.compressYn = compressYn;
	}

	/**
	 * 상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 처리자을(를) 반환한다.
	 * @return procUserId
	 */
	public String getProcUserId() {
		return procUserId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param procUserId
	 */
	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	/**
	 * 비고을(를) 반환한다.
	 * @return rmkCn
	 */
	public String getRmkCn() {
		return rmkCn;
	}

	/**
	 * 비고을(를) 설정한다.
	 * @param rmkCn
	 */
	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
