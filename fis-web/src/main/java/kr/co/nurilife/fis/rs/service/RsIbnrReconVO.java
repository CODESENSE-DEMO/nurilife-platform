package kr.co.nurilife.fis.rs.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsIbnrReconVO.java
 * @Description : 미보고발생손해액 대사 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     황보람         최초생성
 * @ 2016.10.17     권혁진         CSR-2016-0165 검색조건 기본값 변경
 * @ 2018.05.11     신미경         CSR-2018-0304 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsIbnrReconVO extends CmmDefaultVO {

	private static final long serialVersionUID = 511124392991233132L;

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

	public String getReconDt() {
		return reconDt;
	}

	public void setReconDt(String reconDt) {
		this.reconDt = reconDt;
	}

	public String getReconSeq() {
		return reconSeq;
	}

	public void setReconSeq(String reconSeq) {
		this.reconSeq = reconSeq;
	}

	public String getSrcSysCd() {
		return srcSysCd;
	}

	public void setSrcSysCd(String srcSysCd) {
		this.srcSysCd = srcSysCd;
	}

	public String getSrcCnt() {
		return srcCnt;
	}

	public void setSrcCnt(String srcCnt) {
		this.srcCnt = srcCnt;
	}

	public String getSrcAmt() {
		return srcAmt;
	}

	public void setSrcAmt(String srcAmt) {
		this.srcAmt = srcAmt;
	}

	public String getTgtCnt() {
		return tgtCnt;
	}

	public void setTgtCnt(String tgtCnt) {
		this.tgtCnt = tgtCnt;
	}

	public String getTgtAmt() {
		return tgtAmt;
	}

	public void setTgtAmt(String tgtAmt) {
		this.tgtAmt = tgtAmt;
	}

	public String getDiffCnt() {
		return diffCnt;
	}

	public void setDiffCnt(String diffCnt) {
		this.diffCnt = diffCnt;
	}

	public String getDiffAmt() {
		return diffAmt;
	}

	public void setDiffAmt(String diffAmt) {
		this.diffAmt = diffAmt;
	}

	public String getReconStatCd() {
		return reconStatCd;
	}

	public void setReconStatCd(String reconStatCd) {
		this.reconStatCd = reconStatCd;
	}

	public String getDiffReasonCn() {
		return diffReasonCn;
	}

	public void setDiffReasonCn(String diffReasonCn) {
		this.diffReasonCn = diffReasonCn;
	}

	public String getReconUserId() {
		return reconUserId;
	}

	public void setReconUserId(String reconUserId) {
		this.reconUserId = reconUserId;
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
