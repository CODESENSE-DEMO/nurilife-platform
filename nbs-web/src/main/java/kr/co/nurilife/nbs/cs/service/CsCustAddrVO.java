package kr.co.nurilife.nbs.cs.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustAddrVO.java
 * @Description : 고객주소 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     조은비         최초생성
 * @ 2012.10.09     장혜린         CSR-2012-0397 운영 오류 수정
 * @ 2022.03.15     김성훈         CSR-2022-0469 예외처리 보완
 * @ 2023.03.10     박지영         CSR-2023-0125 상품 개정 반영
 * @ 2024.06.27     강민호         CSR-2024-0353 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CsCustAddrVO extends CmmDefaultVO {

	private static final long serialVersionUID = 795847219841453624L;

	/** 고객번호 */
	private String custNo;

	/** 주소순번 */
	private String addrSeq;

	/** 주소유형 */
	private String addrTypeCd;

	/** 우편번호 */
	private String zip;

	/** 기본주소 */
	private String addr1;

	/** 상세주소 */
	private String addr2;

	/** 대표여부 */
	private String mainYn;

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

	public String getAddrSeq() {
		return addrSeq;
	}

	public void setAddrSeq(String addrSeq) {
		this.addrSeq = addrSeq;
	}

	public String getAddrTypeCd() {
		return addrTypeCd;
	}

	public void setAddrTypeCd(String addrTypeCd) {
		this.addrTypeCd = addrTypeCd;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getAddr1() {
		return addr1;
	}

	public void setAddr1(String addr1) {
		this.addr1 = addr1;
	}

	public String getAddr2() {
		return addr2;
	}

	public void setAddr2(String addr2) {
		this.addr2 = addr2;
	}

	public String getMainYn() {
		return mainYn;
	}

	public void setMainYn(String mainYn) {
		this.mainYn = mainYn;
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
