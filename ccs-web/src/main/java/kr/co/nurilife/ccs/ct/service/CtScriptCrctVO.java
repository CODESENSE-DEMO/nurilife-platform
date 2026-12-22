package kr.co.nurilife.ccs.ct.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtScriptCrctVO.java
 * @Description : 상담스크립트 정정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     조은비         최초생성
 * @ 2015.12.19     정수진         CSR-2015-0451 불필요 로그 정리
 * @ 2022.01.25     서준호         CSR-2022-0660 조회조건 추가
 * @ 2023.05.19     강민호         CSR-2023-0321 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtScriptCrctVO extends CmmDefaultVO {

	private static final long serialVersionUID = 516079428730009196L;

	/** 스크립트번호 */
	private String scriptNo;

	/** 정정순번 */
	private String crctSeq;

	/** 스크립트명 */
	private String scriptNm;

	/** 적용시작일자 */
	private String applyStartDt;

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

	public String getScriptNo() {
		return scriptNo;
	}

	public void setScriptNo(String scriptNo) {
		this.scriptNo = scriptNo;
	}

	public String getCrctSeq() {
		return crctSeq;
	}

	public void setCrctSeq(String crctSeq) {
		this.crctSeq = crctSeq;
	}

	public String getScriptNm() {
		return scriptNm;
	}

	public void setScriptNm(String scriptNm) {
		this.scriptNm = scriptNm;
	}

	public String getApplyStartDt() {
		return applyStartDt;
	}

	public void setApplyStartDt(String applyStartDt) {
		this.applyStartDt = applyStartDt;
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
