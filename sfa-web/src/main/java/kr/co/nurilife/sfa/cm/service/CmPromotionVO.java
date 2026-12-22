package kr.co.nurilife.sfa.cm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionVO.java
 * @Description : 시책 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     김성훈         최초생성
 * @ 2019.03.16     권혁진         CSR-2019-0252 권한 체크 추가
 * @ 2020.12.15     오지은         CSR-2020-0790 신규 상품 대응
 * @ 2023.07.08     조은비         CSR-2023-0840 성능 개선(인덱스 힌트 추가)
 * @ 2024.03.01     조은비         CSR-2024-0117 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmPromotionVO extends CmmDefaultVO {

	private static final long serialVersionUID = 541388406075631796L;

	/** 시책번호 */
	private String promoNo;

	/** 시책명 */
	private String promoNm;

	/** 적용시작일자 */
	private String applyStartDt;

	/** 적용종료일자 */
	private String applyEndDt;

	/** 대상상품분류 */
	private String prodCatCd;

	/** 최소계약건수 */
	private String minContCnt;

	/** 최소보험료금액 */
	private String minPremAmt;

	/** 시상금액 */
	private String rewardAmt;

	/** 시상한도금액 */
	private String rewardLimitAmt;

	/** 중복시상여부 */
	private String dupYn;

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
	 * 시책번호을(를) 반환한다.
	 * @return promoNo
	 */
	public String getPromoNo() {
		return promoNo;
	}

	/**
	 * 시책번호을(를) 설정한다.
	 * @param promoNo
	 */
	public void setPromoNo(String promoNo) {
		this.promoNo = promoNo;
	}

	/**
	 * 시책명을(를) 반환한다.
	 * @return promoNm
	 */
	public String getPromoNm() {
		return promoNm;
	}

	/**
	 * 시책명을(를) 설정한다.
	 * @param promoNm
	 */
	public void setPromoNm(String promoNm) {
		this.promoNm = promoNm;
	}

	/**
	 * 적용시작일자을(를) 반환한다.
	 * @return applyStartDt
	 */
	public String getApplyStartDt() {
		return applyStartDt;
	}

	/**
	 * 적용시작일자을(를) 설정한다.
	 * @param applyStartDt
	 */
	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
	}

	/**
	 * 적용종료일자을(를) 반환한다.
	 * @return applyEndDt
	 */
	public String getApplyEndDt() {
		return applyEndDt;
	}

	/**
	 * 적용종료일자을(를) 설정한다.
	 * @param applyEndDt
	 */
	public void setApplyEndDt(String applyEndDt) {
		this.applyEndDt = applyEndDt;
	}

	/**
	 * 대상상품분류을(를) 반환한다.
	 * @return prodCatCd
	 */
	public String getProdCatCd() {
		return prodCatCd;
	}

	/**
	 * 대상상품분류을(를) 설정한다.
	 * @param prodCatCd
	 */
	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

	/**
	 * 최소계약건수을(를) 반환한다.
	 * @return minContCnt
	 */
	public String getMinContCnt() {
		return minContCnt;
	}

	/**
	 * 최소계약건수을(를) 설정한다.
	 * @param minContCnt
	 */
	public void setMinContCnt(String minContCnt) {
		this.minContCnt = minContCnt;
	}

	/**
	 * 최소보험료금액을(를) 반환한다.
	 * @return minPremAmt
	 */
	public String getMinPremAmt() {
		return minPremAmt;
	}

	/**
	 * 최소보험료금액을(를) 설정한다.
	 * @param minPremAmt
	 */
	public void setMinPremAmt(String minPremAmt) {
		this.minPremAmt = minPremAmt;
	}

	/**
	 * 시상금액을(를) 반환한다.
	 * @return rewardAmt
	 */
	public String getRewardAmt() {
		return rewardAmt;
	}

	/**
	 * 시상금액을(를) 설정한다.
	 * @param rewardAmt
	 */
	public void setRewardAmt(String rewardAmt) {
		this.rewardAmt = rewardAmt;
	}

	/**
	 * 시상한도금액을(를) 반환한다.
	 * @return rewardLimitAmt
	 */
	public String getRewardLimitAmt() {
		return rewardLimitAmt;
	}

	/**
	 * 시상한도금액을(를) 설정한다.
	 * @param rewardLimitAmt
	 */
	public void setRewardLimitAmt(String rewardLimitAmt) {
		this.rewardLimitAmt = rewardLimitAmt;
	}

	/**
	 * 중복시상여부을(를) 반환한다.
	 * @return dupYn
	 */
	public String getDupYn() {
		return dupYn;
	}

	/**
	 * 중복시상여부을(를) 설정한다.
	 * @param dupYn
	 */
	public void setDupYn(String dupYn) {
		this.dupYn = dupYn;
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
