package kr.co.nurilife.nbs.bt.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : BtJobMstVO.java
 * @Description : 배치작업 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.13     황보람         최초생성
 * @ 2018.10.08     정수진         CSR-2018-0646 성능 개선(인덱스 힌트 추가)
 * @ 2019.07.07     조은비         CSR-2019-0658 상품 개정 반영
 * @ 2022.04.14     한승우         CSR-2022-0060 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BtJobMstVO extends CmmDefaultVO {

	private static final long serialVersionUID = 327732189716175874L;

	/** 작업ID */
	private String jobId;

	/** 작업명 */
	private String jobNm;

	/** 실행주기 */
	private String cronExpr;

	/** 실행빈 */
	private String beanNm;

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

	/**
	 * 작업ID을(를) 반환한다.
	 * @return jobId
	 */
	public String getJobId() {
		return jobId;
	}

	/**
	 * 작업ID을(를) 설정한다.
	 * @param jobId
	 */
	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	/**
	 * 작업명을(를) 반환한다.
	 * @return jobNm
	 */
	public String getJobNm() {
		return jobNm;
	}

	/**
	 * 작업명을(를) 설정한다.
	 * @param jobNm
	 */
	public void setJobNm(String jobNm) {
		this.jobNm = jobNm;
	}

	/**
	 * 실행주기을(를) 반환한다.
	 * @return cronExpr
	 */
	public String getCronExpr() {
		return cronExpr;
	}

	/**
	 * 실행주기을(를) 설정한다.
	 * @param cronExpr
	 */
	public void setCronExpr(String cronExpr) {
		this.cronExpr = cronExpr;
	}

	/**
	 * 실행빈을(를) 반환한다.
	 * @return beanNm
	 */
	public String getBeanNm() {
		return beanNm;
	}

	/**
	 * 실행빈을(를) 설정한다.
	 * @param beanNm
	 */
	public void setBeanNm(String beanNm) {
		this.beanNm = beanNm;
	}

	/**
	 * 사용여부을(를) 반환한다.
	 * @return useAt
	 */
	public String getUseAt() {
		return useAt;
	}

	/**
	 * 사용여부을(를) 설정한다.
	 * @param useAt
	 */
	public void setUseAt(String useAt) {
		this.useAt = useAt;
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
