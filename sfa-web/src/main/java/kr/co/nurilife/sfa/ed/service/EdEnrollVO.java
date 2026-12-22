package kr.co.nurilife.sfa.ed.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdEnrollVO.java
 * @Description : 수강신청 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     강민호         최초생성
 * @ 2016.07.21     권혁진         CSR-2016-0238 정렬순서 변경
 * @ 2018.10.26     신미경         CSR-2018-0046 상품 개정 반영
 * @ 2024.11.27     신미경         CSR-2024-0237 권한 체크 추가
 * @ 2024.12.10     이정민         CSR-2024-0780 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdEnrollVO extends CmmDefaultVO {

	private static final long serialVersionUID = 529659975345143398L;

	/** 수강번호 */
	private String enrollNo;

	/** 과정번호 */
	private String courseNo;

	/** 설계사코드 */
	private String agentCd;

	/** 설계사명 */
	private String agentNm;

	/** 신청일자 */
	private String applyDt;

	/** 출석률 */
	private String attendRate;

	/** 평가점수 */
	private String score;

	/** 수료여부 */
	private String passYn;

	/** 수료증번호 */
	private String certNo;

	/** 수료일자 */
	private String finishDt;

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
	 * 수강번호을(를) 반환한다.
	 * @return enrollNo
	 */
	public String getEnrollNo() {
		return enrollNo;
	}

	/**
	 * 수강번호을(를) 설정한다.
	 * @param enrollNo
	 */
	public void setEnrollNo(String enrollNo) {
		this.enrollNo = enrollNo;
	}

	/**
	 * 과정번호을(를) 반환한다.
	 * @return courseNo
	 */
	public String getCourseNo() {
		return courseNo;
	}

	/**
	 * 과정번호을(를) 설정한다.
	 * @param courseNo
	 */
	public void setCourseNo(String courseNo) {
		this.courseNo = courseNo;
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
	 * 설계사명을(를) 반환한다.
	 * @return agentNm
	 */
	public String getAgentNm() {
		return agentNm;
	}

	/**
	 * 설계사명을(를) 설정한다.
	 * @param agentNm
	 */
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	/**
	 * 신청일자을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 신청일자을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 출석률을(를) 반환한다.
	 * @return attendRate
	 */
	public String getAttendRate() {
		return attendRate;
	}

	/**
	 * 출석률을(를) 설정한다.
	 * @param attendRate
	 */
	public void setAttendRate(String attendRate) {
		this.attendRate = attendRate;
	}

	/**
	 * 평가점수을(를) 반환한다.
	 * @return score
	 */
	public String getScore() {
		return score;
	}

	/**
	 * 평가점수을(를) 설정한다.
	 * @param score
	 */
	public void setScore(String score) {
		this.score = score;
	}

	/**
	 * 수료여부을(를) 반환한다.
	 * @return passYn
	 */
	public String getPassYn() {
		return passYn;
	}

	/**
	 * 수료여부을(를) 설정한다.
	 * @param passYn
	 */
	public void setPassYn(String passYn) {
		this.passYn = passYn;
	}

	/**
	 * 수료증번호을(를) 반환한다.
	 * @return certNo
	 */
	public String getCertNo() {
		return certNo;
	}

	/**
	 * 수료증번호을(를) 설정한다.
	 * @param certNo
	 */
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	/**
	 * 수료일자을(를) 반환한다.
	 * @return finishDt
	 */
	public String getFinishDt() {
		return finishDt;
	}

	/**
	 * 수료일자을(를) 설정한다.
	 * @param finishDt
	 */
	public void setFinishDt(String finishDt) {
		this.finishDt = finishDt;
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
