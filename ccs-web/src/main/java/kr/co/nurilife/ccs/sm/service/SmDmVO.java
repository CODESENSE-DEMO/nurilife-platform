package kr.co.nurilife.ccs.sm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmDmVO.java
 * @Description : 우편발송 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     정수진         최초생성
 * @ 2019.02.23     장혜린         CSR-2019-0501 권한 체크 추가
 * @ 2019.08.16     신미경         CSR-2019-0663 차세대 전환 대응
 * @ 2022.01.26     강민호         CSR-2022-0851 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SmDmVO extends CmmDefaultVO {

	private static final long serialVersionUID = 939578736272270358L;

	/** 우편번호 */
	private String dmNo;

	/** 발송일자 */
	private String sendDt;

	/** 우편유형 */
	private String dmTypeCd;

	/** 수신자명 */
	private String recvNm;

	/** 우편번호5 */
	private String zip;

	/** 주소 */
	private String addr;

	/** 등기번호 */
	private String registerNo;

	/** 우편료금액 */
	private String postageAmt;

	/** 반송여부 */
	private String returnYn;

	/** 반송일자 */
	private String returnDt;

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

	public String getDmNo() {
		return dmNo;
	}

	public void setDmNo(String dmNo) {
		this.dmNo = dmNo;
	}

	public String getSendDt() {
		return sendDt;
	}

	public void setSendDt(String sendDt) {
		this.sendDt = sendDt;
	}

	public String getDmTypeCd() {
		return dmTypeCd;
	}

	public void setDmTypeCd(String dmTypeCd) {
		this.dmTypeCd = dmTypeCd;
	}

	public String getRecvNm() {
		return recvNm;
	}

	public void setRecvNm(String recvNm) {
		this.recvNm = recvNm;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getRegisterNo() {
		return registerNo;
	}

	public void setRegisterNo(String registerNo) {
		this.registerNo = registerNo;
	}

	public String getPostageAmt() {
		return postageAmt;
	}

	public void setPostageAmt(String postageAmt) {
		this.postageAmt = postageAmt;
	}

	public String getReturnYn() {
		return returnYn;
	}

	public void setReturnYn(String returnYn) {
		this.returnYn = returnYn;
	}

	public String getReturnDt() {
		return returnDt;
	}

	public void setReturnDt(String returnDt) {
		this.returnDt = returnDt;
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
