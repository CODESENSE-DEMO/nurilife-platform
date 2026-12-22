package kr.co.nurilife.dws.st.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StEtlJobVO.java
 * @Description : 적재작업 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     조은비         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class StEtlJobVO extends CmmDefaultVO {

	private static final long serialVersionUID = 869263535508073628L;

	/** 작업번호 */
	private String etlJobNo;

	/** 작업명 */
	private String etlJobNm;

	/** 원천시스템 */
	private String srcSysCd;

	/** 원천테이블명 */
	private String srcTableNm;

	/** 대상테이블명 */
	private String tgtTableNm;

	/** 실행주기 */
	private String cycleCd;

	/** 기준일자 */
	private String baseDt;

	/** 추출건수 */
	private String readCnt;

	/** 적재건수 */
	private String writeCnt;

	/** 소요초 */
	private String elapsedSec;

	/** 병렬여부 */
	private String parallelYn;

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
	 * 작업번호을(를) 반환한다.
	 * @return etlJobNo
	 */
	public String getEtlJobNo() {
		return etlJobNo;
	}

	/**
	 * 작업번호을(를) 설정한다.
	 * @param etlJobNo
	 */
	public void setEtlJobNo(String etlJobNo) {
		this.etlJobNo = etlJobNo;
	}

	/**
	 * 작업명을(를) 반환한다.
	 * @return etlJobNm
	 */
	public String getEtlJobNm() {
		return etlJobNm;
	}

	/**
	 * 작업명을(를) 설정한다.
	 * @param etlJobNm
	 */
	public void setEtlJobNm(String etlJobNm) {
		this.etlJobNm = etlJobNm;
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
	 * 원천테이블명을(를) 반환한다.
	 * @return srcTableNm
	 */
	public String getSrcTableNm() {
		return srcTableNm;
	}

	/**
	 * 원천테이블명을(를) 설정한다.
	 * @param srcTableNm
	 */
	public void setSrcTableNm(String srcTableNm) {
		this.srcTableNm = srcTableNm;
	}

	/**
	 * 대상테이블명을(를) 반환한다.
	 * @return tgtTableNm
	 */
	public String getTgtTableNm() {
		return tgtTableNm;
	}

	/**
	 * 대상테이블명을(를) 설정한다.
	 * @param tgtTableNm
	 */
	public void setTgtTableNm(String tgtTableNm) {
		this.tgtTableNm = tgtTableNm;
	}

	/**
	 * 실행주기을(를) 반환한다.
	 * @return cycleCd
	 */
	public String getCycleCd() {
		return cycleCd;
	}

	/**
	 * 실행주기을(를) 설정한다.
	 * @param cycleCd
	 */
	public void setCycleCd(String cycleCd) {
		this.cycleCd = cycleCd;
	}

	/**
	 * 기준일자을(를) 반환한다.
	 * @return baseDt
	 */
	public String getBaseDt() {
		return baseDt;
	}

	/**
	 * 기준일자을(를) 설정한다.
	 * @param baseDt
	 */
	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
	}

	/**
	 * 추출건수을(를) 반환한다.
	 * @return readCnt
	 */
	public String getReadCnt() {
		return readCnt;
	}

	/**
	 * 추출건수을(를) 설정한다.
	 * @param readCnt
	 */
	public void setReadCnt(String readCnt) {
		this.readCnt = readCnt;
	}

	/**
	 * 적재건수을(를) 반환한다.
	 * @return writeCnt
	 */
	public String getWriteCnt() {
		return writeCnt;
	}

	/**
	 * 적재건수을(를) 설정한다.
	 * @param writeCnt
	 */
	public void setWriteCnt(String writeCnt) {
		this.writeCnt = writeCnt;
	}

	/**
	 * 소요초을(를) 반환한다.
	 * @return elapsedSec
	 */
	public String getElapsedSec() {
		return elapsedSec;
	}

	/**
	 * 소요초을(를) 설정한다.
	 * @param elapsedSec
	 */
	public void setElapsedSec(String elapsedSec) {
		this.elapsedSec = elapsedSec;
	}

	/**
	 * 병렬여부을(를) 반환한다.
	 * @return parallelYn
	 */
	public String getParallelYn() {
		return parallelYn;
	}

	/**
	 * 병렬여부을(를) 설정한다.
	 * @param parallelYn
	 */
	public void setParallelYn(String parallelYn) {
		this.parallelYn = parallelYn;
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
