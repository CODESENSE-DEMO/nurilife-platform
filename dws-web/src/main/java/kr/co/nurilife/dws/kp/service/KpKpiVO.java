package kr.co.nurilife.dws.kp.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpKpiVO.java
 * @Description : 핵심지표 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     박지영         최초생성
 * @ 2019.04.27     박지영         CSR-2019-0473 상품 개정 반영
 * @ 2020.06.07     신미경         CSR-2020-0438 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class KpKpiVO extends CmmDefaultVO {

	private static final long serialVersionUID = 336177345194178016L;

	/** 지표번호 */
	private String kpiNo;

	/** 지표명 */
	private String kpiNm;

	/** 지표그룹 */
	private String kpiGrpCd;

	/** 산식 */
	private String formulaCn;

	/** 단위 */
	private String unitCd;

	/** 목표값 */
	private String targetVal;

	/** 실적값 */
	private String actualVal;

	/** 가중치율 */
	private String weightRate;

	/** 기준일자 */
	private String baseDt;

	/** 상향지표여부 */
	private String higherBetterYn;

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
	 * 지표번호을(를) 반환한다.
	 * @return kpiNo
	 */
	public String getKpiNo() {
		return kpiNo;
	}

	/**
	 * 지표번호을(를) 설정한다.
	 * @param kpiNo
	 */
	public void setKpiNo(String kpiNo) {
		this.kpiNo = kpiNo;
	}

	/**
	 * 지표명을(를) 반환한다.
	 * @return kpiNm
	 */
	public String getKpiNm() {
		return kpiNm;
	}

	/**
	 * 지표명을(를) 설정한다.
	 * @param kpiNm
	 */
	public void setKpiNm(String kpiNm) {
		this.kpiNm = kpiNm;
	}

	/**
	 * 지표그룹을(를) 반환한다.
	 * @return kpiGrpCd
	 */
	public String getKpiGrpCd() {
		return kpiGrpCd;
	}

	/**
	 * 지표그룹을(를) 설정한다.
	 * @param kpiGrpCd
	 */
	public void setKpiGrpCd(String kpiGrpCd) {
		this.kpiGrpCd = kpiGrpCd;
	}

	/**
	 * 산식을(를) 반환한다.
	 * @return formulaCn
	 */
	public String getFormulaCn() {
		return formulaCn;
	}

	/**
	 * 산식을(를) 설정한다.
	 * @param formulaCn
	 */
	public void setFormulaCn(String formulaCn) {
		this.formulaCn = formulaCn;
	}

	/**
	 * 단위을(를) 반환한다.
	 * @return unitCd
	 */
	public String getUnitCd() {
		return unitCd;
	}

	/**
	 * 단위을(를) 설정한다.
	 * @param unitCd
	 */
	public void setUnitCd(String unitCd) {
		this.unitCd = unitCd;
	}

	/**
	 * 목표값을(를) 반환한다.
	 * @return targetVal
	 */
	public String getTargetVal() {
		return targetVal;
	}

	/**
	 * 목표값을(를) 설정한다.
	 * @param targetVal
	 */
	public void setTargetVal(String targetVal) {
		this.targetVal = targetVal;
	}

	/**
	 * 실적값을(를) 반환한다.
	 * @return actualVal
	 */
	public String getActualVal() {
		return actualVal;
	}

	/**
	 * 실적값을(를) 설정한다.
	 * @param actualVal
	 */
	public void setActualVal(String actualVal) {
		this.actualVal = actualVal;
	}

	/**
	 * 가중치율을(를) 반환한다.
	 * @return weightRate
	 */
	public String getWeightRate() {
		return weightRate;
	}

	/**
	 * 가중치율을(를) 설정한다.
	 * @param weightRate
	 */
	public void setWeightRate(String weightRate) {
		this.weightRate = weightRate;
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
	 * 상향지표여부을(를) 반환한다.
	 * @return higherBetterYn
	 */
	public String getHigherBetterYn() {
		return higherBetterYn;
	}

	/**
	 * 상향지표여부을(를) 설정한다.
	 * @param higherBetterYn
	 */
	public void setHigherBetterYn(String higherBetterYn) {
		this.higherBetterYn = higherBetterYn;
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
