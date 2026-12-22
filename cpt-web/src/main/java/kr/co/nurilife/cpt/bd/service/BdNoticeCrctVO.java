package kr.co.nurilife.cpt.bd.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdNoticeCrctVO.java
 * @Description : 공지사항 정정 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     윤태식         최초생성
 * @ 2021.06.14     신미경         CSR-2021-0183 불필요 로그 정리
 * @ 2021.10.14     이정민         CSR-2021-0250 예외처리 보완
 * @ 2023.09.16     황보람         CSR-2023-0125 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BdNoticeCrctVO extends CmmDefaultVO {

	private static final long serialVersionUID = 842438780848798083L;

	/** 공지번호 */
	private String noticeNo;

	/** 정정순번 */
	private String crctSeq;

	/** 공지제목 */
	private String noticeNm;

	/** 게시시작일자 */
	private String startDt;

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
	 * 정정순번을(를) 반환한다.
	 * @return crctSeq
	 */
	public String getCrctSeq() {
		return crctSeq;
	}

	/**
	 * 정정순번을(를) 설정한다.
	 * @param crctSeq
	 */
	public void setCrctSeq(String crctSeq) {
		this.crctSeq = crctSeq;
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
	 * 정정구분을(를) 반환한다.
	 * @return crctTypeCd
	 */
	public String getCrctTypeCd() {
		return crctTypeCd;
	}

	/**
	 * 정정구분을(를) 설정한다.
	 * @param crctTypeCd
	 */
	public void setCrctTypeCd(String crctTypeCd) {
		this.crctTypeCd = crctTypeCd;
	}

	/**
	 * 정정항목명을(를) 반환한다.
	 * @return crctItemNm
	 */
	public String getCrctItemNm() {
		return crctItemNm;
	}

	/**
	 * 정정항목명을(를) 설정한다.
	 * @param crctItemNm
	 */
	public void setCrctItemNm(String crctItemNm) {
		this.crctItemNm = crctItemNm;
	}

	/**
	 * 정정전내용을(를) 반환한다.
	 * @return befCrctCn
	 */
	public String getBefCrctCn() {
		return befCrctCn;
	}

	/**
	 * 정정전내용을(를) 설정한다.
	 * @param befCrctCn
	 */
	public void setBefCrctCn(String befCrctCn) {
		this.befCrctCn = befCrctCn;
	}

	/**
	 * 정정후내용을(를) 반환한다.
	 * @return aftCrctCn
	 */
	public String getAftCrctCn() {
		return aftCrctCn;
	}

	/**
	 * 정정후내용을(를) 설정한다.
	 * @param aftCrctCn
	 */
	public void setAftCrctCn(String aftCrctCn) {
		this.aftCrctCn = aftCrctCn;
	}

	/**
	 * 정정전금액을(를) 반환한다.
	 * @return befCrctAmt
	 */
	public String getBefCrctAmt() {
		return befCrctAmt;
	}

	/**
	 * 정정전금액을(를) 설정한다.
	 * @param befCrctAmt
	 */
	public void setBefCrctAmt(String befCrctAmt) {
		this.befCrctAmt = befCrctAmt;
	}

	/**
	 * 정정후금액을(를) 반환한다.
	 * @return aftCrctAmt
	 */
	public String getAftCrctAmt() {
		return aftCrctAmt;
	}

	/**
	 * 정정후금액을(를) 설정한다.
	 * @param aftCrctAmt
	 */
	public void setAftCrctAmt(String aftCrctAmt) {
		this.aftCrctAmt = aftCrctAmt;
	}

	/**
	 * 정정사유을(를) 반환한다.
	 * @return crctReasonCn
	 */
	public String getCrctReasonCn() {
		return crctReasonCn;
	}

	/**
	 * 정정사유을(를) 설정한다.
	 * @param crctReasonCn
	 */
	public void setCrctReasonCn(String crctReasonCn) {
		this.crctReasonCn = crctReasonCn;
	}

	/**
	 * 정정자을(를) 반환한다.
	 * @return crctUserId
	 */
	public String getCrctUserId() {
		return crctUserId;
	}

	/**
	 * 정정자을(를) 설정한다.
	 * @param crctUserId
	 */
	public void setCrctUserId(String crctUserId) {
		this.crctUserId = crctUserId;
	}

	/**
	 * 정정일자을(를) 반환한다.
	 * @return crctDt
	 */
	public String getCrctDt() {
		return crctDt;
	}

	/**
	 * 정정일자을(를) 설정한다.
	 * @param crctDt
	 */
	public void setCrctDt(String crctDt) {
		this.crctDt = crctDt;
	}

	/**
	 * 승인여부을(를) 반환한다.
	 * @return aprvYn
	 */
	public String getAprvYn() {
		return aprvYn;
	}

	/**
	 * 승인여부을(를) 설정한다.
	 * @param aprvYn
	 */
	public void setAprvYn(String aprvYn) {
		this.aprvYn = aprvYn;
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
