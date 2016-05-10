package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaLapseVO.java
 * @Description : 실효 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.27     이정민         최초생성
 * @ 2017.08.12     최동욱         CSR-2017-0464 불필요 로그 정리
 * @ 2021.07.09     장혜린         CSR-2021-0033 페이징 오류 수정
 * @ 2022.01.26     신미경         CSR-2022-0235 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaLapseVO extends CmmDefaultVO {

	private static final long serialVersionUID = 232510651479021071L;

	/** 증권번호 */
	private String contNo;

	/** 실효순번 */
	private String lapseSeq;

	/** 납입최고일 */
	private String noticeDt;

	/** 실효일 */
	private String lapseDt;

	/** 미납회차 */
	private String unpaidCnt;

	/** 통지방법 */
	private String noticeMethodCd;

	/** 상태 */
	private String statCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 증권번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 증권번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 실효순번을(를) 반환한다.
	 * @return lapseSeq
	 */
	public String getLapseSeq() {
		return lapseSeq;
	}

	/**
	 * 실효순번을(를) 설정한다.
	 * @param lapseSeq
	 */
	public void setLapseSeq(String lapseSeq) {
		this.lapseSeq = lapseSeq;
	}

	/**
	 * 납입최고일을(를) 반환한다.
	 * @return noticeDt
	 */
	public String getNoticeDt() {
		return noticeDt;
	}

	/**
	 * 납입최고일을(를) 설정한다.
	 * @param noticeDt
	 */
	public void setNoticeDt(String noticeDt) {
		this.noticeDt = noticeDt;
	}

	/**
	 * 실효일을(를) 반환한다.
	 * @return lapseDt
	 */
	public String getLapseDt() {
		return lapseDt;
	}

	/**
	 * 실효일을(를) 설정한다.
	 * @param lapseDt
	 */
	public void setLapseDt(String lapseDt) {
		this.lapseDt = lapseDt;
	}

	/**
	 * 미납회차을(를) 반환한다.
	 * @return unpaidCnt
	 */
	public String getUnpaidCnt() {
		return unpaidCnt;
	}

	/**
	 * 미납회차을(를) 설정한다.
	 * @param unpaidCnt
	 */
	public void setUnpaidCnt(String unpaidCnt) {
		this.unpaidCnt = unpaidCnt;
	}

	/**
	 * 통지방법을(를) 반환한다.
	 * @return noticeMethodCd
	 */
	public String getNoticeMethodCd() {
		return noticeMethodCd;
	}

	/**
	 * 통지방법을(를) 설정한다.
	 * @param noticeMethodCd
	 */
	public void setNoticeMethodCd(String noticeMethodCd) {
		this.noticeMethodCd = noticeMethodCd;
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
