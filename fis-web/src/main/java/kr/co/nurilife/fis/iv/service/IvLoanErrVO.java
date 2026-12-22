package kr.co.nurilife.fis.iv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvLoanErrVO.java
 * @Description : 대출자산 오류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     정수진         최초생성
 * @ 2015.03.16     최동욱         CSR-2015-0172 조회조건 추가
 * @ 2021.02.19     권혁진         CSR-2021-0096 조회조건 추가
 * @ 2023.09.27     장혜린         CSR-2023-0741 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class IvLoanErrVO extends CmmDefaultVO {

	private static final long serialVersionUID = 245220284050203592L;

	/** 대출번호 */
	private String loanNo;

	/** 오류순번 */
	private String errSeq;

	/** 차주명 */
	private String borrowerNm;

	/** 대출금액 */
	private String loanAmt;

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

	public String getLoanNo() {
		return loanNo;
	}

	public void setLoanNo(String loanNo) {
		this.loanNo = loanNo;
	}

	public String getErrSeq() {
		return errSeq;
	}

	public void setErrSeq(String errSeq) {
		this.errSeq = errSeq;
	}

	public String getBorrowerNm() {
		return borrowerNm;
	}

	public void setBorrowerNm(String borrowerNm) {
		this.borrowerNm = borrowerNm;
	}

	public String getLoanAmt() {
		return loanAmt;
	}

	public void setLoanAmt(String loanAmt) {
		this.loanAmt = loanAmt;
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
