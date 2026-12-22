package kr.co.nurilife.fis.iv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvFundVO.java
 * @Description : 수익증권 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     황보람         최초생성
 * @ 2018.05.06     최동욱         CSR-2018-0535 상품 개정 반영
 * @ 2023.11.18     강민호         CSR-2023-0163 신규 상품 대응
 * @ 2024.06.19     장혜린         CSR-2024-0612 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class IvFundVO extends CmmDefaultVO {

	private static final long serialVersionUID = 428699338237852640L;

	/** 펀드번호 */
	private String fundNo;

	/** 펀드명 */
	private String fundNm;

	/** 운용사명 */
	private String mgmtCompNm;

	/** 매입일자 */
	private String buyDt;

	/** 매입좌수 */
	private String buyQty;

	/** 매입금액 */
	private String buyAmt;

	/** 기준가격 */
	private String basePrice;

	/** 평가금액 */
	private String evalAmt;

	/** 펀드유형 */
	private String fundTypeCd;

	/** 환헤지여부 */
	private String hedgeYn;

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

	public String getFundNo() {
		return fundNo;
	}

	public void setFundNo(String fundNo) {
		this.fundNo = fundNo;
	}

	public String getFundNm() {
		return fundNm;
	}

	public void setFundNm(String fundNm) {
		this.fundNm = fundNm;
	}

	public String getMgmtCompNm() {
		return mgmtCompNm;
	}

	public void setMgmtCompNm(String mgmtCompNm) {
		this.mgmtCompNm = mgmtCompNm;
	}

	public String getBuyDt() {
		return buyDt;
	}

	public void setBuyDt(String buyDt) {
		this.buyDt = buyDt;
	}

	public String getBuyQty() {
		return buyQty;
	}

	public void setBuyQty(String buyQty) {
		this.buyQty = buyQty;
	}

	public String getBuyAmt() {
		return buyAmt;
	}

	public void setBuyAmt(String buyAmt) {
		this.buyAmt = buyAmt;
	}

	public String getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(String basePrice) {
		this.basePrice = basePrice;
	}

	public String getEvalAmt() {
		return evalAmt;
	}

	public void setEvalAmt(String evalAmt) {
		this.evalAmt = evalAmt;
	}

	public String getFundTypeCd() {
		return fundTypeCd;
	}

	public void setFundTypeCd(String fundTypeCd) {
		this.fundTypeCd = fundTypeCd;
	}

	public String getHedgeYn() {
		return hedgeYn;
	}

	public void setHedgeYn(String hedgeYn) {
		this.hedgeYn = hedgeYn;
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
