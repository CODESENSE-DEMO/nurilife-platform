package kr.co.nurilife.dws.gv.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvAccessGrantVO.java
 * @Description : 데이터권한 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     오지은         최초생성
 * @ 2022.07.16     신미경         CSR-2022-0583 화면 항목 변경
 * @ 2024.11.17     한승우         CSR-2024-0625 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GvAccessGrantVO extends CmmDefaultVO {

	private static final long serialVersionUID = 972281880614087933L;

	/** 권한번호 */
	private String grantNo;

	/** 사용자ID */
	private String userId;

	/** 사용자명 */
	private String userNm;

	/** 테이블명 */
	private String tableNm;

	/** 권한유형 */
	private String grantTypeCd;

	/** 신청일자 */
	private String reqDt;

	/** 권한시작일자 */
	private String grantStartDt;

	/** 권한종료일자 */
	private String grantEndDt;

	/** 사용목적 */
	private String purposeCn;

	/** 조회제한건수 */
	private String rowLimitCnt;

	/** 마스킹여부 */
	private String maskYn;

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
	 * 권한번호을(를) 반환한다.
	 * @return grantNo
	 */
	public String getGrantNo() {
		return grantNo;
	}

	/**
	 * 권한번호을(를) 설정한다.
	 * @param grantNo
	 */
	public void setGrantNo(String grantNo) {
		this.grantNo = grantNo;
	}

	/**
	 * 사용자ID을(를) 반환한다.
	 * @return userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * 사용자ID을(를) 설정한다.
	 * @param userId
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * 사용자명을(를) 반환한다.
	 * @return userNm
	 */
	public String getUserNm() {
		return userNm;
	}

	/**
	 * 사용자명을(를) 설정한다.
	 * @param userNm
	 */
	public void setUserNm(String userNm) {
		this.userNm = userNm;
	}

	/**
	 * 테이블명을(를) 반환한다.
	 * @return tableNm
	 */
	public String getTableNm() {
		return tableNm;
	}

	/**
	 * 테이블명을(를) 설정한다.
	 * @param tableNm
	 */
	public void setTableNm(String tableNm) {
		this.tableNm = tableNm;
	}

	/**
	 * 권한유형을(를) 반환한다.
	 * @return grantTypeCd
	 */
	public String getGrantTypeCd() {
		return grantTypeCd;
	}

	/**
	 * 권한유형을(를) 설정한다.
	 * @param grantTypeCd
	 */
	public void setGrantTypeCd(String grantTypeCd) {
		this.grantTypeCd = grantTypeCd;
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
	 * 권한시작일자을(를) 반환한다.
	 * @return grantStartDt
	 */
	public String getGrantStartDt() {
		return grantStartDt;
	}

	/**
	 * 권한시작일자을(를) 설정한다.
	 * @param grantStartDt
	 */
	public void setGrantStartDt(String grantStartDt) {
		this.grantStartDt = grantStartDt;
	}

	/**
	 * 권한종료일자을(를) 반환한다.
	 * @return grantEndDt
	 */
	public String getGrantEndDt() {
		return grantEndDt;
	}

	/**
	 * 권한종료일자을(를) 설정한다.
	 * @param grantEndDt
	 */
	public void setGrantEndDt(String grantEndDt) {
		this.grantEndDt = grantEndDt;
	}

	/**
	 * 사용목적을(를) 반환한다.
	 * @return purposeCn
	 */
	public String getPurposeCn() {
		return purposeCn;
	}

	/**
	 * 사용목적을(를) 설정한다.
	 * @param purposeCn
	 */
	public void setPurposeCn(String purposeCn) {
		this.purposeCn = purposeCn;
	}

	/**
	 * 조회제한건수을(를) 반환한다.
	 * @return rowLimitCnt
	 */
	public String getRowLimitCnt() {
		return rowLimitCnt;
	}

	/**
	 * 조회제한건수을(를) 설정한다.
	 * @param rowLimitCnt
	 */
	public void setRowLimitCnt(String rowLimitCnt) {
		this.rowLimitCnt = rowLimitCnt;
	}

	/**
	 * 마스킹여부을(를) 반환한다.
	 * @return maskYn
	 */
	public String getMaskYn() {
		return maskYn;
	}

	/**
	 * 마스킹여부을(를) 설정한다.
	 * @param maskYn
	 */
	public void setMaskYn(String maskYn) {
		this.maskYn = maskYn;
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
