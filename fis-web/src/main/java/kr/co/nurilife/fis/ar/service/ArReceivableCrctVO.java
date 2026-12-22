package kr.co.nurilife.fis.ar.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArReceivableCrctVO.java
 * @Description : 미수채권 정정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     윤태식         최초생성
 * @ 2020.09.04     박지영         CSR-2020-0555 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ArReceivableCrctVO extends CmmDefaultVO {

	private static final long serialVersionUID = 671317647976880658L;

	/** 채권번호 */
	private String recvNo;

	/** 정정순번 */
	private String crctSeq;

	/** 채무자명 */
	private String debtorNm;

	/** 원금금액 */
	private String principalAmt;

	/** 정정구분 */
	private String crctTypeCd;

	/** 정정항목명 */
	private String crctItemNm;

	/** 정정전내용 */
	private String befCrctCn;

	/** 정정후내용 */
	private String aftCrctCn;

	/** 정정전금액 */
	private String befCrctAmt;

	/** 정정후금액 */
	private String aftCrctAmt;

	/** 정정사유 */
	private String crctReasonCn;

	/** 정정자 */
	private String crctUserId;

	/** 정정일자 */
	private String crctDt;

	/** 승인여부 */
	private String aprvYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getRecvNo() {
		return recvNo;
	}

	public void setRecvNo(String recvNo) {
		this.recvNo = recvNo;
	}

	public String getCrctSeq() {
		return crctSeq;
	}

	public void setCrctSeq(String crctSeq) {
		this.crctSeq = crctSeq;
	}

	public String getDebtorNm() {
		return debtorNm;
	}

	public void setDebtorNm(String debtorNm) {
		this.debtorNm = debtorNm;
	}

	public String getPrincipalAmt() {
		return principalAmt;
	}

	public void setPrincipalAmt(String principalAmt) {
		this.principalAmt = principalAmt;
	}

	public String getCrctTypeCd() {
		return crctTypeCd;
	}

	public void setCrctTypeCd(String crctTypeCd) {
		this.crctTypeCd = crctTypeCd;
	}

	public String getCrctItemNm() {
		return crctItemNm;
	}

	public void setCrctItemNm(String crctItemNm) {
		this.crctItemNm = crctItemNm;
	}

	public String getBefCrctCn() {
		return befCrctCn;
	}

	public void setBefCrctCn(String befCrctCn) {
		this.befCrctCn = befCrctCn;
	}

	public String getAftCrctCn() {
		return aftCrctCn;
	}

	public void setAftCrctCn(String aftCrctCn) {
		this.aftCrctCn = aftCrctCn;
	}

	public String getBefCrctAmt() {
		return befCrctAmt;
	}

	public void setBefCrctAmt(String befCrctAmt) {
		this.befCrctAmt = befCrctAmt;
	}

	public String getAftCrctAmt() {
		return aftCrctAmt;
	}

	public void setAftCrctAmt(String aftCrctAmt) {
		this.aftCrctAmt = aftCrctAmt;
	}

	public String getCrctReasonCn() {
		return crctReasonCn;
	}

	public void setCrctReasonCn(String crctReasonCn) {
		this.crctReasonCn = crctReasonCn;
	}

	public String getCrctUserId() {
		return crctUserId;
	}

	public void setCrctUserId(String crctUserId) {
		this.crctUserId = crctUserId;
	}

	public String getCrctDt() {
		return crctDt;
	}

	public void setCrctDt(String crctDt) {
		this.crctDt = crctDt;
	}

	public String getAprvYn() {
		return aprvYn;
	}

	public void setAprvYn(String aprvYn) {
		this.aprvYn = aprvYn;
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
