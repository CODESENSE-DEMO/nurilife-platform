package kr.co.nurilife.ccs.qa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingTrgtVO.java
 * @Description : 녹취 처리대상 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     권혁진         최초생성
 * @ 2015.04.24     신미경         CSR-2015-0433 상품 개정 반영
 * @ 2018.07.11     윤태식         CSR-2018-0590 컬럼 추가에 따른 수정
 * @ 2020.01.02     임재현         CSR-2020-0043 권한 체크 추가
 * @ 2023.03.18     오지은         CSR-2023-0241 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaRecordingTrgtVO extends CmmDefaultVO {

	private static final long serialVersionUID = 609092314436672519L;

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

	public String getExtrDt() {
		return extrDt;
	}

	public void setExtrDt(String extrDt) {
		this.extrDt = extrDt;
	}

	public String getTrgtSeq() {
		return trgtSeq;
	}

	public void setTrgtSeq(String trgtSeq) {
		this.trgtSeq = trgtSeq;
	}

	public String getExtrCondCd() {
		return extrCondCd;
	}

	public void setExtrCondCd(String extrCondCd) {
		this.extrCondCd = extrCondCd;
	}

	public String getTrgtNo() {
		return trgtNo;
	}

	public void setTrgtNo(String trgtNo) {
		this.trgtNo = trgtNo;
	}

	public String getTrgtNm() {
		return trgtNm;
	}

	public void setTrgtNm(String trgtNm) {
		this.trgtNm = trgtNm;
	}

	public String getTrgtAmt() {
		return trgtAmt;
	}

	public void setTrgtAmt(String trgtAmt) {
		this.trgtAmt = trgtAmt;
	}

	public String getProcYn() {
		return procYn;
	}

	public void setProcYn(String procYn) {
		this.procYn = procYn;
	}

	public String getTrgtProcDt() {
		return trgtProcDt;
	}

	public void setTrgtProcDt(String trgtProcDt) {
		this.trgtProcDt = trgtProcDt;
	}

	public String getProcResultCd() {
		return procResultCd;
	}

	public void setProcResultCd(String procResultCd) {
		this.procResultCd = procResultCd;
	}

	public String getRetryCnt() {
		return retryCnt;
	}

	public void setRetryCnt(String retryCnt) {
		this.retryCnt = retryCnt;
	}

	public String getExcludeYn() {
		return excludeYn;
	}

	public void setExcludeYn(String excludeYn) {
		this.excludeYn = excludeYn;
	}

	public String getExcludeReasonCn() {
		return excludeReasonCn;
	}

	public void setExcludeReasonCn(String excludeReasonCn) {
		this.excludeReasonCn = excludeReasonCn;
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
