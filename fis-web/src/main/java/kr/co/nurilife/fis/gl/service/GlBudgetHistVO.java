package kr.co.nurilife.fis.gl.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlBudgetHistVO.java
 * @Description : 예산 변경이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     김성훈         최초생성
 * @ 2014.03.21     정수진         CSR-2014-0403 성능 개선(인덱스 힌트 추가)
 * @ 2019.04.14     황보람         CSR-2019-0439 조회조건 추가
 * @ 2020.09.06     정수진         CSR-2020-0146 예외처리 보완
 * @ 2020.09.07     임재현         CSR-2020-0791 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlBudgetHistVO extends CmmDefaultVO {

	private static final long serialVersionUID = 258829959523556281L;

	/** 예산번호 */
	private String budgetNo;

	/** 이력순번 */
	private String histSeq;

	/** 예산명 */
	private String budgetNm;

	/** 최초예산액 */
	private String orgBudgetAmt;

	/** 변경구분 */
	private String chgTypeCd;

	/** 변경전상태 */
	private String befStatCd;

	/** 변경후상태 */
	private String aftStatCd;

	/** 변경전값 */
	private String befValueCn;

	/** 변경후값 */
	private String aftValueCn;

	/** 변경사유 */
	private String chgReasonCn;

	/** 변경자 */
	private String chgUserId;

	/** 변경일시 */
	private String chgDt;

	/** 변경IP */
	private String chgIp;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getBudgetNo() {
		return budgetNo;
	}

	public void setBudgetNo(String budgetNo) {
		this.budgetNo = budgetNo;
	}

	public String getHistSeq() {
		return histSeq;
	}

	public void setHistSeq(String histSeq) {
		this.histSeq = histSeq;
	}

	public String getBudgetNm() {
		return budgetNm;
	}

	public void setBudgetNm(String budgetNm) {
		this.budgetNm = budgetNm;
	}

	public String getOrgBudgetAmt() {
		return orgBudgetAmt;
	}

	public void setOrgBudgetAmt(String orgBudgetAmt) {
		this.orgBudgetAmt = orgBudgetAmt;
	}

	public String getChgTypeCd() {
		return chgTypeCd;
	}

	public void setChgTypeCd(String chgTypeCd) {
		this.chgTypeCd = chgTypeCd;
	}

	public String getBefStatCd() {
		return befStatCd;
	}

	public void setBefStatCd(String befStatCd) {
		this.befStatCd = befStatCd;
	}

	public String getAftStatCd() {
		return aftStatCd;
	}

	public void setAftStatCd(String aftStatCd) {
		this.aftStatCd = aftStatCd;
	}

	public String getBefValueCn() {
		return befValueCn;
	}

	public void setBefValueCn(String befValueCn) {
		this.befValueCn = befValueCn;
	}

	public String getAftValueCn() {
		return aftValueCn;
	}

	public void setAftValueCn(String aftValueCn) {
		this.aftValueCn = aftValueCn;
	}

	public String getChgReasonCn() {
		return chgReasonCn;
	}

	public void setChgReasonCn(String chgReasonCn) {
		this.chgReasonCn = chgReasonCn;
	}

	public String getChgUserId() {
		return chgUserId;
	}

	public void setChgUserId(String chgUserId) {
		this.chgUserId = chgUserId;
	}

	public String getChgDt() {
		return chgDt;
	}

	public void setChgDt(String chgDt) {
		this.chgDt = chgDt;
	}

	public String getChgIp() {
		return chgIp;
	}

	public void setChgIp(String chgIp) {
		this.chgIp = chgIp;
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
