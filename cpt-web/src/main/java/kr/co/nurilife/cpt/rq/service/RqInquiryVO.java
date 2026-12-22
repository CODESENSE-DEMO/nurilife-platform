package kr.co.nurilife.cpt.rq.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqInquiryVO.java
 * @Description : 온라인문의 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     박지영         최초생성
 * @ 2023.04.12     임재현         CSR-2023-0186 성능 개선(인덱스 힌트 추가)
 * @ 2023.08.24     정수진         CSR-2023-0615 정렬순서 변경
 * @ 2023.10.18     최동욱         CSR-2023-0346 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqInquiryVO extends CmmDefaultVO {

	private static final long serialVersionUID = 626597225044806432L;

	/** 문의번호 */
	private String inquiryNo;

	/** 회원번호 */
	private String memberNo;

	/** 회원명 */
	private String memberNm;

	/** 문의유형 */
	private String inquiryTypeCd;

	/** 문의제목 */
	private String inquiryNm;

	/** 문의내용 */
	private String inquiryCn;

	/** 문의일자 */
	private String inquiryDt;

	/** 답변일자 */
	private String answerDt;

	/** 답변내용 */
	private String answerCn;

	/** 만족도점수 */
	private String satisfyScore;

	/** 비밀글여부 */
	private String secretYn;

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
	 * 문의번호을(를) 반환한다.
	 * @return inquiryNo
	 */
	public String getInquiryNo() {
		return inquiryNo;
	}

	/**
	 * 문의번호을(를) 설정한다.
	 * @param inquiryNo
	 */
	public void setInquiryNo(String inquiryNo) {
		this.inquiryNo = inquiryNo;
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
	 * 문의유형을(를) 반환한다.
	 * @return inquiryTypeCd
	 */
	public String getInquiryTypeCd() {
		return inquiryTypeCd;
	}

	/**
	 * 문의유형을(를) 설정한다.
	 * @param inquiryTypeCd
	 */
	public void setInquiryTypeCd(String inquiryTypeCd) {
		this.inquiryTypeCd = inquiryTypeCd;
	}

	/**
	 * 문의제목을(를) 반환한다.
	 * @return inquiryNm
	 */
	public String getInquiryNm() {
		return inquiryNm;
	}

	/**
	 * 문의제목을(를) 설정한다.
	 * @param inquiryNm
	 */
	public void setInquiryNm(String inquiryNm) {
		this.inquiryNm = inquiryNm;
	}

	/**
	 * 문의내용을(를) 반환한다.
	 * @return inquiryCn
	 */
	public String getInquiryCn() {
		return inquiryCn;
	}

	/**
	 * 문의내용을(를) 설정한다.
	 * @param inquiryCn
	 */
	public void setInquiryCn(String inquiryCn) {
		this.inquiryCn = inquiryCn;
	}

	/**
	 * 문의일자을(를) 반환한다.
	 * @return inquiryDt
	 */
	public String getInquiryDt() {
		return inquiryDt;
	}

	/**
	 * 문의일자을(를) 설정한다.
	 * @param inquiryDt
	 */
	public void setInquiryDt(String inquiryDt) {
		this.inquiryDt = inquiryDt;
	}

	/**
	 * 답변일자을(를) 반환한다.
	 * @return answerDt
	 */
	public String getAnswerDt() {
		return answerDt;
	}

	/**
	 * 답변일자을(를) 설정한다.
	 * @param answerDt
	 */
	public void setAnswerDt(String answerDt) {
		this.answerDt = answerDt;
	}

	/**
	 * 답변내용을(를) 반환한다.
	 * @return answerCn
	 */
	public String getAnswerCn() {
		return answerCn;
	}

	/**
	 * 답변내용을(를) 설정한다.
	 * @param answerCn
	 */
	public void setAnswerCn(String answerCn) {
		this.answerCn = answerCn;
	}

	/**
	 * 만족도점수을(를) 반환한다.
	 * @return satisfyScore
	 */
	public String getSatisfyScore() {
		return satisfyScore;
	}

	/**
	 * 만족도점수을(를) 설정한다.
	 * @param satisfyScore
	 */
	public void setSatisfyScore(String satisfyScore) {
		this.satisfyScore = satisfyScore;
	}

	/**
	 * 비밀글여부을(를) 반환한다.
	 * @return secretYn
	 */
	public String getSecretYn() {
		return secretYn;
	}

	/**
	 * 비밀글여부을(를) 설정한다.
	 * @param secretYn
	 */
	public void setSecretYn(String secretYn) {
		this.secretYn = secretYn;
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
