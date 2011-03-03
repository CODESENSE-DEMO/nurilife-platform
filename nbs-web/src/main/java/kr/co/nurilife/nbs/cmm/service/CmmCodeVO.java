package kr.co.nurilife.nbs.cmm.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CmmCodeVO.java
 * @Description : 공통코드그룹 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     한승우         최초생성
 * @ 2015.12.09     박지영         CSR-2015-0010 페이징 오류 수정
 * @ 2019.04.22     서준호         CSR-2019-0883 금감원 지적사항 반영
 * @ 2019.05.08     오지은         CSR-2019-0724 신규 상품 대응
 * @ 2024.11.01     오지은         CSR-2024-0093 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmmCodeVO extends CmmDefaultVO {

	private static final long serialVersionUID = 832093005710984058L;

	/** 코드그룹ID */
	private String codeId;

	/** 코드그룹명 */
	private String codeIdNm;

	/** 코드그룹설명 */
	private String codeIdDc;

	/** 분류코드 */
	private String clCode;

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

	public String getCodeId() {
		return codeId;
	}

	public void setCodeId(String codeId) {
		this.codeId = codeId;
	}

	public String getCodeIdNm() {
		return codeIdNm;
	}

	public void setCodeIdNm(String codeIdNm) {
		this.codeIdNm = codeIdNm;
	}

	public String getCodeIdDc() {
		return codeIdDc;
	}

	public void setCodeIdDc(String codeIdDc) {
		this.codeIdDc = codeIdDc;
	}

	public String getClCode() {
		return clCode;
	}

	public void setClCode(String clCode) {
		this.clCode = clCode;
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
