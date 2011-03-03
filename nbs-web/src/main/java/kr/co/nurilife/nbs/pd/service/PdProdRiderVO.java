package kr.co.nurilife.nbs.pd.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdProdRiderVO.java
 * @Description : 상품특약매핑 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.04     정수진         최초생성
 * @ 2017.03.28     한승우         CSR-2017-0467 신규 상품 대응
 * @ 2018.08.28     박지영         CSR-2018-0523 차세대 전환 대응
 * @ 2023.07.07     한승우         CSR-2023-0007 정렬순서 변경
 * @ 2024.07.21     최동욱         CSR-2024-0267 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PdProdRiderVO extends CmmDefaultVO {

	private static final long serialVersionUID = 225449283200810627L;

	/** 상품코드 */
	private String prodCd;

	/** 특약코드 */
	private String riderCd;

	/** 필수여부 */
	private String mandatoryYn;

	/** 주계약대비최대비율 */
	private String maxRatio;

	/** 정렬순서 */
	private String sortOrdr;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getRiderCd() {
		return riderCd;
	}

	public void setRiderCd(String riderCd) {
		this.riderCd = riderCd;
	}

	public String getMandatoryYn() {
		return mandatoryYn;
	}

	public void setMandatoryYn(String mandatoryYn) {
		this.mandatoryYn = mandatoryYn;
	}

	public String getMaxRatio() {
		return maxRatio;
	}

	public void setMaxRatio(String maxRatio) {
		this.maxRatio = maxRatio;
	}

	public String getSortOrdr() {
		return sortOrdr;
	}

	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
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
