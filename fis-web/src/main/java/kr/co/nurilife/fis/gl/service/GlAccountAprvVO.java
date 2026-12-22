package kr.co.nurilife.fis.gl.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountAprvVO.java
 * @Description : 계정과목 결재 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     신미경         최초생성
 * @ 2017.09.28     조은비         CSR-2017-0464 권한 체크 추가
 * @ 2023.03.02     권혁진         CSR-2023-0074 화면 항목 변경
 * @ 2024.10.02     한승우         CSR-2024-0392 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlAccountAprvVO extends CmmDefaultVO {

	private static final long serialVersionUID = 424666176336280067L;

	/** 계정코드 */
	private String acctCd;

	/** 결재순번 */
	private String aprvSeq;

	/** 계정명 */
	private String acctNm;

	/** 사용시작일 */
	private String useStartDt;

	/** 결재단계 */
	private String aprvStepCd;

	/** 결재자 */
	private String aprvUserId;

	/** 결재자명 */
	private String aprvUserNm;

	/** 요청자 */
	private String reqUserId;

	/** 요청일자 */
	private String reqDt;

	/** 결재일시 */
	private String aprvDt;

	/** 결재상태 */
	private String aprvStatCd;

	/** 결재의견 */
	private String aprvOpinionCn;

	/** 대결여부 */
	private String deputyYn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getAcctCd() {
		return acctCd;
	}

	public void setAcctCd(String acctCd) {
		this.acctCd = acctCd;
	}

	public String getAprvSeq() {
		return aprvSeq;
	}

	public void setAprvSeq(String aprvSeq) {
		this.aprvSeq = aprvSeq;
	}

	public String getAcctNm() {
		return acctNm;
	}

	public void setAcctNm(String acctNm) {
		this.acctNm = acctNm;
	}

	public String getUseStartDt() {
		return useStartDt;
	}

	public void setUseStartDt(String useStartDt) {
		this.useStartDt = useStartDt;
	}

	public String getAprvStepCd() {
		return aprvStepCd;
	}

	public void setAprvStepCd(String aprvStepCd) {
		this.aprvStepCd = aprvStepCd;
	}

	public String getAprvUserId() {
		return aprvUserId;
	}

	public void setAprvUserId(String aprvUserId) {
		this.aprvUserId = aprvUserId;
	}

	public String getAprvUserNm() {
		return aprvUserNm;
	}

	public void setAprvUserNm(String aprvUserNm) {
		this.aprvUserNm = aprvUserNm;
	}

	public String getReqUserId() {
		return reqUserId;
	}

	public void setReqUserId(String reqUserId) {
		this.reqUserId = reqUserId;
	}

	public String getReqDt() {
		return reqDt;
	}

	public void setReqDt(String reqDt) {
		this.reqDt = reqDt;
	}

	public String getAprvDt() {
		return aprvDt;
	}

	public void setAprvDt(String aprvDt) {
		this.aprvDt = aprvDt;
	}

	public String getAprvStatCd() {
		return aprvStatCd;
	}

	public void setAprvStatCd(String aprvStatCd) {
		this.aprvStatCd = aprvStatCd;
	}

	public String getAprvOpinionCn() {
		return aprvOpinionCn;
	}

	public void setAprvOpinionCn(String aprvOpinionCn) {
		this.aprvOpinionCn = aprvOpinionCn;
	}

	public String getDeputyYn() {
		return deputyYn;
	}

	public void setDeputyYn(String deputyYn) {
		this.deputyYn = deputyYn;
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
