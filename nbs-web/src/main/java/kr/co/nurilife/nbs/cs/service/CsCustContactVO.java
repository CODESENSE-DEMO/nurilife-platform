package kr.co.nurilife.nbs.cs.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustContactVO.java
 * @Description : 고객접촉이력 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.01     한승우         최초생성
 * @ 2015.10.18     임재현         CSR-2015-0323 페이징 오류 수정
 * @ 2018.06.07     권혁진         CSR-2018-0487 권한 체크 추가
 * @ 2020.10.18     임재현         CSR-2020-0621 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CsCustContactVO extends CmmDefaultVO {

	private static final long serialVersionUID = 340424601781042479L;

	/** 고객번호 */
	private String custNo;

	/** 접촉순번 */
	private String contactSeq;

	/** 접촉유형 */
	private String contactTypeCd;

	/** 접촉일 */
	private String contactDt;

	/** 접촉내용 */
	private String contactCn;

	/** 처리자 */
	private String userId;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getContactSeq() {
		return contactSeq;
	}

	public void setContactSeq(String contactSeq) {
		this.contactSeq = contactSeq;
	}

	public String getContactTypeCd() {
		return contactTypeCd;
	}

	public void setContactTypeCd(String contactTypeCd) {
		this.contactTypeCd = contactTypeCd;
	}

	public String getContactDt() {
		return contactDt;
	}

	public void setContactDt(String contactDt) {
		this.contactDt = contactDt;
	}

	public String getContactCn() {
		return contactCn;
	}

	public void setContactCn(String contactCn) {
		this.contactCn = contactCn;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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
