package kr.co.nurilife.dws.dq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityRuleVO.java
 * @Description : 품질규칙 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     한승우         최초생성
 * @ 2018.12.15     권혁진         CSR-2018-0640 검색조건 기본값 변경
 * @ 2020.02.27     황보람         CSR-2020-0713 차세대 전환 대응
 * @ 2023.04.09     한승우         CSR-2023-0786 화면 항목 변경
 * @ 2023.11.19     황보람         CSR-2023-0235 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DqQualityRuleVO extends CmmDefaultVO {

	private static final long serialVersionUID = 877365617460415777L;

	/** 규칙번호 */
	private String dqRuleNo;

	/** 규칙명 */
	private String dqRuleNm;

	/** 규칙유형 */
	private String ruleTypeCd;

	/** 테이블명 */
	private String tableNm;

	/** 컬럼명 */
	private String columnNm;

	/** 점검조건 */
	private String ruleSqlCn;

	/** 허용오류율 */
	private String thresholdRate;

	/** 적용일자 */
	private String applyDt;

	/** 심각도 */
	private String severityCd;

	/** 자동보정여부 */
	private String autoFixYn;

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
	 * 규칙번호을(를) 반환한다.
	 * @return dqRuleNo
	 */
	public String getDqRuleNo() {
		return dqRuleNo;
	}

	/**
	 * 규칙번호을(를) 설정한다.
	 * @param dqRuleNo
	 */
	public void setDqRuleNo(String dqRuleNo) {
		this.dqRuleNo = dqRuleNo;
	}

	/**
	 * 규칙명을(를) 반환한다.
	 * @return dqRuleNm
	 */
	public String getDqRuleNm() {
		return dqRuleNm;
	}

	/**
	 * 규칙명을(를) 설정한다.
	 * @param dqRuleNm
	 */
	public void setDqRuleNm(String dqRuleNm) {
		this.dqRuleNm = dqRuleNm;
	}

	/**
	 * 규칙유형을(를) 반환한다.
	 * @return ruleTypeCd
	 */
	public String getRuleTypeCd() {
		return ruleTypeCd;
	}

	/**
	 * 규칙유형을(를) 설정한다.
	 * @param ruleTypeCd
	 */
	public void setRuleTypeCd(String ruleTypeCd) {
		this.ruleTypeCd = ruleTypeCd;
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
	 * 점검조건을(를) 반환한다.
	 * @return ruleSqlCn
	 */
	public String getRuleSqlCn() {
		return ruleSqlCn;
	}

	/**
	 * 점검조건을(를) 설정한다.
	 * @param ruleSqlCn
	 */
	public void setRuleSqlCn(String ruleSqlCn) {
		this.ruleSqlCn = ruleSqlCn;
	}

	/**
	 * 허용오류율을(를) 반환한다.
	 * @return thresholdRate
	 */
	public String getThresholdRate() {
		return thresholdRate;
	}

	/**
	 * 허용오류율을(를) 설정한다.
	 * @param thresholdRate
	 */
	public void setThresholdRate(String thresholdRate) {
		this.thresholdRate = thresholdRate;
	}

	/**
	 * 적용일자을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일자을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 심각도을(를) 반환한다.
	 * @return severityCd
	 */
	public String getSeverityCd() {
		return severityCd;
	}

	/**
	 * 심각도을(를) 설정한다.
	 * @param severityCd
	 */
	public void setSeverityCd(String severityCd) {
		this.severityCd = severityCd;
	}

	/**
	 * 자동보정여부을(를) 반환한다.
	 * @return autoFixYn
	 */
	public String getAutoFixYn() {
		return autoFixYn;
	}

	/**
	 * 자동보정여부을(를) 설정한다.
	 * @param autoFixYn
	 */
	public void setAutoFixYn(String autoFixYn) {
		this.autoFixYn = autoFixYn;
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
