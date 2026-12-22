package kr.co.nurilife.cpt.bd.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdNoticeVO.java
 * @Description : 공지사항 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     김성훈         최초생성
 * @ 2020.07.20     강민호         CSR-2020-0228 페이징 오류 수정
 * @ 2021.02.16     황보람         CSR-2021-0473 화면 항목 변경
 * @ 2021.06.16     김성훈         CSR-2021-0808 불필요 로그 정리
 * @ 2024.09.08     장혜린         CSR-2024-0748 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BdNoticeVO extends CmmDefaultVO {

	private static final long serialVersionUID = 167794106206648342L;

	/** 공지번호 */
	private String noticeNo;

	/** 공지제목 */
	private String noticeNm;

	/** 공지내용 */
	private String noticeCn;

	/** 공지유형 */
	private String noticeTypeCd;

	/** 게시시작일자 */
	private String startDt;

	/** 게시종료일자 */
	private String endDt;

	/** 조회수 */
	private String viewCnt;

	/** 상단고정여부 */
	private String topYn;

	/** 팝업여부 */
	private String popupYn;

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
	 * 공지번호을(를) 반환한다.
	 * @return noticeNo
	 */
	public String getNoticeNo() {
		return noticeNo;
	}

	/**
	 * 공지번호을(를) 설정한다.
	 * @param noticeNo
	 */
	public void setNoticeNo(String noticeNo) {
		this.noticeNo = noticeNo;
	}

	/**
	 * 공지제목을(를) 반환한다.
	 * @return noticeNm
	 */
	public String getNoticeNm() {
		return noticeNm;
	}

	/**
	 * 공지제목을(를) 설정한다.
	 * @param noticeNm
	 */
	public void setNoticeNm(String noticeNm) {
		this.noticeNm = noticeNm;
	}

	/**
	 * 공지내용을(를) 반환한다.
	 * @return noticeCn
	 */
	public String getNoticeCn() {
		return noticeCn;
	}

	/**
	 * 공지내용을(를) 설정한다.
	 * @param noticeCn
	 */
	public void setNoticeCn(String noticeCn) {
		this.noticeCn = noticeCn;
	}

	/**
	 * 공지유형을(를) 반환한다.
	 * @return noticeTypeCd
	 */
	public String getNoticeTypeCd() {
		return noticeTypeCd;
	}

	/**
	 * 공지유형을(를) 설정한다.
	 * @param noticeTypeCd
	 */
	public void setNoticeTypeCd(String noticeTypeCd) {
		this.noticeTypeCd = noticeTypeCd;
	}

	/**
	 * 게시시작일자을(를) 반환한다.
	 * @return startDt
	 */
	public String getStartDt() {
		return startDt;
	}

	/**
	 * 게시시작일자을(를) 설정한다.
	 * @param startDt
	 */
	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	/**
	 * 게시종료일자을(를) 반환한다.
	 * @return endDt
	 */
	public String getEndDt() {
		return endDt;
	}

	/**
	 * 게시종료일자을(를) 설정한다.
	 * @param endDt
	 */
	public void setEndDt(String endDt) {
		this.endDt = endDt;
	}

	/**
	 * 조회수을(를) 반환한다.
	 * @return viewCnt
	 */
	public String getViewCnt() {
		return viewCnt;
	}

	/**
	 * 조회수을(를) 설정한다.
	 * @param viewCnt
	 */
	public void setViewCnt(String viewCnt) {
		this.viewCnt = viewCnt;
	}

	/**
	 * 상단고정여부을(를) 반환한다.
	 * @return topYn
	 */
	public String getTopYn() {
		return topYn;
	}

	/**
	 * 상단고정여부을(를) 설정한다.
	 * @param topYn
	 */
	public void setTopYn(String topYn) {
		this.topYn = topYn;
	}

	/**
	 * 팝업여부을(를) 반환한다.
	 * @return popupYn
	 */
	public String getPopupYn() {
		return popupYn;
	}

	/**
	 * 팝업여부을(를) 설정한다.
	 * @param popupYn
	 */
	public void setPopupYn(String popupYn) {
		this.popupYn = popupYn;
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
