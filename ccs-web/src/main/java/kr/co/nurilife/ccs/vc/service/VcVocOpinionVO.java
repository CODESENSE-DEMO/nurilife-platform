package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionVO.java
 * @Description : 고객의소리 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     서준호         최초생성
 * @ 2020.10.02     권혁진         CSR-2020-0753 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcVocOpinionVO extends CmmDefaultVO {

	private static final long serialVersionUID = 346595819558850609L;

	/** 의견번호 */
	private String vocNo;

	/** 접수일자 */
	private String receiveDt;

	/** 고객명 */
	private String custNm;

	/** 의견유형 */
	private String vocTypeCd;

	/** 의견제목 */
	private String vocNm;

	/** 의견내용 */
	private String vocCn;

	/** 만족도점수 */
	private String satisfyScore;

	/** 담당부서 */
	private String deptCd;

	/** 답변일자 */
	private String replyDt;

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

	public String getVocNo() {
		return vocNo;
	}

	public void setVocNo(String vocNo) {
		this.vocNo = vocNo;
	}

	public String getReceiveDt() {
		return receiveDt;
	}

	public void setReceiveDt(String receiveDt) {
		this.receiveDt = receiveDt;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getVocTypeCd() {
		return vocTypeCd;
	}

	public void setVocTypeCd(String vocTypeCd) {
		this.vocTypeCd = vocTypeCd;
	}

	public String getVocNm() {
		return vocNm;
	}

	public void setVocNm(String vocNm) {
		this.vocNm = vocNm;
	}

	public String getVocCn() {
		return vocCn;
	}

	public void setVocCn(String vocCn) {
		this.vocCn = vocCn;
	}

	public String getSatisfyScore() {
		return satisfyScore;
	}

	public void setSatisfyScore(String satisfyScore) {
		this.satisfyScore = satisfyScore;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getReplyDt() {
		return replyDt;
	}

	public void setReplyDt(String replyDt) {
		this.replyDt = replyDt;
	}

	public String getOpenYn() {
		return openYn;
	}

	public void setOpenYn(String openYn) {
		this.openYn = openYn;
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
