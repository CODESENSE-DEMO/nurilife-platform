package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyMenuVO.java
 * @Description : 메뉴 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     박지영         최초생성
 * @ 2021.11.27     이정민         CSR-2021-0426 정렬순서 변경
 * @ 2022.12.24     윤태식         CSR-2022-0339 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SyMenuVO extends CmmDefaultVO {

	private static final long serialVersionUID = 992285165880368813L;

	/** 메뉴번호 */
	private String menuNo;

	/** 상위메뉴번호 */
	private String upperMenuNo;

	/** 메뉴명 */
	private String menuNm;

	/** 메뉴URL */
	private String menuUrl;

	/** 메뉴순서 */
	private String menuOrdr;

	/** 권한코드 */
	private String authCd;

	/** 사용여부 */
	private String useAt;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getMenuNo() {
		return menuNo;
	}

	public void setMenuNo(String menuNo) {
		this.menuNo = menuNo;
	}

	public String getUpperMenuNo() {
		return upperMenuNo;
	}

	public void setUpperMenuNo(String upperMenuNo) {
		this.upperMenuNo = upperMenuNo;
	}

	public String getMenuNm() {
		return menuNm;
	}

	public void setMenuNm(String menuNm) {
		this.menuNm = menuNm;
	}

	public String getMenuUrl() {
		return menuUrl;
	}

	public void setMenuUrl(String menuUrl) {
		this.menuUrl = menuUrl;
	}

	public String getMenuOrdr() {
		return menuOrdr;
	}

	public void setMenuOrdr(String menuOrdr) {
		this.menuOrdr = menuOrdr;
	}

	public String getAuthCd() {
		return authCd;
	}

	public void setAuthCd(String authCd) {
		this.authCd = authCd;
	}

	public String getUseAt() {
		return useAt;
	}

	public void setUseAt(String useAt) {
		this.useAt = useAt;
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
