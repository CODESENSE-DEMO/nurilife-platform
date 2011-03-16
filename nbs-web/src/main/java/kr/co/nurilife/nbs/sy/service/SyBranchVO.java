package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyBranchVO.java
 * @Description : 지점 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.06     윤태식         최초생성
 * @ 2016.03.24     오지은         CSR-2016-0372 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SyBranchVO extends CmmDefaultVO {

	private static final long serialVersionUID = 151360399600089815L;

	/** 지점코드 */
	private String branchCd;

	/** 지점명 */
	private String branchNm;

	/** 상위지점코드 */
	private String upperBranchCd;

	/** 지점유형 */
	private String branchTypeCd;

	/** 전화번호 */
	private String telNo;

	/** 우편번호 */
	private String zip;

	/** 주소 */
	private String addr;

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

	public String getBranchCd() {
		return branchCd;
	}

	public void setBranchCd(String branchCd) {
		this.branchCd = branchCd;
	}

	public String getBranchNm() {
		return branchNm;
	}

	public void setBranchNm(String branchNm) {
		this.branchNm = branchNm;
	}

	public String getUpperBranchCd() {
		return upperBranchCd;
	}

	public void setUpperBranchCd(String upperBranchCd) {
		this.upperBranchCd = upperBranchCd;
	}

	public String getBranchTypeCd() {
		return branchTypeCd;
	}

	public void setBranchTypeCd(String branchTypeCd) {
		this.branchTypeCd = branchTypeCd;
	}

	public String getTelNo() {
		return telNo;
	}

	public void setTelNo(String telNo) {
		this.telNo = telNo;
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
