package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbContractVO.java
 * @Description : 청약 VO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     정수진         최초생성
 * @ 2023.09.13     조은비         CSR-2023-0475 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class NbContractVO extends CmmDefaultVO {

	private static final long serialVersionUID = 591023274722260188L;

	/** 청약번호 */
	private String contNo;

	/** 상품코드 */
	private String prodCd;

	/** 계약자고객번호 */
	private String contractorNo;

	/** 피보험자고객번호 */
	private String insuredNo;

	/** 피보험자명 */
	private String insuredNm;

	/** 피보험자주민번호 */
	private String juminNo;

	/** 생년월일 */
	private String birthDt;

	/** 성별 */
	private String sexCd;

	/** 직업코드 */
	private String jobCd;

	/** 직업위험등급 */
	private String jobGrade;

	/** 키 */
	private String heightCm;

	/** 몸무게 */
	private String weightKg;

	/** 흡연여부 */
	private String smokeYn;

	/** 음주정도 */
	private String drinkCd;

	/** 외국인여부 */
	private String foreignYn;

	/** 체류자격 */
	private String visaCd;

	/** 연소득 */
	private String annualIncome;

	/** 주계약가입금액 */
	private String sumAssured;

	/** 합계보험료 */
	private String premium;

	/** 납입주기 */
	private String payCycleCd;

	/** 납입기간 */
	private String payTermYy;

	/** 보험기간 */
	private String insTermYy;

	/** 청약일 */
	private String contDt;

	/** 청약상태 */
	private String statCd;

	/** 심사결과 */
	private String uwResultCd;

	/** 심사등급 */
	private String uwGradeCd;

	/** 할증률 */
	private String extraRate;

	/** 모집채널 */
	private String channelCd;

	/** 설계사코드 */
	private String agentCd;

	/** 지점코드 */
	private String branchCd;

	/** 출산예정일 */
	private String dueBirthDt;

	/** 연금개시나이 */
	private String annuityStartAge;

	/** 등록자ID */
	private String regId;

	/** 등록일시 */
	private String regDt;

	/** 수정자ID */
	private String updId;

	/** 수정일시 */
	private String updDt;

	/** 청약특약 목록 (심사/보험료계산용) */
	private List<NbRiderVO> riderList;

	/** 고지사항 목록 (심사용) */
	private List<NbDisclosureVO> discList;

	/** 상품명 (조회용) */
	private String prodNm;

	/** 상품분류 (조회용) */
	private String prodCatCd;

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getProdCd() {
		return prodCd;
	}

	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}

	public String getContractorNo() {
		return contractorNo;
	}

	public void setContractorNo(String contractorNo) {
		this.contractorNo = contractorNo;
	}

	public String getInsuredNo() {
		return insuredNo;
	}

	public void setInsuredNo(String insuredNo) {
		this.insuredNo = insuredNo;
	}

	public String getInsuredNm() {
		return insuredNm;
	}

	public void setInsuredNm(String insuredNm) {
		this.insuredNm = insuredNm;
	}

	public String getJuminNo() {
		return juminNo;
	}

	public void setJuminNo(String juminNo) {
		this.juminNo = juminNo;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getJobCd() {
		return jobCd;
	}

	public void setJobCd(String jobCd) {
		this.jobCd = jobCd;
	}

	public String getJobGrade() {
		return jobGrade;
	}

	public void setJobGrade(String jobGrade) {
		this.jobGrade = jobGrade;
	}

	public String getHeightCm() {
		return heightCm;
	}

	public void setHeightCm(String heightCm) {
		this.heightCm = heightCm;
	}

	public String getWeightKg() {
		return weightKg;
	}

	public void setWeightKg(String weightKg) {
		this.weightKg = weightKg;
	}

	public String getSmokeYn() {
		return smokeYn;
	}

	public void setSmokeYn(String smokeYn) {
		this.smokeYn = smokeYn;
	}

	public String getDrinkCd() {
		return drinkCd;
	}

	public void setDrinkCd(String drinkCd) {
		this.drinkCd = drinkCd;
	}

	public String getForeignYn() {
		return foreignYn;
	}

	public void setForeignYn(String foreignYn) {
		this.foreignYn = foreignYn;
	}

	public String getVisaCd() {
		return visaCd;
	}

	public void setVisaCd(String visaCd) {
		this.visaCd = visaCd;
	}

	public String getAnnualIncome() {
		return annualIncome;
	}

	public void setAnnualIncome(String annualIncome) {
		this.annualIncome = annualIncome;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getPremium() {
		return premium;
	}

	public void setPremium(String premium) {
		this.premium = premium;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public String getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(String payTermYy) {
		this.payTermYy = payTermYy;
	}

	public String getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(String insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public String getStatCd() {
		return statCd;
	}

	public void setStatCd(String statCd) {
		this.statCd = statCd;
	}

	public String getUwResultCd() {
		return uwResultCd;
	}

	public void setUwResultCd(String uwResultCd) {
		this.uwResultCd = uwResultCd;
	}

	public String getUwGradeCd() {
		return uwGradeCd;
	}

	public void setUwGradeCd(String uwGradeCd) {
		this.uwGradeCd = uwGradeCd;
	}

	public String getExtraRate() {
		return extraRate;
	}

	public void setExtraRate(String extraRate) {
		this.extraRate = extraRate;
	}

	public String getChannelCd() {
		return channelCd;
	}

	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	public String getAgentCd() {
		return agentCd;
	}

	public void setAgentCd(String agentCd) {
		this.agentCd = agentCd;
	}

	public String getBranchCd() {
		return branchCd;
	}

	public void setBranchCd(String branchCd) {
		this.branchCd = branchCd;
	}

	public String getDueBirthDt() {
		return dueBirthDt;
	}

	public void setDueBirthDt(String dueBirthDt) {
		this.dueBirthDt = dueBirthDt;
	}

	public String getAnnuityStartAge() {
		return annuityStartAge;
	}

	public void setAnnuityStartAge(String annuityStartAge) {
		this.annuityStartAge = annuityStartAge;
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

	public List<NbRiderVO> getRiderList() {
		return riderList;
	}

	public void setRiderList(List<NbRiderVO> riderList) {
		this.riderList = riderList;
	}

	public List<NbDisclosureVO> getDiscList() {
		return discList;
	}

	public void setDiscList(List<NbDisclosureVO> discList) {
		this.discList = discList;
	}

	public String getProdNm() {
		return prodNm;
	}

	public void setProdNm(String prodNm) {
		this.prodNm = prodNm;
	}

	public String getProdCatCd() {
		return prodCatCd;
	}

	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

}
