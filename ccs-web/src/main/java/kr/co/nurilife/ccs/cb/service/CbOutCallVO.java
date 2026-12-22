package kr.co.nurilife.ccs.cb.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbOutCallVO.java
 * @Description : 아웃바운드콜 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     임재현         최초생성
 * @ 2014.02.01     박지영         CSR-2014-0244 권한 체크 추가
 * @ 2016.04.26     김성훈         CSR-2016-0895 개인정보 마스킹 적용
 * @ 2018.10.08     장혜린         CSR-2018-0568 페이징 오류 수정
 * @ 2020.10.13     임재현         CSR-2020-0599 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbOutCallVO extends CmmDefaultVO {

	private static final long serialVersionUID = 131890372958086993L;

	/** 발신번호 */
	private String outCallNo;

	/** 발신일자 */
	private String callDt;

	/** 캠페인번호 */
	private String campNo;

	/** 고객번호 */
	private String custNo;

	/** 고객명 */
	private String custNm;

	/** 전화번호 */
	private String telNo;

	/** 시도횟수 */
	private String tryCnt;

	/** 통화초 */
	private String talkSec;

	/** 통화결과 */
	private String resultCd;

	/** 재통화예정일자 */
	private String nextCallDt;

	/** 발신금지여부 */
	private String dncYn;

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

	public String getOutCallNo() {
		return outCallNo;
	}

	public void setOutCallNo(String outCallNo) {
		this.outCallNo = outCallNo;
	}

	public String getCallDt() {
		return callDt;
	}

	public void setCallDt(String callDt) {
		this.callDt = callDt;
	}

	public String getCampNo() {
		return campNo;
	}

	public void setCampNo(String campNo) {
		this.campNo = campNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCustNm() {
		return custNm;
	}

	public void setCustNm(String custNm) {
		this.custNm = custNm;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}

	public String getTryCnt() {
		return tryCnt;
	}

	public void setTryCnt(String tryCnt) {
		this.tryCnt = tryCnt;
	}

	public String getTalkSec() {
		return talkSec;
	}

	public void setTalkSec(String talkSec) {
		this.talkSec = talkSec;
	}

	public String getResultCd() {
		return resultCd;
	}

	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
	}

	public String getNextCallDt() {
		return nextCallDt;
	}

	public void setNextCallDt(String nextCallDt) {
		this.nextCallDt = nextCallDt;
	}

	public String getDncYn() {
		return dncYn;
	}

	public void setDncYn(String dncYn) {
		this.dncYn = dncYn;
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
