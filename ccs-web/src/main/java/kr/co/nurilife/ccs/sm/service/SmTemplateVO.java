package kr.co.nurilife.ccs.sm.service;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmTemplateVO.java
 * @Description : 메시지템플릿 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     임재현         최초생성
 * @ 2014.03.12     서준호         CSR-2014-0626 페이징 오류 수정
 * @ 2020.01.18     권혁진         CSR-2020-0721 정렬순서 변경
 * @ 2020.02.02     임재현         CSR-2020-0032 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SmTemplateVO extends CmmDefaultVO {

	private static final long serialVersionUID = 367371453620253809L;

	/** 템플릿번호 */
	private String templateNo;

	/** 템플릿명 */
	private String templateNm;

	/** 발송채널 */
	private String channelCd;

	/** 템플릿내용 */
	private String templateCn;

	/** 변수개수 */
	private String varCnt;

	/** 적용일자 */
	private String applyDt;

	/** 알림톡키 */
	private String kakaoKey;

	/** 대체발송여부 */
	private String replaceYn;

	/** 최대바이트 */
	private String maxByte;

	/** 상태 */
	private String statCd;

	/** 처리자 */
	private String procUserId;

	/** 비고 */
	private String rmkCn;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	public String getTemplateNo() {
		return templateNo;
	}

	public void setTemplateNo(String templateNo) {
		this.templateNo = templateNo;
	}

	public String getTemplateNm() {
		return templateNm;
	}

	public void setTemplateNm(String templateNm) {
		this.templateNm = templateNm;
	}

	public String getChannelCd() {
		return channelCd;
	}

	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	public String getTemplateCn() {
		return templateCn;
	}

	public void setTemplateCn(String templateCn) {
		this.templateCn = templateCn;
	}

	public String getVarCnt() {
		return varCnt;
	}

	public void setVarCnt(String varCnt) {
		this.varCnt = varCnt;
	}

	public String getApplyDt() {
		return applyDt;
	}

	public void setApplyDt(String applyDt) {
		this.applyDt = applyDt;
	}

	public String getKakaoKey() {
		return kakaoKey;
	}

	public void setKakaoKey(String kakaoKey) {
		this.kakaoKey = kakaoKey;
	}

	public String getReplaceYn() {
		return replaceYn;
	}

	public void setReplaceYn(String replaceYn) {
		this.replaceYn = replaceYn;
	}

	public String getMaxByte() {
		return maxByte;
	}

	public void setMaxByte(String maxByte) {
		this.maxByte = maxByte;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getProcUserId() {
		return procUserId;
	}

	public void setProcUserId(String procUserId) {
		this.procUserId = procUserId;
	}

	public String getRmkCn() {
		return rmkCn;
	}

	public void setRmkCn(String rmkCn) {
		this.rmkCn = rmkCn;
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
