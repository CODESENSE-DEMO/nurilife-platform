package kr.co.nurilife.fis.ap.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApPayReqAprvVO.java
 * @Description : 지급요청 결재 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     한승우         최초생성
 * @ 2014.04.23     한승우         CSR-2014-0046 예외처리 보완
 * @ 2018.04.20     신미경         CSR-2018-0080 불필요 로그 정리
 * @ 2019.08.21     한승우         CSR-2019-0575 화면 항목 변경
 * @ 2021.05.12     최동욱         CSR-2021-0220 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApPayReqAprvVO extends CmmDefaultVO {

	private static final long serialVersionUID = 467400702093998651L;

	/** 지급요청번호 */
	private String payReqNo;

	/** 결재순번 */
	private String aprvSeq;

	/** 거래처명 */
	private String vendorNm;

	/** 공급가액 */
	private String supplyAmt;

	/** 결재단계 */
	private String aprvStepCd;

	/** 결재자 */
	private String aprvUserId;

	/** 결재자명 */
	private String aprvUserNm;

	/** 요청자 */
	private String reqUserId;

	/** 요청일자 */
	private String reqDt;

	/** 결재일시 */
	private String aprvDt;

	/** 결재상태 */
	private String aprvStatCd;

	/** 결재의견 */
	private String aprvOpinionCn;

	/** 대결여부 */
	private String deputyYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getPayReqNo() {
		return payReqNo;
	}

	public void setPayReqNo(String payReqNo) {
		this.payReqNo = payReqNo;
	}

	public String getAprvSeq() {
		return aprvSeq;
	}

	public void setAprvSeq(String aprvSeq) {
		this.aprvSeq = aprvSeq;
	}

	public String getVendorNm() {
		return vendorNm;
	}

	public void setVendorNm(String vendorNm) {
		this.vendorNm = vendorNm;
	}

	public String getSupplyAmt() {
		return supplyAmt;
	}

	public void setSupplyAmt(String supplyAmt) {
		this.supplyAmt = supplyAmt;
	}

	public String getAprvStepCd() {
		return aprvStepCd;
	}

	public void setAprvStepCd(String aprvStepCd) {
		this.aprvStepCd = aprvStepCd;
	}

	public String getAprvUserId() {
		return aprvUserId;
	}

	public void setAprvUserId(String aprvUserId) {
		this.aprvUserId = aprvUserId;
	}

	public String getAprvUserNm() {
		return aprvUserNm;
	}

	public void setAprvUserNm(String aprvUserNm) {
		this.aprvUserNm = aprvUserNm;
	}

	public String getReqUserId() {
		return reqUserId;
	}

	public void setReqUserId(String reqUserId) {
		this.reqUserId = reqUserId;
	}

	public String getReqDt() {
		return reqDt;
	}

	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	public String getAprvDt() {
		return aprvDt;
	}

	public void setAprvDt(String aprvDt) {
		this.aprvDt = aprvDt;
	}

	public String getAprvStatCd() {
		return aprvStatCd;
	}

	public void setAprvStatCd(String aprvStatCd) {
		this.aprvStatCd = aprvStatCd;
	}

	public String getAprvOpinionCn() {
		return aprvOpinionCn;
	}

	public void setAprvOpinionCn(String aprvOpinionCn) {
		this.aprvOpinionCn = aprvOpinionCn;
	}

	public String getDeputyYn() {
		return deputyYn;
	}

	public void setDeputyYn(String deputyYn) {
		this.deputyYn = deputyYn;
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
