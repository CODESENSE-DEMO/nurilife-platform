package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : KcisIfService.java
 * @Description : [KCIS 한국신용정보원] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class KcisIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KcisIfService.class);

	/**
	 * 계약정보 등록 전문 생성 (C0100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC01ReqMsg buildC01(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC01ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC01ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setEntryDt(CmmIfUtil.nvl(param.get("entryDt")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setEducationYn(CmmIfUtil.nvl(param.get("educationYn")));
		LOGGER.debug("build C0100 " + msg);
		return msg;
	}


	/**
	 * 계약정보 변경 전문 생성 (C0200)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC02ReqMsg buildC02(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC02ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC02ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		LOGGER.debug("build C0200 " + msg);
		return msg;
	}


	/**
	 * 계약정보 해지 전문 생성 (C0300)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC03ReqMsg buildC03(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC03ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC03ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		LOGGER.debug("build C0300 " + msg);
		return msg;
	}


	/**
	 * 계약정보 조회 전문 생성 (C0400)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC04ReqMsg buildC04(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC04ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC04ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		LOGGER.debug("build C0400 " + msg);
		return msg;
	}


	/**
	 * 다수계약 조회 전문 생성 (C0500)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC05ReqMsg buildC05(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC05ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC05ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		LOGGER.debug("build C0500 " + msg);
		return msg;
	}


	/**
	 * 보험금 지급정보 등록 전문 생성 (C0600)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC06ReqMsg buildC06(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC06ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC06ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		LOGGER.debug("build C0600 " + msg);
		return msg;
	}


	/**
	 * 사고정보 조회 전문 생성 (C0700)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC07ReqMsg buildC07(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC07ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC07ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		LOGGER.debug("build C0700 " + msg);
		return msg;
	}


	/**
	 * 실손 중복가입 조회 전문 생성 (C0800)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC08ReqMsg buildC08(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC08ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC08ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		LOGGER.debug("build C0800 " + msg);
		return msg;
	}


	/**
	 * 보험사기 혐의정보 조회 전문 생성 (C0900)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC09ReqMsg buildC09(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC09ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC09ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setSurgeryCd(CmmIfUtil.nvl(param.get("surgeryCd")));
		msg.setTotalAmt(CmmIfUtil.nvl(param.get("totalAmt")));
		msg.setNonCoveredAmt(CmmIfUtil.nvl(param.get("nonCoveredAmt")));
		msg.setHospNm(CmmIfUtil.nvl(param.get("hospNm")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setCoveredAmt(CmmIfUtil.nvl(param.get("coveredAmt")));
		msg.setDiagCd(CmmIfUtil.nvl(param.get("diagCd")));
		msg.setOutpatientCnt(CmmIfUtil.nvl(param.get("outpatientCnt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setDoctorLicenseNo(CmmIfUtil.nvl(param.get("doctorLicenseNo")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setTreatEndDt(CmmIfUtil.nvl(param.get("treatEndDt")));
		msg.setDeptCd(CmmIfUtil.nvl(param.get("deptCd")));
		msg.setTreatStartDt(CmmIfUtil.nvl(param.get("treatStartDt")));
		msg.setHospCd(CmmIfUtil.nvl(param.get("hospCd")));
		msg.setSubDiagCd(CmmIfUtil.nvl(param.get("subDiagCd")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setDrugAmt(CmmIfUtil.nvl(param.get("drugAmt")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setInpatientDays(CmmIfUtil.nvl(param.get("inpatientDays")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setFullCoveredAmt(CmmIfUtil.nvl(param.get("fullCoveredAmt")));
		msg.setReceiptNo(CmmIfUtil.nvl(param.get("receiptNo")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		LOGGER.debug("build C0900 " + msg);
		return msg;
	}


	/**
	 * 휴면보험금 정보 등록 전문 생성 (C1000)
	 */
	public kr.co.nurilife.nbs.extif.msg.kcis.KcisC10ReqMsg buildC10(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kcis.KcisC10ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kcis.KcisC10ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		LOGGER.debug("build C1000 " + msg);
		return msg;
	}

}
