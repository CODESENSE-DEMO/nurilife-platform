package kr.co.nurilife.ccs.ws.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsForecastVO.java
 * @Description : 콜예측 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     황보람         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsForecastVO extends CmmDefaultVO {

	private static final long serialVersionUID = 250761670926488260L;

	/** 예측번호 */
	private String forecastNo;

	/** 예측일자 */
	private String baseDt;

	/** 시간대 */
	private String timeSlotCd;

	/** 예측명 */
	private String forecastNm;

	/** 예상콜수 */
	private String expectCnt;

	/** 실제콜수 */
	private String actualCnt;

	/** 평균처리초 */
	private String ahtSec;

	/** 필요상담원수 */
	private String needAgentCnt;

	/** 오차율 */
	private String errorRate;

	/** 휴일여부 */
	private String holidayYn;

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

	public String getForecastNo() {
		return forecastNo;
	}

	public void setForecastNo(String forecastNo) {
		this.forecastNo = forecastNo;
	}

	public String getBaseDt() {
		return baseDt;
	}

	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
	}

	public String getTimeSlotCd() {
		return timeSlotCd;
	}

	public void setTimeSlotCd(String timeSlotCd) {
		this.timeSlotCd = timeSlotCd;
	}

	public String getForecastNm() {
		return forecastNm;
	}

	public void setForecastNm(String forecastNm) {
		this.forecastNm = forecastNm;
	}

	public String getExpectCnt() {
		return expectCnt;
	}

	public void setExpectCnt(String expectCnt) {
		this.expectCnt = expectCnt;
	}

	public String getActualCnt() {
		return actualCnt;
	}

	public void setActualCnt(String actualCnt) {
		this.actualCnt = actualCnt;
	}

	public String getAhtSec() {
		return ahtSec;
	}

	public void setAhtSec(String ahtSec) {
		this.ahtSec = ahtSec;
	}

	public String getNeedAgentCnt() {
		return needAgentCnt;
	}

	public void setNeedAgentCnt(String needAgentCnt) {
		this.needAgentCnt = needAgentCnt;
	}

	public String getErrorRate() {
		return errorRate;
	}

	public void setErrorRate(String errorRate) {
		this.errorRate = errorRate;
	}

	public String getHolidayYn() {
		return holidayYn;
	}

	public void setHolidayYn(String holidayYn) {
		this.holidayYn = holidayYn;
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
