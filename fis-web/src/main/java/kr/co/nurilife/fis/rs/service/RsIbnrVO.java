package kr.co.nurilife.fis.rs.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsIbnrVO.java
 * @Description : 미보고발생손해액 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     김성훈         최초생성
 * @ 2013.03.09     장혜린         CSR-2013-0198 개인정보 마스킹 적용
 * @ 2022.07.14     신미경         CSR-2022-0788 개인정보 마스킹 적용
 * @ 2023.10.12     최동욱         CSR-2023-0793 개인정보 마스킹 적용
 * @ 2023.10.16     정수진         CSR-2023-0781 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsIbnrVO extends CmmDefaultVO {

	private static final long serialVersionUID = 313652710864521744L;

	/** 산출번호 */
	private String ibnrNo;

	/** 기준일자 */
	private String baseDt;

	/** 담보유형 */
	private String coverTypeCd;

	/** 사고연도 */
	private String accidentYy;

	/** 지급보험금액 */
	private String paidAmt;

	/** 개별추산금액 */
	private String caseReserveAmt;

	/** 미보고금액 */
	private String ibnrAmt;

	/** 진전계수 */
	private String devFactor;

	/** 산출방법 */
	private String methodCd;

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

	public String getIbnrNo() {
		return ibnrNo;
	}

	public void setIbnrNo(String ibnrNo) {
		this.ibnrNo = ibnrNo;
	}

	public String getBaseDt() {
		return baseDt;
	}

	public void setBaseDt(String baseDt) {
		this.baseDt = baseDt;
	}

	public String getCoverTypeCd() {
		return coverTypeCd;
	}

	public void setCoverTypeCd(String coverTypeCd) {
		this.coverTypeCd = coverTypeCd;
	}

	public String getAccidentYy() {
		return accidentYy;
	}

	public void setAccidentYy(String accidentYy) {
		this.accidentYy = accidentYy;
	}

	public String getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(String paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getCaseReserveAmt() {
		return caseReserveAmt;
	}

	public void setCaseReserveAmt(String caseReserveAmt) {
		this.caseReserveAmt = caseReserveAmt;
	}

	public String getIbnrAmt() {
		return ibnrAmt;
	}

	public void setIbnrAmt(String ibnrAmt) {
		this.ibnrAmt = ibnrAmt;
	}

	public String getDevFactor() {
		return devFactor;
	}

	public void setDevFactor(String devFactor) {
		this.devFactor = devFactor;
	}

	public String getMethodCd() {
		return methodCd;
	}

	public void setMethodCd(String methodCd) {
		this.methodCd = methodCd;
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
