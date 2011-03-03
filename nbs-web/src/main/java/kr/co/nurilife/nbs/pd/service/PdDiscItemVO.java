package kr.co.nurilife.nbs.pd.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdDiscItemVO.java
 * @Description : 고지항목 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.27     박지영         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PdDiscItemVO extends CmmDefaultVO {

	private static final long serialVersionUID = 945824918866988876L;

	/** 고지항목코드 */
	private String discItemCd;

	/** 고지항목명 */
	private String discItemNm;

	/** 고지유형 */
	private String discTypeCd;

	/** 고지기간개월 */
	private String periodMm;

	/** 정렬순서 */
	private String sortOrdr;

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

	public String getDiscItemCd() {
		return discItemCd;
	}

	public void setDiscItemCd(String discItemCd) {
		this.discItemCd = discItemCd;
	}

	public String getDiscItemNm() {
		return discItemNm;
	}

	public void setDiscItemNm(String discItemNm) {
		this.discItemNm = discItemNm;
	}

	public String getDiscTypeCd() {
		return discTypeCd;
	}

	public void setDiscTypeCd(String discTypeCd) {
		this.discTypeCd = discTypeCd;
	}

	public String getPeriodMm() {
		return periodMm;
	}

	public void setPeriodMm(String periodMm) {
		this.periodMm = periodMm;
	}

	public String getSortOrdr() {
		return sortOrdr;
	}

	public void setSortOrdr(String sortOrdr) {
		this.sortOrdr = sortOrdr;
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
