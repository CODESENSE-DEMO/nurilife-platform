package kr.co.nurilife.dws.st.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StChangeLogVO.java
 * @Description : 변경분수집 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     윤태식         최초생성
 * @ 2018.08.06     황보람         CSR-2018-0576 예외처리 보완
 * @ 2023.03.01     오지은         CSR-2023-0026 페이징 오류 수정
 * @ 2023.08.15     조은비         CSR-2023-0085 예외처리 보완
 * @ 2023.08.22     정수진         CSR-2023-0613 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class StChangeLogVO extends CmmDefaultVO {

	private static final long serialVersionUID = 928216711037509381L;

	/** 수집번호 */
	private String changeLogNo;

	/** 원천테이블명 */
	private String srcTableNm;

	/** 수집일자 */
	private String captureDt;

	/** 등록건수 */
	private String insertCnt;

	/** 수정건수 */
	private String updateCnt;

	/** 삭제건수 */
	private String deleteCnt;

	/** 최종변경번호 */
	private String lastScnNo;

	/** 지연초 */
	private String delaySec;

	/** 전체적재여부 */
	private String fullLoadYn;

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
	 * 수집번호을(를) 반환한다.
	 * @return changeLogNo
	 */
	public String getChangeLogNo() {
		return changeLogNo;
	}

	/**
	 * 수집번호을(를) 설정한다.
	 * @param changeLogNo
	 */
	public void setChangeLogNo(String changeLogNo) {
		this.changeLogNo = changeLogNo;
	}

	/**
	 * 원천테이블명을(를) 반환한다.
	 * @return srcTableNm
	 */
	public String getSrcTableNm() {
		return srcTableNm;
	}

	/**
	 * 원천테이블명을(를) 설정한다.
	 * @param srcTableNm
	 */
	public void setSrcTableNm(String srcTableNm) {
		this.srcTableNm = srcTableNm;
	}

	/**
	 * 수집일자을(를) 반환한다.
	 * @return captureDt
	 */
	public String getCaptureDt() {
		return captureDt;
	}

	/**
	 * 수집일자을(를) 설정한다.
	 * @param captureDt
	 */
	public void setCaptureDt(String captureDt) {
		this.captureDt = captureDt;
	}

	/**
	 * 등록건수을(를) 반환한다.
	 * @return insertCnt
	 */
	public String getInsertCnt() {
		return insertCnt;
	}

	/**
	 * 등록건수을(를) 설정한다.
	 * @param insertCnt
	 */
	public void setInsertCnt(String insertCnt) {
		this.insertCnt = insertCnt;
	}

	/**
	 * 수정건수을(를) 반환한다.
	 * @return updateCnt
	 */
	public String getUpdateCnt() {
		return updateCnt;
	}

	/**
	 * 수정건수을(를) 설정한다.
	 * @param updateCnt
	 */
	public void setUpdateCnt(String updateCnt) {
		this.updateCnt = updateCnt;
	}

	/**
	 * 삭제건수을(를) 반환한다.
	 * @return deleteCnt
	 */
	public String getDeleteCnt() {
		return deleteCnt;
	}

	/**
	 * 삭제건수을(를) 설정한다.
	 * @param deleteCnt
	 */
	public void setDeleteCnt(String deleteCnt) {
		this.deleteCnt = deleteCnt;
	}

	/**
	 * 최종변경번호을(를) 반환한다.
	 * @return lastScnNo
	 */
	public String getLastScnNo() {
		return lastScnNo;
	}

	/**
	 * 최종변경번호을(를) 설정한다.
	 * @param lastScnNo
	 */
	public void setLastScnNo(String lastScnNo) {
		this.lastScnNo = lastScnNo;
	}

	/**
	 * 지연초을(를) 반환한다.
	 * @return delaySec
	 */
	public String getDelaySec() {
		return delaySec;
	}

	/**
	 * 지연초을(를) 설정한다.
	 * @param delaySec
	 */
	public void setDelaySec(String delaySec) {
		this.delaySec = delaySec;
	}

	/**
	 * 전체적재여부을(를) 반환한다.
	 * @return fullLoadYn
	 */
	public String getFullLoadYn() {
		return fullLoadYn;
	}

	/**
	 * 전체적재여부을(를) 설정한다.
	 * @param fullLoadYn
	 */
	public void setFullLoadYn(String fullLoadYn) {
		this.fullLoadYn = fullLoadYn;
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
