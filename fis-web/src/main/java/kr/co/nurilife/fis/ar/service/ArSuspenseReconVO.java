package kr.co.nurilife.fis.ar.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArSuspenseReconVO.java
 * @Description : 가수금 대사 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     박지영         최초생성
 * @ 2013.04.14     서준호         CSR-2013-0736 개인정보 마스킹 적용
 * @ 2016.04.02     한승우         CSR-2016-0351 페이징 오류 수정
 * @ 2018.06.14     김성훈         CSR-2018-0545 조회조건 추가
 * @ 2024.01.07     한승우         CSR-2024-0803 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ArSuspenseReconVO extends CmmDefaultVO {

	private static final long serialVersionUID = 981971684170190719L;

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
