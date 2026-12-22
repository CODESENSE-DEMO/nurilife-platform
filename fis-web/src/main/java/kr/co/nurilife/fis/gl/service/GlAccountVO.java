package kr.co.nurilife.fis.gl.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountVO.java
 * @Description : 계정과목 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     장혜린         최초생성
 * @ 2014.07.08     강민호         CSR-2014-0141 조회조건 추가
 * @ 2015.02.04     신미경         CSR-2015-0881 개인정보 마스킹 적용
 * @ 2022.06.14     조은비         CSR-2022-0275 조회조건 추가
 * @ 2022.11.10     김성훈         CSR-2022-0766 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlAccountVO extends CmmDefaultVO {

	private static final long serialVersionUID = 584911271176018972L;

	/** 계정코드 */
	private String acctCd;

	/** 계정명 */
	private String acctNm;

	/** 상위계정 */
	private String upperAcctCd;

	/** 계정유형 */
	private String acctTypeCd;

	/** 차대구분 */
	private String drCrCd;

	/** 관리항목필수여부 */
	private String mgmtItemYn;

	/** 예산통제여부 */
	private String budgetCtrlYn;

	/** 사용시작일 */
	private String useStartDt;

	/** 사용종료일 */
	private String useEndDt;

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

	public String getAcctCd() {
		return acctCd;
	}

	public void setAcctCd(String acctCd) {
		this.acctCd = acctCd;
	}

	public String getAcctNm() {
		return acctNm;
	}

	public void setAcctNm(String acctNm) {
		this.acctNm = acctNm;
	}

	public String getUpperAcctCd() {
		return upperAcctCd;
	}

	public void setUpperAcctCd(String upperAcctCd) {
		this.upperAcctCd = upperAcctCd;
	}

	public String getAcctTypeCd() {
		return acctTypeCd;
	}

	public void setAcctTypeCd(String acctTypeCd) {
		this.acctTypeCd = acctTypeCd;
	}

	public String getDrCrCd() {
		return drCrCd;
	}

	public void setDrCrCd(String drCrCd) {
		this.drCrCd = drCrCd;
	}

	public String getMgmtItemYn() {
		return mgmtItemYn;
	}

	public void setMgmtItemYn(String mgmtItemYn) {
		this.mgmtItemYn = mgmtItemYn;
	}

	public String getBudgetCtrlYn() {
		return budgetCtrlYn;
	}

	public void setBudgetCtrlYn(String budgetCtrlYn) {
		this.budgetCtrlYn = budgetCtrlYn;
	}

	public String getUseStartDt() {
		return useStartDt;
	}

	public void setUseStartDt(String useStartDt) {
		this.useStartDt = useStartDt;
	}

	public String getUseEndDt() {
		return useEndDt;
	}

	public void setUseEndDt(String useEndDt) {
		this.useEndDt = useEndDt;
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
