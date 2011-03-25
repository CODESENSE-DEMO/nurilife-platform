package kr.co.nurilife.nbs.uw.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwHoldVO.java
 * @Description : 심사보류 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     윤태식         최초생성
 * @ 2016.06.04     박지영         CSR-2016-0736 차세대 전환 대응
 * @ 2016.12.22     한승우         CSR-2016-0321 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class UwHoldVO extends CmmDefaultVO {

	private static final long serialVersionUID = 728576427891643019L;

	/** 청약번호 */
	private String contNo;

	/** 보류순번 */
	private String holdSeq;

	/** 보류사유 */
	private String holdReasonCd;

	/** 보류상세 */
	private String holdReasonCn;

	/** 요청서류 */
	private String reqDocCd;

	/** 보류일 */
	private String holdDt;

	/** 해제일 */
	private String releaseDt;

	/** 보류자 */
	private String holdUserId;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getHoldSeq() {
		return holdSeq;
	}

	public void setHoldSeq(String holdSeq) {
		this.holdSeq = holdSeq;
	}

	public String getHoldReasonCd() {
		return holdReasonCd;
	}

	public void setHoldReasonCd(String holdReasonCd) {
		this.holdReasonCd = holdReasonCd;
	}

	public String getHoldReasonCn() {
		return holdReasonCn;
	}

	public void setHoldReasonCn(String holdReasonCn) {
		this.holdReasonCn = holdReasonCn;
	}

	public String getReqDocCd() {
		return reqDocCd;
	}

	public void setReqDocCd(String reqDocCd) {
		this.reqDocCd = reqDocCd;
	}

	public String getHoldDt() {
		return holdDt;
	}

	public void setHoldDt(String holdDt) {
		this.holdDt = holdDt;
	}

	public String getReleaseDt() {
		return releaseDt;
	}

	public void setReleaseDt(String releaseDt) {
		this.releaseDt = releaseDt;
	}

	public String getHoldUserId() {
		return holdUserId;
	}

	public void setHoldUserId(String holdUserId) {
		this.holdUserId = holdUserId;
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
