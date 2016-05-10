package kr.co.nurilife.nbs.pm.service;

import java.io.Serializable;
import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbRiderVO;

/**
 * @Class Name : PmCalcVO.java
 * @Description : 보험료 계산 입력/결과 VO
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     강민호        최초생성 (차세대 보험료 엔진 분리)
 * @ 2018.11.05     조은비        다자녀 할인(childCnt) 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.05.09
 * @version 1.0
 */
public class PmCalcVO implements Serializable {

	private static final long serialVersionUID = 6527318843290517712L;

	/** 청약번호 */
	private String contNo;

	/** 상품코드 */
	private String prodCd;

	/** 상품분류 */
	private String prodCatCd;

	/** 성별 */
	private String sexCd;

	/** 생년월일 */
	private String birthDt;

	/** 계약일(청약일) */
	private String contDt;

	/** 보험나이 */
	private int insAge;

	/** 주계약 가입금액(원). 연금/저축은 기본보험료 */
	private long sumAssured;

	/** 납입주기 */
	private String payCycleCd;

	/** 납입기간(년). 99=전기납 */
	private int payTermYy;

	/** 보험기간(년). 999=종신 */
	private int insTermYy;

	/** 모집채널 */
	private String channelCd;

	/** 자동이체여부 */
	private String autoTransferYn;

	/** 흡연여부 */
	private String smokeYn;

	/** 심사등급 */
	private String uwGradeCd;

	/** 할증률(%) */
	private int extraRate;

	/** 자녀수 (다자녀 할인) */
	private int childCnt;

	/** 특약 목록 */
	private List<NbRiderVO> riderList;

	/** 주계약 보험료(월납 기준) */
	private long basePremium;

	/** 특약 보험료 합계(월납 기준) */
	private long riderPremium;

	/** 할인액 */
	private long discAmt;

	/** 할증액 */
	private long extraAmt;

	/** 최종 보험료(납입주기 반영) */
	private long finalPremium;

	/** 계산 메시지 */
	private String calcMsg;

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

	public String getProdCatCd() {
		return prodCatCd;
	}

	public void setProdCatCd(String prodCatCd) {
		this.prodCatCd = prodCatCd;
	}

	public String getSexCd() {
		return sexCd;
	}

	public void setSexCd(String sexCd) {
		this.sexCd = sexCd;
	}

	public String getBirthDt() {
		return birthDt;
	}

	public void setBirthDt(String birthDt) {
		this.birthDt = birthDt;
	}

	public String getContDt() {
		return contDt;
	}

	public void setContDt(String contDt) {
		this.contDt = contDt;
	}

	public int getInsAge() {
		return insAge;
	}

	public void setInsAge(int insAge) {
		this.insAge = insAge;
	}

	public long getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(long sumAssured) {
		this.sumAssured = sumAssured;
	}

	public String getPayCycleCd() {
		return payCycleCd;
	}

	public void setPayCycleCd(String payCycleCd) {
		this.payCycleCd = payCycleCd;
	}

	public int getPayTermYy() {
		return payTermYy;
	}

	public void setPayTermYy(int payTermYy) {
		this.payTermYy = payTermYy;
	}

	public int getInsTermYy() {
		return insTermYy;
	}

	public void setInsTermYy(int insTermYy) {
		this.insTermYy = insTermYy;
	}

	public String getChannelCd() {
		return channelCd;
	}

	public void setChannelCd(String channelCd) {
		this.channelCd = channelCd;
	}

	public String getAutoTransferYn() {
		return autoTransferYn;
	}

	public void setAutoTransferYn(String autoTransferYn) {
		this.autoTransferYn = autoTransferYn;
	}

	public String getSmokeYn() {
		return smokeYn;
	}

	public void setSmokeYn(String smokeYn) {
		this.smokeYn = smokeYn;
	}

	public String getUwGradeCd() {
		return uwGradeCd;
	}

	public void setUwGradeCd(String uwGradeCd) {
		this.uwGradeCd = uwGradeCd;
	}

	public int getExtraRate() {
		return extraRate;
	}

	public void setExtraRate(int extraRate) {
		this.extraRate = extraRate;
	}

	public int getChildCnt() {
		return childCnt;
	}

	public void setChildCnt(int childCnt) {
		this.childCnt = childCnt;
	}

	public List<NbRiderVO> getRiderList() {
		return riderList;
	}

	public void setRiderList(List<NbRiderVO> riderList) {
		this.riderList = riderList;
	}

	public long getBasePremium() {
		return basePremium;
	}

	public void setBasePremium(long basePremium) {
		this.basePremium = basePremium;
	}

	public long getRiderPremium() {
		return riderPremium;
	}

	public void setRiderPremium(long riderPremium) {
		this.riderPremium = riderPremium;
	}

	public long getDiscAmt() {
		return discAmt;
	}

	public void setDiscAmt(long discAmt) {
		this.discAmt = discAmt;
	}

	public long getExtraAmt() {
		return extraAmt;
	}

	public void setExtraAmt(long extraAmt) {
		this.extraAmt = extraAmt;
	}

	public long getFinalPremium() {
		return finalPremium;
	}

	public void setFinalPremium(long finalPremium) {
		this.finalPremium = finalPremium;
	}

	public String getCalcMsg() {
		return calcMsg;
	}

	public void setCalcMsg(String calcMsg) {
		this.calcMsg = calcMsg;
	}

}
