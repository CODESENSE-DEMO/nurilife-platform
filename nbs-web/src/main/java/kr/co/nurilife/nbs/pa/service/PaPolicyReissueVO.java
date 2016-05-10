package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaPolicyReissueVO.java
 * @Description : 증권재발행 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.07     박지영         최초생성
 * @ 2019.01.23     황보람         CSR-2019-0896 검색조건 기본값 변경
 * @ 2021.05.24     조은비         CSR-2021-0152 페이징 오류 수정
 * @ 2023.02.03     정수진         CSR-2023-0309 정렬순서 변경
 * @ 2024.09.27     조은비         CSR-2024-0198 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaPolicyReissueVO extends CmmDefaultVO {

	private static final long serialVersionUID = 345682724438864128L;

	/** 증권번호 */
	private String contNo;

	/** 재발행순번 */
	private String reissueSeq;

	/** 사유 */
	private String reasonCd;

	/** 전달방법 */
	private String deliveryCd;

	/** 신청일 */
	private String reqDt;

	/** 발행일 */
	private String issueDt;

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
	 * 재발행순번을(를) 반환한다.
	 * @return reissueSeq
	 */
	public String getReissueSeq() {
		return reissueSeq;
	}

	/**
	 * 재발행순번을(를) 설정한다.
	 * @param reissueSeq
	 */
	public void setReissueSeq(String reissueSeq) {
		this.reissueSeq = reissueSeq;
	}

	/**
	 * 사유을(를) 반환한다.
	 * @return reasonCd
	 */
	public String getReasonCd() {
		return reasonCd;
	}

	/**
	 * 사유을(를) 설정한다.
	 * @param reasonCd
	 */
	public void setReasonCd(String reasonCd) {
		this.reasonCd = reasonCd;
	}

	/**
	 * 전달방법을(를) 반환한다.
	 * @return deliveryCd
	 */
	public String getDeliveryCd() {
		return deliveryCd;
	}

	/**
	 * 전달방법을(를) 설정한다.
	 * @param deliveryCd
	 */
	public void setDeliveryCd(String deliveryCd) {
		this.deliveryCd = deliveryCd;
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
	 * 발행일을(를) 반환한다.
	 * @return issueDt
	 */
	public String getIssueDt() {
		return issueDt;
	}

	/**
	 * 발행일을(를) 설정한다.
	 * @param issueDt
	 */
	public void setIssueDt(String issueDt) {
		this.issueDt = issueDt;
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
