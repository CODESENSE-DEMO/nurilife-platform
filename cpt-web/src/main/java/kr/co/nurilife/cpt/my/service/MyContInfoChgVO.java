package kr.co.nurilife.cpt.my.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyContInfoChgVO.java
 * @Description : 계약정보변경 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MyContInfoChgVO extends CmmDefaultVO {

	private static final long serialVersionUID = 478607516349400378L;

	/** 변경신청번호 */
	private String chgReqNo;

	/** 계약번호 */
	private String contNo;

	/** 회원번호 */
	private String memberNo;

	/** 계약자명 */
	private String contractorNm;

	/** 변경항목 */
	private String chgItemCd;

	/** 변경전값 */
	private String befValueCn;

	/** 변경후값 */
	private String aftValueCn;

	/** 신청일자 */
	private String reqDt;

	/** 적용일자 */
	private String applyDt;

	/** 서류필요여부 */
	private String docNeedYn;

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

	/**
	 * 변경신청번호을(를) 반환한다.
	 * @return chgReqNo
	 */
	public String getChgReqNo() {
		return chgReqNo;
	}

	/**
	 * 변경신청번호을(를) 설정한다.
	 * @param chgReqNo
	 */
	public void setChgReqNo(String chgReqNo) {
		this.chgReqNo = chgReqNo;
	}

	/**
	 * 계약번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 계약번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 회원번호을(를) 반환한다.
	 * @return memberNo
	 */
	public String getMemberNo() {
		return memberNo;
	}

	/**
	 * 회원번호을(를) 설정한다.
	 * @param memberNo
	 */
	public void setMemberNo(String memberNo) {
		this.memberNo = memberNo;
	}

	/**
	 * 계약자명을(를) 반환한다.
	 * @return contractorNm
	 */
	public String getContractorNm() {
		return contractorNm;
	}

	/**
	 * 계약자명을(를) 설정한다.
	 * @param contractorNm
	 */
	public void setContractorNm(String contractorNm) {
		this.contractorNm = contractorNm;
	}

	/**
	 * 변경항목을(를) 반환한다.
	 * @return chgItemCd
	 */
	public String getChgItemCd() {
		return chgItemCd;
	}

	/**
	 * 변경항목을(를) 설정한다.
	 * @param chgItemCd
	 */
	public void setChgItemCd(String chgItemCd) {
		this.chgItemCd = chgItemCd;
	}

	/**
	 * 변경전값을(를) 반환한다.
	 * @return befValueCn
	 */
	public String getBefValueCn() {
		return befValueCn;
	}

	/**
	 * 변경전값을(를) 설정한다.
	 * @param befValueCn
	 */
	public void setBefValueCn(String befValueCn) {
		this.befValueCn = befValueCn;
	}

	/**
	 * 변경후값을(를) 반환한다.
	 * @return aftValueCn
	 */
	public String getAftValueCn() {
		return aftValueCn;
	}

	/**
	 * 변경후값을(를) 설정한다.
	 * @param aftValueCn
	 */
	public void setAftValueCn(String aftValueCn) {
		this.aftValueCn = aftValueCn;
	}

	/**
	 * 신청일자을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 신청일자을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 적용일자을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일자을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 서류필요여부을(를) 반환한다.
	 * @return docNeedYn
	 */
	public String getDocNeedYn() {
		return docNeedYn;
	}

	/**
	 * 서류필요여부을(를) 설정한다.
	 * @param docNeedYn
	 */
	public void setDocNeedYn(String docNeedYn) {
		this.docNeedYn = docNeedYn;
	}

	/**
	 * 상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 처리자을(를) 반환한다.
	 * @return procUserId
	 */
	public String getProcUserId() {
		return procUserId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param procUserId
	 */
	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	/**
	 * 비고을(를) 반환한다.
	 * @return rmkCn
	 */
	public String getRmkCn() {
		return rmkCn;
	}

	/**
	 * 비고을(를) 설정한다.
	 * @param rmkCn
	 */
	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
	}

	/**
	 * 등록자ID을(를) 반환한다.
	 * @return regId
	 */
	public String getRegId() {
		return regId;
	}

	/**
	 * 등록자ID을(를) 설정한다.
	 * @param regId
	 */
	public void setRegId(String regId) {
		this.regId = regId;
	}

	/**
	 * 등록일시을(를) 반환한다.
	 * @return regDt
	 */
	public String getRegDt() {
		return regDt;
	}

	/**
	 * 등록일시을(를) 설정한다.
	 * @param regDt
	 */
	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	/**
	 * 수정자ID을(를) 반환한다.
	 * @return updId
	 */
	public String getUpdId() {
		return updId;
	}

	/**
	 * 수정자ID을(를) 설정한다.
	 * @param updId
	 */
	public void setUpdId(String updId) {
		this.updId = updId;
	}

	/**
	 * 수정일시을(를) 반환한다.
	 * @return updDt
	 */
	public String getUpdDt() {
		return updDt;
	}

	/**
	 * 수정일시을(를) 설정한다.
	 * @param updDt
	 */
	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
