package kr.co.nurilife.ccs.qa.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingErrVO.java
 * @Description : 녹취 오류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     신미경         최초생성
 * @ 2015.04.20     황보람         CSR-2015-0281 권한 체크 추가
 * @ 2019.01.26     윤태식         CSR-2019-0221 정렬순서 변경
 * @ 2022.01.27     권혁진         CSR-2022-0775 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaRecordingErrVO extends CmmDefaultVO {

	private static final long serialVersionUID = 503068343136692687L;

	/** 녹취번호 */
	private String recordNo;

	/** 오류순번 */
	private String errSeq;

	/** 상담원명 */
	private String agentNm;

	/** 녹취일자 */
	private String recordDt;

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

	public String getRecordNo() {
		return recordNo;
	}

	public void setRecordNo(String recordNo) {
		this.recordNo = recordNo;
	}

	public String getErrSeq() {
		return errSeq;
	}

	public void setErrSeq(String errSeq) {
		this.errSeq = errSeq;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getRecordDt() {
		return recordDt;
	}

	public void setRecordDt(String recordDt) {
		this.recordDt = recordDt;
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
