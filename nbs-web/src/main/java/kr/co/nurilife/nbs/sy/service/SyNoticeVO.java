package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyNoticeVO.java
 * @Description : 공지사항 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     한승우         최초생성
 * @ 2012.01.28     최동욱         CSR-2012-0240 정렬순서 변경
 * @ 2012.11.03     박지영         CSR-2012-0799 권한 체크 추가
 * @ 2013.02.17     한승우         CSR-2013-0869 운영 오류 수정
 * @ 2021.02.08     서준호         CSR-2021-0705 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SyNoticeVO extends CmmDefaultVO {

	private static final long serialVersionUID = 447906205998960718L;

	/** 게시물ID */
	private String nttId;

	/** 제목 */
	private String nttSj;

	/** 내용 */
	private String nttCn;

	/** 게시자ID */
	private String ntcrId;

	/** 게시시작일 */
	private String ntceBgnde;

	/** 게시종료일 */
	private String ntceEndde;

	/** 조회수 */
	private String inqireCo;

	/** 첨부파일ID */
	private String atchFileId;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getNttId() {
		return nttId;
	}

	public void setNttId(String nttId) {
		this.nttId = nttId;
	}

	public String getNttSj() {
		return nttSj;
	}

	public void setNttSj(String nttSj) {
		this.nttSj = nttSj;
	}

	public String getNttCn() {
		return nttCn;
	}

	public void setNttCn(String nttCn) {
		this.nttCn = nttCn;
	}

	public String getNtcrId() {
		return ntcrId;
	}

	public void setNtcrId(String ntcrId) {
		this.ntcrId = ntcrId;
	}

	public String getNtceBgnde() {
		return ntceBgnde;
	}

	public void setNtceBgnde(String ntceBgnde) {
		this.ntceBgnde = ntceBgnde;
	}

	public String getNtceEndde() {
		return ntceEndde;
	}

	public void setNtceEndde(String ntceEndde) {
		this.ntceEndde = ntceEndde;
	}

	public String getInqireCo() {
		return inqireCo;
	}

	public void setInqireCo(String inqireCo) {
		this.inqireCo = inqireCo;
	}

	public String getAtchFileId() {
		return atchFileId;
	}

	public void setAtchFileId(String atchFileId) {
		this.atchFileId = atchFileId;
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
