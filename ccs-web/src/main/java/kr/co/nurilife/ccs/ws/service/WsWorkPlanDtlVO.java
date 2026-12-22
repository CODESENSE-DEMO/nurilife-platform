package kr.co.nurilife.ccs.ws.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanDtlVO.java
 * @Description : 근무계획 상세 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     서준호         최초생성
 * @ 2017.06.16     오지은         CSR-2017-0496 성능 개선(인덱스 힌트 추가)
 * @ 2019.11.04     최동욱         CSR-2019-0034 불필요 로그 정리
 * @ 2021.04.12     오지은         CSR-2021-0255 화면 항목 변경
 * @ 2023.10.20     강민호         CSR-2023-0472 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsWorkPlanDtlVO extends CmmDefaultVO {

	private static final long serialVersionUID = 195740013584722522L;

	/** 근무계획번호 */
	private String workPlanNo;

	/** 상세순번 */
	private String dtlSeq;

	/** 상담원명 */
	private String agentNm;

	/** 근무일자 */
	private String workDt;

	/** 항목코드 */
	private String itemCd;

	/** 항목명 */
	private String itemNm;

	/** 항목유형 */
	private String itemTypeCd;

	/** 수량 */
	private String itemQty;

	/** 단위금액 */
	private String unitAmt;

	/** 상세금액 */
	private String dtlAmt;

	/** 관리번호 */
	private String mgmtNo;

	/** 정렬순서 */
	private String sortOrdr;

	/** 상세비고 */
	private String dtlRmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getWorkPlanNo() {
		return workPlanNo;
	}

	public void setWorkPlanNo(String workPlanNo) {
		this.workPlanNo = workPlanNo;
	}

	public String getDtlSeq() {
		return dtlSeq;
	}

	public void setDtlSeq(String dtlSeq) {
		this.dtlSeq = dtlSeq;
	}

	public String getAgentNm() {
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public String getWorkDt() {
		return workDt;
	}

	public void setWorkDt(String workDt) {
		this.workDt = workDt;
	}

	public String getItemCd() {
		return itemCd;
	}

	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	public String getItemNm() {
		return itemNm;
	}

	public void setItemNm(String itemNm) {
		this.itemNm = itemNm;
	}

	public String getItemTypeCd() {
		return itemTypeCd;
	}

	public void setItemTypeCd(String itemTypeCd) {
		this.itemTypeCd = itemTypeCd;
	}

	public String getItemQty() {
		return itemQty;
	}

	public void setItemQty(String itemQty) {
		this.itemQty = itemQty;
	}

	public String getUnitAmt() {
		return unitAmt;
	}

	public void setUnitAmt(String unitAmt) {
		this.unitAmt = unitAmt;
	}

	public String getDtlAmt() {
		return dtlAmt;
	}

	public void setDtlAmt(String dtlAmt) {
		this.dtlAmt = dtlAmt;
	}

	public String getMgmtNo() {
		return mgmtNo;
	}

	public void setMgmtNo(String mgmtNo) {
		this.mgmtNo = mgmtNo;
	}

	public String getSortOrdr() {
		return sortOrdr;
	}

	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
	}

	public String getDtlRmkCn() {
		return dtlRmkCn;
	}

	public void setDtlRmkCn(String dtlRmkCn) {
		this.dtlRmkCn = dtlRmkCn;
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
