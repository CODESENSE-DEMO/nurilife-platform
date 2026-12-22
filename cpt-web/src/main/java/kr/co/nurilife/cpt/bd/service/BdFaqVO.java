package kr.co.nurilife.cpt.bd.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdFaqVO.java
 * @Description : 자주묻는질문 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     권혁진         최초생성
 * @ 2019.08.14     서준호         CSR-2019-0098 권한 체크 추가
 * @ 2021.07.22     박지영         CSR-2021-0058 상품 개정 반영
 * @ 2022.05.22     조은비         CSR-2022-0161 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BdFaqVO extends CmmDefaultVO {

	private static final long serialVersionUID = 930061056192585728L;

	/** FAQ번호 */
	private String faqNo;

	/** 질문 */
	private String faqNm;

	/** 답변 */
	private String answerCn;

	/** 분류 */
	private String categoryCd;

	/** 정렬순서 */
	private String sortOrdr;

	/** 조회수 */
	private String viewCnt;

	/** 도움됨수 */
	private String helpfulCnt;

	/** 게시일자 */
	private String applyDt;

	/** 공개여부 */
	private String openYn;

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
	 * FAQ번호을(를) 반환한다.
	 * @return faqNo
	 */
	public String getFaqNo() {
		return faqNo;
	}

	/**
	 * FAQ번호을(를) 설정한다.
	 * @param faqNo
	 */
	public void setFaqNo(String faqNo) {
		this.faqNo = faqNo;
	}

	/**
	 * 질문을(를) 반환한다.
	 * @return faqNm
	 */
	public String getFaqNm() {
		return faqNm;
	}

	/**
	 * 질문을(를) 설정한다.
	 * @param faqNm
	 */
	public void setFaqNm(String faqNm) {
		this.faqNm = faqNm;
	}

	/**
	 * 답변을(를) 반환한다.
	 * @return answerCn
	 */
	public String getAnswerCn() {
		return answerCn;
	}

	/**
	 * 답변을(를) 설정한다.
	 * @param answerCn
	 */
	public void setAnswerCn(String answerCn) {
		this.answerCn = answerCn;
	}

	/**
	 * 분류을(를) 반환한다.
	 * @return categoryCd
	 */
	public String getCategoryCd() {
		return categoryCd;
	}

	/**
	 * 분류을(를) 설정한다.
	 * @param categoryCd
	 */
	public void setCategoryCd(String categoryCd) {
		this.categoryCd = categoryCd;
	}

	/**
	 * 정렬순서을(를) 반환한다.
	 * @return sortOrdr
	 */
	public String getSortOrdr() {
		return sortOrdr;
	}

	/**
	 * 정렬순서을(를) 설정한다.
	 * @param sortOrdr
	 */
	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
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
	 * 도움됨수을(를) 반환한다.
	 * @return helpfulCnt
	 */
	public String getHelpfulCnt() {
		return helpfulCnt;
	}

	/**
	 * 도움됨수을(를) 설정한다.
	 * @param helpfulCnt
	 */
	public void setHelpfulCnt(String helpfulCnt) {
		this.helpfulCnt = helpfulCnt;
	}

	/**
	 * 게시일자을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 게시일자을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 공개여부을(를) 반환한다.
	 * @return openYn
	 */
	public String getOpenYn() {
		return openYn;
	}

	/**
	 * 공개여부을(를) 설정한다.
	 * @param openYn
	 */
	public void setOpenYn(String openYn) {
		this.openYn = openYn;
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
