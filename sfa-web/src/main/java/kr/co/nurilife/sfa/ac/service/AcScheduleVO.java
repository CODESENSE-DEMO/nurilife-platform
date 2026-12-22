package kr.co.nurilife.sfa.ac.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcScheduleVO.java
 * @Description : 영업일정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     박지영         최초생성
 * @ 2016.01.10     장혜린         CSR-2016-0279 권한 체크 추가
 * @ 2018.08.17     한승우         CSR-2018-0662 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcScheduleVO extends CmmDefaultVO {

	private static final long serialVersionUID = 217230711700839771L;

	/** 일정번호 */
	private String scheduleNo;

	/** 설계사코드 */
	private String agentCd;

	/** 일정명 */
	private String scheduleNm;

	/** 시작일자 */
	private String startDt;

	/** 종료일자 */
	private String endDt;

	/** 일정유형 */
	private String scheduleTypeCd;

	/** 반복구분 */
	private String repeatCd;

	/** 알림분 */
	private String alarmMi;

	/** 공유여부 */
	private String shareYn;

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

	/**
	 * 일정번호을(를) 반환한다.
	 * @return scheduleNo
	 */
	public String getScheduleNo() {
		return scheduleNo;
	}

	/**
	 * 일정번호을(를) 설정한다.
	 * @param scheduleNo
	 */
	public void setScheduleNo(String scheduleNo) {
		this.scheduleNo = scheduleNo;
	}

	/**
	 * 설계사코드을(를) 반환한다.
	 * @return agentCd
	 */
	public String getAgentCd() {
		return agentCd;
	}

	/**
	 * 설계사코드을(를) 설정한다.
	 * @param agentCd
	 */
	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	/**
	 * 일정명을(를) 반환한다.
	 * @return scheduleNm
	 */
	public String getScheduleNm() {
		return scheduleNm;
	}

	/**
	 * 일정명을(를) 설정한다.
	 * @param scheduleNm
	 */
	public void setScheduleNm(String scheduleNm) {
		this.scheduleNm = scheduleNm;
	}

	/**
	 * 시작일자을(를) 반환한다.
	 * @return startDt
	 */
	public String getStartDt() {
		return startDt;
	}

	/**
	 * 시작일자을(를) 설정한다.
	 * @param startDt
	 */
	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	/**
	 * 종료일자을(를) 반환한다.
	 * @return endDt
	 */
	public String getEndDt() {
		return endDt;
	}

	/**
	 * 종료일자을(를) 설정한다.
	 * @param endDt
	 */
	public void setEndDt(String endDt) {
		this.endDt = endDt;
	}

	/**
	 * 일정유형을(를) 반환한다.
	 * @return scheduleTypeCd
	 */
	public String getScheduleTypeCd() {
		return scheduleTypeCd;
	}

	/**
	 * 일정유형을(를) 설정한다.
	 * @param scheduleTypeCd
	 */
	public void setScheduleTypeCd(String scheduleTypeCd) {
		this.scheduleTypeCd = scheduleTypeCd;
	}

	/**
	 * 반복구분을(를) 반환한다.
	 * @return repeatCd
	 */
	public String getRepeatCd() {
		return repeatCd;
	}

	/**
	 * 반복구분을(를) 설정한다.
	 * @param repeatCd
	 */
	public void setRepeatCd(String repeatCd) {
		this.repeatCd = repeatCd;
	}

	/**
	 * 알림분을(를) 반환한다.
	 * @return alarmMi
	 */
	public String getAlarmMi() {
		return alarmMi;
	}

	/**
	 * 알림분을(를) 설정한다.
	 * @param alarmMi
	 */
	public void setAlarmMi(String alarmMi) {
		this.alarmMi = alarmMi;
	}

	/**
	 * 공유여부을(를) 반환한다.
	 * @return shareYn
	 */
	public String getShareYn() {
		return shareYn;
	}

	/**
	 * 공유여부을(를) 설정한다.
	 * @param shareYn
	 */
	public void setShareYn(String shareYn) {
		this.shareYn = shareYn;
	}

	/**
	 * 상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 처리자을(를) 반환한다.
	 * @return procUserId
	 */
	public String getProcUserId() {
		return procUserId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param procUserId
	 */
	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	/**
	 * 비고을(를) 반환한다.
	 * @return rmkCn
	 */
	public String getRmkCn() {
		return rmkCn;
	}

	/**
	 * 비고을(를) 설정한다.
	 * @param rmkCn
	 */
	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
