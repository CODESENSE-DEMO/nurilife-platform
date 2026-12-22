package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbOutCallErrVO.java
 * @Description : 아웃바운드콜 오류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     임재현         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbOutCallErrVO extends CmmDefaultVO {

	private static final long serialVersionUID = 492092580750448236L;

	/** 발신번호 */
	private String outCallNo;

	/** 오류순번 */
	private String errSeq;

	/** 고객명 */
	private String custNm;

	/** 발신일자 */
	private String callDt;

	/** 오류코드 */
	private String errCd;

	/** 오류단계 */
	private String errStepCd;

	/** 오류명 */
	private String errNm;

	/** 오류내용 */
	private String errCn;

	/** 발생일시 */
	private String errDt;

	/** 재시도횟수 */
	private String retryCnt;

	/** 조치여부 */
	private String resolveYn;

	/** 조치자 */
	private String resolveUserId;

	/** 조치내용 */
	private String resolveCn;

	/** 조치일자 */
	private String resolveDt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getOutCallNo() {
		return outCallNo;
	}

	public void setOutCallNo(String outCallNo) {
		this.outCallNo = outCallNo;
	}

	public String getErrSeq() {
		return errSeq;
	}

	public void setErrSeq(String errSeq) {
		this.errSeq = errSeq;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getCallDt() {
		return callDt;
	}

	public void setCallDt(String callDt) {
		this.callDt = callDt;
	}

	public String getErrCd() {
		return errCd;
	}

	public void setErrCd(String errCd) {
		this.errCd = errCd;
	}

	public String getErrStepCd() {
		return errStepCd;
	}

	public void setErrStepCd(String errStepCd) {
		this.errStepCd = errStepCd;
	}

	public String getErrNm() {
		return errNm;
	}

	public void setErrNm(String errNm) {
		this.errNm = errNm;
	}

	public String getErrCn() {
		return errCn;
	}

	public void setErrCn(String errCn) {
		this.errCn = errCn;
	}

	public String getErrDt() {
		return errDt;
	}

	public void setErrDt(String errDt) {
		this.errDt = errDt;
	}

	public String getRetryCnt() {
		return retryCnt;
	}

	public void setRetryCnt(String retryCnt) {
		this.retryCnt = retryCnt;
	}

	public String getResolveYn() {
		return resolveYn;
	}

	public void setResolveYn(String resolveYn) {
		this.resolveYn = resolveYn;
	}

	public String getResolveUserId() {
		return resolveUserId;
	}

	public void setResolveUserId(String resolveUserId) {
		this.resolveUserId = resolveUserId;
	}

	public String getResolveCn() {
		return resolveCn;
	}

	public void setResolveCn(String resolveCn) {
		this.resolveCn = resolveCn;
	}

	public String getResolveDt() {
		return resolveDt;
	}

	public void setResolveDt(String resolveDt) {
		this.resolveDt = resolveDt;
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
