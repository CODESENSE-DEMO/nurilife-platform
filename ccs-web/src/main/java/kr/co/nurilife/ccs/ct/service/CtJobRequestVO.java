package kr.co.nurilife.ccs.ct.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtJobRequestVO.java
 * @Description : 업무의뢰 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     이정민         최초생성
 * @ 2021.03.18     권혁진         CSR-2021-0202 불필요 로그 정리
 * @ 2022.05.25     서준호         CSR-2022-0795 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtJobRequestVO extends CmmDefaultVO {

	private static final long serialVersionUID = 522911495667796903L;

	/** 의뢰번호 */
	private String jobReqNo;

	/** 의뢰일자 */
	private String reqDt;

	/** 의뢰부서 */
	private String reqDeptCd;

	/** 처리부서 */
	private String procDeptCd;

	/** 의뢰제목 */
	private String jobReqNm;

	/** 업무유형 */
	private String jobTypeCd;

	/** 처리기한일자 */
	private String dueDt;

	/** 완료일자 */
	private String finishDt;

	/** 긴급여부 */
	private String urgentYn;

	/** 지연일수 */
	private String delayDays;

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

	public String getJobReqNo() {
		return jobReqNo;
	}

	public void setJobReqNo(String jobReqNo) {
		this.jobReqNo = jobReqNo;
	}

	public String getReqDt() {
		return reqDt;
	}

	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	public String getReqDeptCd() {
		return reqDeptCd;
	}

	public void setReqDeptCd(String reqDeptCd) {
		this.reqDeptCd = reqDeptCd;
	}

	public String getProcDeptCd() {
		return procDeptCd;
	}

	public void setProcDeptCd(String procDeptCd) {
		this.procDeptCd = procDeptCd;
	}

	public String getJobReqNm() {
		return jobReqNm;
	}

	public void setJobReqNm(String jobReqNm) {
		this.jobReqNm = jobReqNm;
	}

	public String getJobTypeCd() {
		return jobTypeCd;
	}

	public void setJobTypeCd(String jobTypeCd) {
		this.jobTypeCd = jobTypeCd;
	}

	public String getDueDt() {
		return dueDt;
	}

	public void setDueDt(String dueDt) {
		this.dueDt = dueDt;
	}

	public String getFinishDt() {
		return finishDt;
	}

	public void setFinishDt(String finishDt) {
		this.finishDt = finishDt;
	}

	public String getUrgentYn() {
		return urgentYn;
	}

	public void setUrgentYn(String urgentYn) {
		this.urgentYn = urgentYn;
	}

	public String getDelayDays() {
		return delayDays;
	}

	public void setDelayDays(String delayDays) {
		this.delayDays = delayDays;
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
