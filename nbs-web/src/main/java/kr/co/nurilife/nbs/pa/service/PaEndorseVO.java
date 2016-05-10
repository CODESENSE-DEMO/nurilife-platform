package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaEndorseVO.java
 * @Description : 배서 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.11     서준호         최초생성
 * @ 2017.06.14     박지영         CSR-2017-0269 차세대 전환 대응
 * @ 2019.04.17     정수진         CSR-2019-0345 검색조건 기본값 변경
 * @ 2019.06.10     장혜린         CSR-2019-0070 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaEndorseVO extends CmmDefaultVO {

	private static final long serialVersionUID = 985628043825353779L;

	/** 증권번호 */
	private String contNo;

	/** 배서순번 */
	private String endorseSeq;

	/** 배서유형 */
	private String endorseTypeCd;

	/** 변경전값 */
	private String befVal;

	/** 변경후값 */
	private String aftVal;

	/** 적용일 */
	private String applyDt;

	/** 신청일 */
	private String reqDt;

	/** 처리상태 */
	private String statCd;

	/** 처리자 */
	private String procUserId;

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
	 * 배서순번을(를) 반환한다.
	 * @return endorseSeq
	 */
	public String getEndorseSeq() {
		return endorseSeq;
	}

	/**
	 * 배서순번을(를) 설정한다.
	 * @param endorseSeq
	 */
	public void setEndorseSeq(String endorseSeq) {
		this.endorseSeq = endorseSeq;
	}

	/**
	 * 배서유형을(를) 반환한다.
	 * @return endorseTypeCd
	 */
	public String getEndorseTypeCd() {
		return endorseTypeCd;
	}

	/**
	 * 배서유형을(를) 설정한다.
	 * @param endorseTypeCd
	 */
	public void setEndorseTypeCd(String endorseTypeCd) {
		this.endorseTypeCd = endorseTypeCd;
	}

	/**
	 * 변경전값을(를) 반환한다.
	 * @return befVal
	 */
	public String getBefVal() {
		return befVal;
	}

	/**
	 * 변경전값을(를) 설정한다.
	 * @param befVal
	 */
	public void setBefVal(String befVal) {
		this.befVal = befVal;
	}

	/**
	 * 변경후값을(를) 반환한다.
	 * @return aftVal
	 */
	public String getAftVal() {
		return aftVal;
	}

	/**
	 * 변경후값을(를) 설정한다.
	 * @param aftVal
	 */
	public void setAftVal(String aftVal) {
		this.aftVal = aftVal;
	}

	/**
	 * 적용일을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 신청일을(를) 반환한다.
	 * @return reqDt
	 */
	public String getReqDt() {
		return reqDt;
	}

	/**
	 * 신청일을(를) 설정한다.
	 * @param reqDt
	 */
	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	/**
	 * 처리상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 처리상태을(를) 설정한다.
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
