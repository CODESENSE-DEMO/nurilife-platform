package kr.co.nurilife.sfa.ed.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseTrgtVO.java
 * @Description : 교육과정 처리대상 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     박지영         최초생성
 * @ 2017.08.26     한승우         CSR-2017-0415 개인정보 마스킹 적용
 * @ 2020.05.11     임재현         CSR-2020-0067 조회조건 추가
 * @ 2020.08.13     한승우         CSR-2020-0776 신규 상품 대응
 * @ 2022.04.24     조은비         CSR-2022-0089 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdCourseTrgtVO extends CmmDefaultVO {

	private static final long serialVersionUID = 484296537184536959L;

	/** 추출일자 */
	private String extrDt;

	/** 대상순번 */
	private String trgtSeq;

	/** 추출조건 */
	private String extrCondCd;

	/** 대상번호 */
	private String trgtNo;

	/** 대상명 */
	private String trgtNm;

	/** 대상금액 */
	private String trgtAmt;

	/** 처리여부 */
	private String procYn;

	/** 처리일자 */
	private String trgtProcDt;

	/** 처리결과 */
	private String procResultCd;

	/** 재시도횟수 */
	private String retryCnt;

	/** 제외여부 */
	private String excludeYn;

	/** 제외사유 */
	private String excludeReasonCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 추출일자을(를) 반환한다.
	 * @return extrDt
	 */
	public String getExtrDt() {
		return extrDt;
	}

	/**
	 * 추출일자을(를) 설정한다.
	 * @param extrDt
	 */
	public void setExtrDt(String extrDt) {
		this.extrDt = extrDt;
	}

	/**
	 * 대상순번을(를) 반환한다.
	 * @return trgtSeq
	 */
	public String getTrgtSeq() {
		return trgtSeq;
	}

	/**
	 * 대상순번을(를) 설정한다.
	 * @param trgtSeq
	 */
	public void setTrgtSeq(String trgtSeq) {
		this.trgtSeq = trgtSeq;
	}

	/**
	 * 추출조건을(를) 반환한다.
	 * @return extrCondCd
	 */
	public String getExtrCondCd() {
		return extrCondCd;
	}

	/**
	 * 추출조건을(를) 설정한다.
	 * @param extrCondCd
	 */
	public void setExtrCondCd(String extrCondCd) {
		this.extrCondCd = extrCondCd;
	}

	/**
	 * 대상번호을(를) 반환한다.
	 * @return trgtNo
	 */
	public String getTrgtNo() {
		return trgtNo;
	}

	/**
	 * 대상번호을(를) 설정한다.
	 * @param trgtNo
	 */
	public void setTrgtNo(String trgtNo) {
		this.trgtNo = trgtNo;
	}

	/**
	 * 대상명을(를) 반환한다.
	 * @return trgtNm
	 */
	public String getTrgtNm() {
		return trgtNm;
	}

	/**
	 * 대상명을(를) 설정한다.
	 * @param trgtNm
	 */
	public void setTrgtNm(String trgtNm) {
		this.trgtNm = trgtNm;
	}

	/**
	 * 대상금액을(를) 반환한다.
	 * @return trgtAmt
	 */
	public String getTrgtAmt() {
		return trgtAmt;
	}

	/**
	 * 대상금액을(를) 설정한다.
	 * @param trgtAmt
	 */
	public void setTrgtAmt(String trgtAmt) {
		this.trgtAmt = trgtAmt;
	}

	/**
	 * 처리여부을(를) 반환한다.
	 * @return procYn
	 */
	public String getProcYn() {
		return procYn;
	}

	/**
	 * 처리여부을(를) 설정한다.
	 * @param procYn
	 */
	public void setProcYn(String procYn) {
		this.procYn = procYn;
	}

	/**
	 * 처리일자을(를) 반환한다.
	 * @return trgtProcDt
	 */
	public String getTrgtProcDt() {
		return trgtProcDt;
	}

	/**
	 * 처리일자을(를) 설정한다.
	 * @param trgtProcDt
	 */
	public void setTrgtProcDt(String trgtProcDt) {
		this.trgtProcDt = trgtProcDt;
	}

	/**
	 * 처리결과을(를) 반환한다.
	 * @return procResultCd
	 */
	public String getProcResultCd() {
		return procResultCd;
	}

	/**
	 * 처리결과을(를) 설정한다.
	 * @param procResultCd
	 */
	public void setProcResultCd(String procResultCd) {
		this.procResultCd = procResultCd;
	}

	/**
	 * 재시도횟수을(를) 반환한다.
	 * @return retryCnt
	 */
	public String getRetryCnt() {
		return retryCnt;
	}

	/**
	 * 재시도횟수을(를) 설정한다.
	 * @param retryCnt
	 */
	public void setRetryCnt(String retryCnt) {
		this.retryCnt = retryCnt;
	}

	/**
	 * 제외여부을(를) 반환한다.
	 * @return excludeYn
	 */
	public String getExcludeYn() {
		return excludeYn;
	}

	/**
	 * 제외여부을(를) 설정한다.
	 * @param excludeYn
	 */
	public void setExcludeYn(String excludeYn) {
		this.excludeYn = excludeYn;
	}

	/**
	 * 제외사유을(를) 반환한다.
	 * @return excludeReasonCn
	 */
	public String getExcludeReasonCn() {
		return excludeReasonCn;
	}

	/**
	 * 제외사유을(를) 설정한다.
	 * @param excludeReasonCn
	 */
	public void setExcludeReasonCn(String excludeReasonCn) {
		this.excludeReasonCn = excludeReasonCn;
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
