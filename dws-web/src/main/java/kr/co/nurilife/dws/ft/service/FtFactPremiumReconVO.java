package kr.co.nurilife.dws.ft.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactPremiumReconVO.java
 * @Description : 수입보험료팩트 대사 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     정수진         최초생성
 * @ 2018.09.17     정수진         CSR-2018-0818 상품 개정 반영
 * @ 2018.11.15     최동욱         CSR-2018-0478 컬럼 추가에 따른 수정
 * @ 2019.07.18     오지은         CSR-2019-0594 불필요 로그 정리
 * @ 2022.12.26     장혜린         CSR-2022-0766 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactPremiumReconVO extends CmmDefaultVO {

	private static final long serialVersionUID = 700159309284585320L;

	/** 대사일자 */
	private String reconDt;

	/** 대사순번 */
	private String reconSeq;

	/** 원천시스템 */
	private String srcSysCd;

	/** 원천건수 */
	private String srcCnt;

	/** 원천금액 */
	private String srcAmt;

	/** 대상건수 */
	private String tgtCnt;

	/** 대상금액 */
	private String tgtAmt;

	/** 차이건수 */
	private String diffCnt;

	/** 차이금액 */
	private String diffAmt;

	/** 대사상태 */
	private String reconStatCd;

	/** 차이사유 */
	private String diffReasonCn;

	/** 대사자 */
	private String reconUserId;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 대사일자을(를) 반환한다.
	 * @return reconDt
	 */
	public String getReconDt() {
		return reconDt;
	}

	/**
	 * 대사일자을(를) 설정한다.
	 * @param reconDt
	 */
	public void setReconDt(String reconDt) {
		this.reconDt = reconDt;
	}

	/**
	 * 대사순번을(를) 반환한다.
	 * @return reconSeq
	 */
	public String getReconSeq() {
		return reconSeq;
	}

	/**
	 * 대사순번을(를) 설정한다.
	 * @param reconSeq
	 */
	public void setReconSeq(String reconSeq) {
		this.reconSeq = reconSeq;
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
	 * 원천건수을(를) 반환한다.
	 * @return srcCnt
	 */
	public String getSrcCnt() {
		return srcCnt;
	}

	/**
	 * 원천건수을(를) 설정한다.
	 * @param srcCnt
	 */
	public void setSrcCnt(String srcCnt) {
		this.srcCnt = srcCnt;
	}

	/**
	 * 원천금액을(를) 반환한다.
	 * @return srcAmt
	 */
	public String getSrcAmt() {
		return srcAmt;
	}

	/**
	 * 원천금액을(를) 설정한다.
	 * @param srcAmt
	 */
	public void setSrcAmt(String srcAmt) {
		this.srcAmt = srcAmt;
	}

	/**
	 * 대상건수을(를) 반환한다.
	 * @return tgtCnt
	 */
	public String getTgtCnt() {
		return tgtCnt;
	}

	/**
	 * 대상건수을(를) 설정한다.
	 * @param tgtCnt
	 */
	public void setTgtCnt(String tgtCnt) {
		this.tgtCnt = tgtCnt;
	}

	/**
	 * 대상금액을(를) 반환한다.
	 * @return tgtAmt
	 */
	public String getTgtAmt() {
		return tgtAmt;
	}

	/**
	 * 대상금액을(를) 설정한다.
	 * @param tgtAmt
	 */
	public void setTgtAmt(String tgtAmt) {
		this.tgtAmt = tgtAmt;
	}

	/**
	 * 차이건수을(를) 반환한다.
	 * @return diffCnt
	 */
	public String getDiffCnt() {
		return diffCnt;
	}

	/**
	 * 차이건수을(를) 설정한다.
	 * @param diffCnt
	 */
	public void setDiffCnt(String diffCnt) {
		this.diffCnt = diffCnt;
	}

	/**
	 * 차이금액을(를) 반환한다.
	 * @return diffAmt
	 */
	public String getDiffAmt() {
		return diffAmt;
	}

	/**
	 * 차이금액을(를) 설정한다.
	 * @param diffAmt
	 */
	public void setDiffAmt(String diffAmt) {
		this.diffAmt = diffAmt;
	}

	/**
	 * 대사상태을(를) 반환한다.
	 * @return reconStatCd
	 */
	public String getReconStatCd() {
		return reconStatCd;
	}

	/**
	 * 대사상태을(를) 설정한다.
	 * @param reconStatCd
	 */
	public void setReconStatCd(String reconStatCd) {
		this.reconStatCd = reconStatCd;
	}

	/**
	 * 차이사유을(를) 반환한다.
	 * @return diffReasonCn
	 */
	public String getDiffReasonCn() {
		return diffReasonCn;
	}

	/**
	 * 차이사유을(를) 설정한다.
	 * @param diffReasonCn
	 */
	public void setDiffReasonCn(String diffReasonCn) {
		this.diffReasonCn = diffReasonCn;
	}

	/**
	 * 대사자을(를) 반환한다.
	 * @return reconUserId
	 */
	public String getReconUserId() {
		return reconUserId;
	}

	/**
	 * 대사자을(를) 설정한다.
	 * @param reconUserId
	 */
	public void setReconUserId(String reconUserId) {
		this.reconUserId = reconUserId;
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
