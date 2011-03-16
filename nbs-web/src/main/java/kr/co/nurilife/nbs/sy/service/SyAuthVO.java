package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyAuthVO.java
 * @Description : 권한 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.27     박지영         최초생성
 * @ 2013.04.18     윤태식         CSR-2013-0300 성능 개선(인덱스 힌트 추가)
 * @ 2020.02.07     최동욱         CSR-2020-0116 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SyAuthVO extends CmmDefaultVO {

	private static final long serialVersionUID = 617070094188621935L;

	/** 권한코드 */
	private String authCd;

	/** 권한명 */
	private String authNm;

	/** 권한설명 */
	private String authDc;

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

	public String getAuthCd() {
		return authCd;
	}

	public void setAuthCd(String authCd) {
		this.authCd = authCd;
	}

	public String getAuthNm() {
		return authNm;
	}

	public void setAuthNm(String authNm) {
		this.authNm = authNm;
	}

	public String getAuthDc() {
		return authDc;
	}

	public void setAuthDc(String authDc) {
		this.authDc = authDc;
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
