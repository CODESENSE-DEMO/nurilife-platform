package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcComplaintVO.java
 * @Description : 민원 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     서준호         최초생성
 * @ 2014.01.08     정수진         CSR-2014-0309 검색조건 기본값 변경
 * @ 2014.04.10     최동욱         CSR-2014-0097 정렬순서 변경
 * @ 2017.08.13     오지은         CSR-2017-0883 불필요 로그 정리
 * @ 2021.01.22     황보람         CSR-2021-0820 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcComplaintVO extends CmmDefaultVO {

	private static final long serialVersionUID = 612699957151283286L;

	/** 민원번호 */
	private String complaintNo;

	/** 접수일자 */
	private String receiveDt;

	/** 민원인명 */
	private String complainerNm;

	/** 전화번호 */
	private String telNo;

	/** 민원유형 */
	private String complaintTypeCd;

	/** 접수경로 */
	private String channelCd;

	/** 관련계약번호 */
	private String contNo;

	/** 처리기한일자 */
	private String dueDt;

	/** 요구금액 */
	private String claimAmt;

	/** 민원제목 */
	private String complaintNm;

	/** 금감원접수여부 */
	private String fssYn;

	/** 반복민원여부 */
	private String repeatYn;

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

	public String getComplaintNo() {
		return complaintNo;
	}

	public void setComplaintNo(String complaintNo) {
		this.complaintNo = complaintNo;
	}

	public String getReceiveDt() {
		return receiveDt;
	}

	public void setReceiveDt(String receiveDt) {
		this.receiveDt = receiveDt;
	}

	public String getComplainerNm() {
		return complainerNm;
	}

	public void setComplainerNm(String complainerNm) {
		this.complainerNm = complainerNm;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getComplaintTypeCd() {
		return complaintTypeCd;
	}

	public void setComplaintTypeCd(String complaintTypeCd) {
		this.complaintTypeCd = complaintTypeCd;
	}

	public String getChannelCd() {
		return channelCd;
	}

	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getDueDt() {
		return dueDt;
	}

	public void setDueDt(String dueDt) {
		this.dueDt = dueDt;
	}

	public String getClaimAmt() {
		return claimAmt;
	}

	public void setClaimAmt(String claimAmt) {
		this.claimAmt = claimAmt;
	}

	public String getComplaintNm() {
		return complaintNm;
	}

	public void setComplaintNm(String complaintNm) {
		this.complaintNm = complaintNm;
	}

	public String getFssYn() {
		return fssYn;
	}

	public void setFssYn(String fssYn) {
		this.fssYn = fssYn;
	}

	public String getRepeatYn() {
		return repeatYn;
	}

	public void setRepeatYn(String repeatYn) {
		this.repeatYn = repeatYn;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
	}

	public String getRegId() {
		return regId;
	}

	public void setRegId(String regId) {
		this.regId = regId;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getUpdId() {
		return updId;
	}

	public void setUpdId(String updId) {
		this.updId = updId;
	}

	public String getUpdDt() {
		return updDt;
	}

	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
