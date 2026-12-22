package kr.co.nurilife.ccs.ws.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsSkillGroupVO.java
 * @Description : 스킬그룹 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     조은비         최초생성
 * @ 2019.12.01     황보람         CSR-2019-0765 금감원 지적사항 반영
 * @ 2022.01.26     김성훈         CSR-2022-0503 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsSkillGroupVO extends CmmDefaultVO {

	private static final long serialVersionUID = 526973975314502549L;

	/** 스킬번호 */
	private String skillNo;

	/** 스킬명 */
	private String skillNm;

	/** 스킬유형 */
	private String skillTypeCd;

	/** 우선순위 */
	private String priorityNo;

	/** 상담원수 */
	private String agentCnt;

	/** 목표응답초 */
	private String slaSec;

	/** 목표응대율 */
	private String targetRate;

	/** 초과전환스킬 */
	private String overflowSkillNo;

	/** 적용일자 */
	private String applyDt;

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

	public String getSkillNo() {
		return skillNo;
	}

	public void setSkillNo(String skillNo) {
		this.skillNo = skillNo;
	}

	public String getSkillNm() {
		return skillNm;
	}

	public void setSkillNm(String skillNm) {
		this.skillNm = skillNm;
	}

	public String getSkillTypeCd() {
		return skillTypeCd;
	}

	public void setSkillTypeCd(String skillTypeCd) {
		this.skillTypeCd = skillTypeCd;
	}

	public String getPriorityNo() {
		return priorityNo;
	}

	public void setPriorityNo(String priorityNo) {
		this.priorityNo = priorityNo;
	}

	public String getAgentCnt() {
		return agentCnt;
	}

	public void setAgentCnt(String agentCnt) {
		this.agentCnt = agentCnt;
	}

	public String getSlaSec() {
		return slaSec;
	}

	public void setSlaSec(String slaSec) {
		this.slaSec = slaSec;
	}

	public String getTargetRate() {
		return targetRate;
	}

	public void setTargetRate(String targetRate) {
		this.targetRate = targetRate;
	}

	public String getOverflowSkillNo() {
		return overflowSkillNo;
	}

	public void setOverflowSkillNo(String overflowSkillNo) {
		this.overflowSkillNo = overflowSkillNo;
	}

	public String getApplyDt() {
		return applyDt;
	}

	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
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
