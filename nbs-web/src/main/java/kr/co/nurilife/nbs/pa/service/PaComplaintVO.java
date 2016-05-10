package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaComplaintVO.java
 * @Description : 민원 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     임재현         최초생성
 * @ 2017.11.20     박지영         CSR-2017-0784 정렬순서 변경
 * @ 2022.05.05     오지은         CSR-2022-0386 차세대 전환 대응
 * @ 2023.06.06     오지은         CSR-2023-0855 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaComplaintVO extends CmmDefaultVO {

	private static final long serialVersionUID = 720754666354797038L;

	/** 민원번호 */
	private String complaintNo;

	/** 증권번호 */
	private String contNo;

	/** 접수채널 */
	private String channelCd;

	/** 민원유형 */
	private String typeCd;

	/** 접수일 */
	private String receiptDt;

	/** 민원내용 */
	private String contentCn;

	/** 답변내용 */
	private String answerCn;

	/** 처리자 */
	private String handlerId;

	/** 종결일 */
	private String closeDt;

	/** 금감원민원 */
	private String fssYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 민원번호을(를) 반환한다.
	 * @return complaintNo
	 */
	public String getComplaintNo() {
		return complaintNo;
	}

	/**
	 * 민원번호을(를) 설정한다.
	 * @param complaintNo
	 */
	public void setComplaintNo(String complaintNo) {
		this.complaintNo = complaintNo;
	}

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
	 * 접수채널을(를) 반환한다.
	 * @return channelCd
	 */
	public String getChannelCd() {
		return channelCd;
	}

	/**
	 * 접수채널을(를) 설정한다.
	 * @param channelCd
	 */
	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	/**
	 * 민원유형을(를) 반환한다.
	 * @return typeCd
	 */
	public String getTypeCd() {
		return typeCd;
	}

	/**
	 * 민원유형을(를) 설정한다.
	 * @param typeCd
	 */
	public void setTypeCd(String typeCd) {
		this.typeCd = typeCd;
	}

	/**
	 * 접수일을(를) 반환한다.
	 * @return receiptDt
	 */
	public String getReceiptDt() {
		return receiptDt;
	}

	/**
	 * 접수일을(를) 설정한다.
	 * @param receiptDt
	 */
	public void setReceiptDt(String receiptDt) {
		this.receiptDt = receiptDt;
	}

	/**
	 * 민원내용을(를) 반환한다.
	 * @return contentCn
	 */
	public String getContentCn() {
		return contentCn;
	}

	/**
	 * 민원내용을(를) 설정한다.
	 * @param contentCn
	 */
	public void setContentCn(String contentCn) {
		this.contentCn = contentCn;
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
	 * 처리자을(를) 반환한다.
	 * @return handlerId
	 */
	public String getHandlerId() {
		return handlerId;
	}

	/**
	 * 처리자을(를) 설정한다.
	 * @param handlerId
	 */
	public void setHandlerId(String handlerId) {
		this.handlerId = handlerId;
	}

	/**
	 * 종결일을(를) 반환한다.
	 * @return closeDt
	 */
	public String getCloseDt() {
		return closeDt;
	}

	/**
	 * 종결일을(를) 설정한다.
	 * @param closeDt
	 */
	public void setCloseDt(String closeDt) {
		this.closeDt = closeDt;
	}

	/**
	 * 금감원민원을(를) 반환한다.
	 * @return fssYn
	 */
	public String getFssYn() {
		return fssYn;
	}

	/**
	 * 금감원민원을(를) 설정한다.
	 * @param fssYn
	 */
	public void setFssYn(String fssYn) {
		this.fssYn = fssYn;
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
