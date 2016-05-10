package kr.co.nurilife.nbs.pa.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaSaReduceVO.java
 * @Description : 감액 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     오지은         최초생성
 * @ 2018.06.15     임재현         CSR-2018-0155 조회조건 추가
 * @ 2021.12.21     임재현         CSR-2021-0403 금감원 지적사항 반영
 * @ 2022.08.04     조은비         CSR-2022-0148 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PaSaReduceVO extends CmmDefaultVO {

	private static final long serialVersionUID = 769098290895572798L;

	/** 증권번호 */
	private String contNo;

	/** 감액순번 */
	private String reduceSeq;

	/** 변경전가입금액 */
	private String befSa;

	/** 변경후가입금액 */
	private String aftSa;

	/** 감액환급금 */
	private String refundAmt;

	/** 적용일 */
	private String applyDt;

	/** 처리상태 */
	private String statCd;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/**
	 * 증권번호을(를) 반환한다.
	 * @return contNo
	 */
	public String getContNo() {
		return contNo;
	}

	/**
	 * 증권번호을(를) 설정한다.
	 * @param contNo
	 */
	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	/**
	 * 감액순번을(를) 반환한다.
	 * @return reduceSeq
	 */
	public String getReduceSeq() {
		return reduceSeq;
	}

	/**
	 * 감액순번을(를) 설정한다.
	 * @param reduceSeq
	 */
	public void setReduceSeq(String reduceSeq) {
		this.reduceSeq = reduceSeq;
	}

	/**
	 * 변경전가입금액을(를) 반환한다.
	 * @return befSa
	 */
	public String getBefSa() {
		return befSa;
	}

	/**
	 * 변경전가입금액을(를) 설정한다.
	 * @param befSa
	 */
	public void setBefSa(String befSa) {
		this.befSa = befSa;
	}

	/**
	 * 변경후가입금액을(를) 반환한다.
	 * @return aftSa
	 */
	public String getAftSa() {
		return aftSa;
	}

	/**
	 * 변경후가입금액을(를) 설정한다.
	 * @param aftSa
	 */
	public void setAftSa(String aftSa) {
		this.aftSa = aftSa;
	}

	/**
	 * 감액환급금을(를) 반환한다.
	 * @return refundAmt
	 */
	public String getRefundAmt() {
		return refundAmt;
	}

	/**
	 * 감액환급금을(를) 설정한다.
	 * @param refundAmt
	 */
	public void setRefundAmt(String refundAmt) {
		this.refundAmt = refundAmt;
	}

	/**
	 * 적용일을(를) 반환한다.
	 * @return applyDt
	 */
	public String getApplyDt() {
		return applyDt;
	}

	/**
	 * 적용일을(를) 설정한다.
	 * @param applyDt
	 */
	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	/**
	 * 처리상태을(를) 반환한다.
	 * @return statCd
	 */
	public String getStatCd() {
		return statCd;
	}

	/**
	 * 처리상태을(를) 설정한다.
	 * @param statCd
	 */
	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	/**
	 * 등록자ID을(를) 반환한다.
	 * @return regId
	 */
	public String getRegId() {
		return regId;
	}

	/**
	 * 등록자ID을(를) 설정한다.
	 * @param regId
	 */
	public void setRegId(String regId) {
		this.regId = regId;
	}

	/**
	 * 등록일시을(를) 반환한다.
	 * @return regDt
	 */
	public String getRegDt() {
		return regDt;
	}

	/**
	 * 등록일시을(를) 설정한다.
	 * @param regDt
	 */
	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	/**
	 * 수정자ID을(를) 반환한다.
	 * @return updId
	 */
	public String getUpdId() {
		return updId;
	}

	/**
	 * 수정자ID을(를) 설정한다.
	 * @param updId
	 */
	public void setUpdId(String updId) {
		this.updId = updId;
	}

	/**
	 * 수정일시을(를) 반환한다.
	 * @return updDt
	 */
	public String getUpdDt() {
		return updDt;
	}

	/**
	 * 수정일시을(를) 설정한다.
	 * @param updDt
	 */
	public void setUpdDt(String updDt) {
		this.updDt = updDt;
	}

}
