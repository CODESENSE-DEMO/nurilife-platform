package kr.co.nurilife.ccs.vc.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionDaySumVO.java
 * @Description : 고객의소리 일집계 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     장혜린         최초생성
 * @ 2016.08.18     김성훈         CSR-2016-0766 정렬순서 변경
 * @ 2021.07.27     신미경         CSR-2021-0636 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcVocOpinionDaySumVO extends CmmDefaultVO {

	private static final long serialVersionUID = 565060346304843573L;

	/** 집계일자 */
	private String sumDt;

	/** 집계조직 */
	private String sumOrgCd;

	/** 의견유형 */
	private String vocTypeCd;

	/** 신규건수 */
	private String newCnt;

	/** 완료건수 */
	private String doneCnt;

	/** 취소건수 */
	private String cancelCnt;

	/** 합계건수 */
	private String sumCnt;

	/** 합계금액 */
	private String sumAmt;

	/** 전일건수 */
	private String befDayCnt;

	/** 전일금액 */
	private String befDayAmt;

	/** 월누계건수 */
	private String monAccumCnt;

	/** 월누계금액 */
	private String monAccumAmt;

	/** 작업실행번호 */
	private String jobRunNo;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getSumDt() {
		return sumDt;
	}

	public void setSumDt(String sumDt) {
		this.sumDt = sumDt;
	}

	public String getSumOrgCd() {
		return sumOrgCd;
	}

	public void setSumOrgCd(String sumOrgCd) {
		this.sumOrgCd = sumOrgCd;
	}

	public String getVocTypeCd() {
		return vocTypeCd;
	}

	public void setVocTypeCd(String vocTypeCd) {
		this.vocTypeCd = vocTypeCd;
	}

	public String getNewCnt() {
		return newCnt;
	}

	public void setNewCnt(String newCnt) {
		this.newCnt = newCnt;
	}

	public String getDoneCnt() {
		return doneCnt;
	}

	public void setDoneCnt(String doneCnt) {
		this.doneCnt = doneCnt;
	}

	public String getCancelCnt() {
		return cancelCnt;
	}

	public void setCancelCnt(String cancelCnt) {
		this.cancelCnt = cancelCnt;
	}

	public String getSumCnt() {
		return sumCnt;
	}

	public void setSumCnt(String sumCnt) {
		this.sumCnt = sumCnt;
	}

	public String getSumAmt() {
		return sumAmt;
	}

	public void setSumAmt(String sumAmt) {
		this.sumAmt = sumAmt;
	}

	public String getBefDayCnt() {
		return befDayCnt;
	}

	public void setBefDayCnt(String befDayCnt) {
		this.befDayCnt = befDayCnt;
	}

	public String getBefDayAmt() {
		return befDayAmt;
	}

	public void setBefDayAmt(String befDayAmt) {
		this.befDayAmt = befDayAmt;
	}

	public String getMonAccumCnt() {
		return monAccumCnt;
	}

	public void setMonAccumCnt(String monAccumCnt) {
		this.monAccumCnt = monAccumCnt;
	}

	public String getMonAccumAmt() {
		return monAccumAmt;
	}

	public void setMonAccumAmt(String monAccumAmt) {
		this.monAccumAmt = monAccumAmt;
	}

	public String getJobRunNo() {
		return jobRunNo;
	}

	public void setJobRunNo(String jobRunNo) {
		this.jobRunNo = jobRunNo;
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
