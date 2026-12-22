package kr.co.nurilife.dws.gv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnVO.java
 * @Description : 컬럼메타 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GvMetaColumnVO extends CmmDefaultVO {

	private static final long serialVersionUID = 876765403961462385L;

	/** 메타번호 */
	private String metaNo;

	/** 테이블명 */
	private String tableNm;

	/** 컬럼명 */
	private String columnNm;

	/** 컬럼한글명 */
	private String columnKorNm;

	/** 데이터유형 */
	private String dataTypeCd;

	/** 데이터길이 */
	private String dataLen;

	/** 등록일자 */
	private String registDt;

	/** 개인정보여부 */
	private String personalYn;

	/** 암호화여부 */
	private String encryptYn;

	/** 도메인명 */
	private String domainNm;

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
	 * 메타번호을(를) 반환한다.
	 * @return metaNo
	 */
	public String getMetaNo() {
		return metaNo;
	}

	/**
	 * 메타번호을(를) 설정한다.
	 * @param metaNo
	 */
	public void setMetaNo(String metaNo) {
		this.metaNo = metaNo;
	}

	/**
	 * 테이블명을(를) 반환한다.
	 * @return tableNm
	 */
	public String getTableNm() {
		return tableNm;
	}

	/**
	 * 테이블명을(를) 설정한다.
	 * @param tableNm
	 */
	public void setTableNm(String tableNm) {
		this.tableNm = tableNm;
	}

	/**
	 * 컬럼명을(를) 반환한다.
	 * @return columnNm
	 */
	public String getColumnNm() {
		return columnNm;
	}

	/**
	 * 컬럼명을(를) 설정한다.
	 * @param columnNm
	 */
	public void setColumnNm(String columnNm) {
		this.columnNm = columnNm;
	}

	/**
	 * 컬럼한글명을(를) 반환한다.
	 * @return columnKorNm
	 */
	public String getColumnKorNm() {
		return columnKorNm;
	}

	/**
	 * 컬럼한글명을(를) 설정한다.
	 * @param columnKorNm
	 */
	public void setColumnKorNm(String columnKorNm) {
		this.columnKorNm = columnKorNm;
	}

	/**
	 * 데이터유형을(를) 반환한다.
	 * @return dataTypeCd
	 */
	public String getDataTypeCd() {
		return dataTypeCd;
	}

	/**
	 * 데이터유형을(를) 설정한다.
	 * @param dataTypeCd
	 */
	public void setDataTypeCd(String dataTypeCd) {
		this.dataTypeCd = dataTypeCd;
	}

	/**
	 * 데이터길이을(를) 반환한다.
	 * @return dataLen
	 */
	public String getDataLen() {
		return dataLen;
	}

	/**
	 * 데이터길이을(를) 설정한다.
	 * @param dataLen
	 */
	public void setDataLen(String dataLen) {
		this.dataLen = dataLen;
	}

	/**
	 * 등록일자을(를) 반환한다.
	 * @return registDt
	 */
	public String getRegistDt() {
		return registDt;
	}

	/**
	 * 등록일자을(를) 설정한다.
	 * @param registDt
	 */
	public void setRegistDt(String registDt) {
		this.registDt = registDt;
	}

	/**
	 * 개인정보여부을(를) 반환한다.
	 * @return personalYn
	 */
	public String getPersonalYn() {
		return personalYn;
	}

	/**
	 * 개인정보여부을(를) 설정한다.
	 * @param personalYn
	 */
	public void setPersonalYn(String personalYn) {
		this.personalYn = personalYn;
	}

	/**
	 * 암호화여부을(를) 반환한다.
	 * @return encryptYn
	 */
	public String getEncryptYn() {
		return encryptYn;
	}

	/**
	 * 암호화여부을(를) 설정한다.
	 * @param encryptYn
	 */
	public void setEncryptYn(String encryptYn) {
		this.encryptYn = encryptYn;
	}

	/**
	 * 도메인명을(를) 반환한다.
	 * @return domainNm
	 */
	public String getDomainNm() {
		return domainNm;
	}

	/**
	 * 도메인명을(를) 설정한다.
	 * @param domainNm
	 */
	public void setDomainNm(String domainNm) {
		this.domainNm = domainNm;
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
