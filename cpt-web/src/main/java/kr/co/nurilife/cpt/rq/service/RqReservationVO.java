package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqReservationVO.java
 * @Description : 상담예약 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     장혜린         최초생성
 * @ 2020.01.05     정수진         CSR-2020-0214 컬럼 추가에 따른 수정
 * @ 2020.11.08     오지은         CSR-2020-0032 상품 개정 반영
 * @ 2021.10.11     박지영         CSR-2021-0395 컬럼 추가에 따른 수정
 * @ 2023.12.16     장혜린         CSR-2023-0785 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqReservationVO extends CmmDefaultVO {

	private static final long serialVersionUID = 362789795589477068L;

	/** 예약번호 */
	private String reserveNo;

	/** 회원번호 */
	private String memberNo;

	/** 회원명 */
	private String memberNm;

	/** 지점코드 */
	private String branchCd;

	/** 예약일자 */
	private String reserveDt;

	/** 예약시각 */
	private String reserveTm;

	/** 상담유형 */
	private String consultTypeCd;

	/** 연락처 */
	private String telNo;

	/** 방문여부 */
	private String visitYn;

	/** 미방문횟수 */
	private String noShowCnt;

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
	 * 예약번호을(를) 반환한다.
	 * @return reserveNo
	 */
	public String getReserveNo() {
		return reserveNo;
	}

	/**
	 * 예약번호을(를) 설정한다.
	 * @param reserveNo
	 */
	public void setReserveNo(String reserveNo) {
		this.reserveNo = reserveNo;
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
	 * 회원명을(를) 반환한다.
	 * @return memberNm
	 */
	public String getMemberNm() {
		return memberNm;
	}

	/**
	 * 회원명을(를) 설정한다.
	 * @param memberNm
	 */
	public void setMemberNm(String memberNm) {
		this.memberNm = memberNm;
	}

	/**
	 * 지점코드을(를) 반환한다.
	 * @return branchCd
	 */
	public String getBranchCd() {
		return branchCd;
	}

	/**
	 * 지점코드을(를) 설정한다.
	 * @param branchCd
	 */
	public void setBranchCd(String branchCd) {
		this.branchCd = branchCd;
	}

	/**
	 * 예약일자을(를) 반환한다.
	 * @return reserveDt
	 */
	public String getReserveDt() {
		return reserveDt;
	}

	/**
	 * 예약일자을(를) 설정한다.
	 * @param reserveDt
	 */
	public void setReserveDt(String reserveDt) {
		this.reserveDt = reserveDt;
	}

	/**
	 * 예약시각을(를) 반환한다.
	 * @return reserveTm
	 */
	public String getReserveTm() {
		return reserveTm;
	}

	/**
	 * 예약시각을(를) 설정한다.
	 * @param reserveTm
	 */
	public void setReserveTm(String reserveTm) {
		this.reserveTm = reserveTm;
	}

	/**
	 * 상담유형을(를) 반환한다.
	 * @return consultTypeCd
	 */
	public String getConsultTypeCd() {
		return consultTypeCd;
	}

	/**
	 * 상담유형을(를) 설정한다.
	 * @param consultTypeCd
	 */
	public void setConsultTypeCd(String consultTypeCd) {
		this.consultTypeCd = consultTypeCd;
	}

	/**
	 * 연락처을(를) 반환한다.
	 * @return telNo
	 */
	public String getTelNo() {
		return telNo;
	}

	/**
	 * 연락처을(를) 설정한다.
	 * @param telNo
	 */
	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	/**
	 * 방문여부을(를) 반환한다.
	 * @return visitYn
	 */
	public String getVisitYn() {
		return visitYn;
	}

	/**
	 * 방문여부을(를) 설정한다.
	 * @param visitYn
	 */
	public void setVisitYn(String visitYn) {
		this.visitYn = visitYn;
	}

	/**
	 * 미방문횟수을(를) 반환한다.
	 * @return noShowCnt
	 */
	public String getNoShowCnt() {
		return noShowCnt;
	}

	/**
	 * 미방문횟수을(를) 설정한다.
	 * @param noShowCnt
	 */
	public void setNoShowCnt(String noShowCnt) {
		this.noShowCnt = noShowCnt;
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
