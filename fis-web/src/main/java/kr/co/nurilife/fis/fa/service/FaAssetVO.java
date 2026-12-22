package kr.co.nurilife.fis.fa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaAssetVO.java
 * @Description : 고정자산 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     박지영         최초생성
 * @ 2015.03.03     황보람         CSR-2015-0296 성능 개선(인덱스 힌트 추가)
 * @ 2017.09.23     정수진         CSR-2017-0141 상품 개정 반영
 * @ 2020.04.07     서준호         CSR-2020-0357 페이징 오류 수정
 * @ 2021.02.01     권혁진         CSR-2021-0423 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FaAssetVO extends CmmDefaultVO {

	private static final long serialVersionUID = 867150961914884633L;

	/** 자산번호 */
	private String assetNo;

	/** 자산명 */
	private String assetNm;

	/** 자산유형 */
	private String assetTypeCd;

	/** 취득일자 */
	private String acquireDt;

	/** 취득금액 */
	private String acquireAmt;

	/** 잔존금액 */
	private String residualAmt;

	/** 내용연수 */
	private String usefulYy;

	/** 상각방법 */
	private String deprMethodCd;

	/** 상각누계금액 */
	private String deprAccumAmt;

	/** 설치장소 */
	private String locationNm;

	/** 보험가입여부 */
	private String insureYn;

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

	public String getAssetNo() {
		return assetNo;
	}

	public void setAssetNo(String assetNo) {
		this.assetNo = assetNo;
	}

	public String getAssetNm() {
		return assetNm;
	}

	public void setAssetNm(String assetNm) {
		this.assetNm = assetNm;
	}

	public String getAssetTypeCd() {
		return assetTypeCd;
	}

	public void setAssetTypeCd(String assetTypeCd) {
		this.assetTypeCd = assetTypeCd;
	}

	public String getAcquireDt() {
		return acquireDt;
	}

	public void setAcquireDt(String acquireDt) {
		this.acquireDt = acquireDt;
	}

	public String getAcquireAmt() {
		return acquireAmt;
	}

	public void setAcquireAmt(String acquireAmt) {
		this.acquireAmt = acquireAmt;
	}

	public String getResidualAmt() {
		return residualAmt;
	}

	public void setResidualAmt(String residualAmt) {
		this.residualAmt = residualAmt;
	}

	public String getUsefulYy() {
		return usefulYy;
	}

	public void setUsefulYy(String usefulYy) {
		this.usefulYy = usefulYy;
	}

	public String getDeprMethodCd() {
		return deprMethodCd;
	}

	public void setDeprMethodCd(String deprMethodCd) {
		this.deprMethodCd = deprMethodCd;
	}

	public String getDeprAccumAmt() {
		return deprAccumAmt;
	}

	public void setDeprAccumAmt(String deprAccumAmt) {
		this.deprAccumAmt = deprAccumAmt;
	}

	public String getLocationNm() {
		return locationNm;
	}

	public void setLocationNm(String locationNm) {
		this.locationNm = locationNm;
	}

	public String getInsureYn() {
		return insureYn;
	}

	public void setInsureYn(String insureYn) {
		this.insureYn = insureYn;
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
