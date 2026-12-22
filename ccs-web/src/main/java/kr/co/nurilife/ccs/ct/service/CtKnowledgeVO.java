package kr.co.nurilife.ccs.ct.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtKnowledgeVO.java
 * @Description : 지식정보 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtKnowledgeVO extends CmmDefaultVO {

	private static final long serialVersionUID = 501156563576701318L;

	/** 지식번호 */
	private String knowNo;

	/** 지식제목 */
	private String knowNm;

	/** 분류 */
	private String categoryCd;

	/** 지식내용 */
	private String knowCn;

	/** 작성자ID */
	private String writerId;

	/** 작성일자 */
	private String writeDt;

	/** 만료일자 */
	private String expireDt;

	/** 조회수 */
	private String viewCnt;

	/** 추천수 */
	private String recommendCnt;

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

	public String getKnowNo() {
		return knowNo;
	}

	public void setKnowNo(String knowNo) {
		this.knowNo = knowNo;
	}

	public String getKnowNm() {
		return knowNm;
	}

	public void setKnowNm(String knowNm) {
		this.knowNm = knowNm;
	}

	public String getCategoryCd() {
		return categoryCd;
	}

	public void setCategoryCd(String categoryCd) {
		this.categoryCd = categoryCd;
	}

	public String getKnowCn() {
		return knowCn;
	}

	public void setKnowCn(String knowCn) {
		this.knowCn = knowCn;
	}

	public String getWriterId() {
		return writerId;
	}

	public void setWriterId(String writerId) {
		this.writerId = writerId;
	}

	public String getWriteDt() {
		return writeDt;
	}

	public void setWriteDt(String writeDt) {
		this.writeDt = writeDt;
	}

	public String getExpireDt() {
		return expireDt;
	}

	public void setExpireDt(String expireDt) {
		this.expireDt = expireDt;
	}

	public String getViewCnt() {
		return viewCnt;
	}

	public void setViewCnt(String viewCnt) {
		this.viewCnt = viewCnt;
	}

	public String getRecommendCnt() {
		return recommendCnt;
	}

	public void setRecommendCnt(String recommendCnt) {
		this.recommendCnt = recommendCnt;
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
