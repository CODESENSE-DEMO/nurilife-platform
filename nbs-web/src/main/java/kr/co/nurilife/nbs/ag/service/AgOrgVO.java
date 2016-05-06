package kr.co.nurilife.nbs.ag.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgOrgVO.java
 * @Description : 모집조직 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     황보람         최초생성
 * @ 2018.08.13     서준호         CSR-2018-0141 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AgOrgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 707487281401715025L;

	/** 조직코드 */
	private String orgCd;

	/** 조직명 */
	private String orgNm;

	/** 상위조직 */
	private String upperOrgCd;

	/** 조직유형 */
	private String orgTypeCd;

	/** 관리자 */
	private String managerCd;

	/** 사용여부 */
	private String useAt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 조직코드을(를) 반환한다.
	 * @return orgCd
	 */
	public String getOrgCd() {
		return orgCd;
	}

	/**
	 * 조직코드을(를) 설정한다.
	 * @param orgCd
	 */
	public void setOrgCd(String orgCd) {
		this.orgCd = orgCd;
	}

	/**
	 * 조직명을(를) 반환한다.
	 * @return orgNm
	 */
	public String getOrgNm() {
		return orgNm;
	}

	/**
	 * 조직명을(를) 설정한다.
	 * @param orgNm
	 */
	public void setOrgNm(String orgNm) {
		this.orgNm = orgNm;
	}

	/**
	 * 상위조직을(를) 반환한다.
	 * @return upperOrgCd
	 */
	public String getUpperOrgCd() {
		return upperOrgCd;
	}

	/**
	 * 상위조직을(를) 설정한다.
	 * @param upperOrgCd
	 */
	public void setUpperOrgCd(String upperOrgCd) {
		this.upperOrgCd = upperOrgCd;
	}

	/**
	 * 조직유형을(를) 반환한다.
	 * @return orgTypeCd
	 */
	public String getOrgTypeCd() {
		return orgTypeCd;
	}

	/**
	 * 조직유형을(를) 설정한다.
	 * @param orgTypeCd
	 */
	public void setOrgTypeCd(String orgTypeCd) {
		this.orgTypeCd = orgTypeCd;
	}

	/**
	 * 관리자을(를) 반환한다.
	 * @return managerCd
	 */
	public String getManagerCd() {
		return managerCd;
	}

	/**
	 * 관리자을(를) 설정한다.
	 * @param managerCd
	 */
	public void setManagerCd(String managerCd) {
		this.managerCd = managerCd;
	}

	/**
	 * 사용여부을(를) 반환한다.
	 * @return useAt
	 */
	public String getUseAt() {
		return useAt;
	}

	/**
	 * 사용여부을(를) 설정한다.
	 * @param useAt
	 */
	public void setUseAt(String useAt) {
		this.useAt = useAt;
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
