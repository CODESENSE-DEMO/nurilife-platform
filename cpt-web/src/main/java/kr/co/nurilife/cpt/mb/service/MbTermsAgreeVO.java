package kr.co.nurilife.cpt.mb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbTermsAgreeVO.java
 * @Description : 약관동의 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     장혜린         최초생성
 * @ 2019.06.11     박지영         CSR-2019-0263 금감원 지적사항 반영
 * @ 2021.12.23     서준호         CSR-2021-0818 조회조건 추가
 * @ 2022.12.14     임재현         CSR-2022-0168 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MbTermsAgreeVO extends CmmDefaultVO {

	private static final long serialVersionUID = 558519121311700659L;

	/** 동의번호 */
	private String agreeNo;

	/** 회원번호 */
	private String memberNo;

	/** 회원명 */
	private String memberNm;

	/** 약관코드 */
	private String termsCd;

	/** 약관버전 */
	private String termsVer;

	/** 동의일자 */
	private String agreeDt;

	/** 만료일자 */
	private String expireDt;

	/** 필수여부 */
	private String requiredYn;

	/** 동의여부 */
	private String agreeYn;

	/** 동의채널 */
	private String channelCd;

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
	 * 동의번호을(를) 반환한다.
	 * @return agreeNo
	 */
	public String getAgreeNo() {
		return agreeNo;
	}

	/**
	 * 동의번호을(를) 설정한다.
	 * @param agreeNo
	 */
	public void setAgreeNo(String agreeNo) {
		this.agreeNo = agreeNo;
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
	 * 약관코드을(를) 반환한다.
	 * @return termsCd
	 */
	public String getTermsCd() {
		return termsCd;
	}

	/**
	 * 약관코드을(를) 설정한다.
	 * @param termsCd
	 */
	public void setTermsCd(String termsCd) {
		this.termsCd = termsCd;
	}

	/**
	 * 약관버전을(를) 반환한다.
	 * @return termsVer
	 */
	public String getTermsVer() {
		return termsVer;
	}

	/**
	 * 약관버전을(를) 설정한다.
	 * @param termsVer
	 */
	public void setTermsVer(String termsVer) {
		this.termsVer = termsVer;
	}

	/**
	 * 동의일자을(를) 반환한다.
	 * @return agreeDt
	 */
	public String getAgreeDt() {
		return agreeDt;
	}

	/**
	 * 동의일자을(를) 설정한다.
	 * @param agreeDt
	 */
	public void setAgreeDt(String agreeDt) {
		this.agreeDt = agreeDt;
	}

	/**
	 * 만료일자을(를) 반환한다.
	 * @return expireDt
	 */
	public String getExpireDt() {
		return expireDt;
	}

	/**
	 * 만료일자을(를) 설정한다.
	 * @param expireDt
	 */
	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	/**
	 * 필수여부을(를) 반환한다.
	 * @return requiredYn
	 */
	public String getRequiredYn() {
		return requiredYn;
	}

	/**
	 * 필수여부을(를) 설정한다.
	 * @param requiredYn
	 */
	public void setRequiredYn(String requiredYn) {
		this.requiredYn = requiredYn;
	}

	/**
	 * 동의여부을(를) 반환한다.
	 * @return agreeYn
	 */
	public String getAgreeYn() {
		return agreeYn;
	}

	/**
	 * 동의여부을(를) 설정한다.
	 * @param agreeYn
	 */
	public void setAgreeYn(String agreeYn) {
		this.agreeYn = agreeYn;
	}

	/**
	 * 동의채널을(를) 반환한다.
	 * @return channelCd
	 */
	public String getChannelCd() {
		return channelCd;
	}

	/**
	 * 동의채널을(를) 설정한다.
	 * @param channelCd
	 */
	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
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
