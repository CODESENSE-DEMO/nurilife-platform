package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : KliaIfService.java
 * @Description : [KLIA 생명보험협회] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class KliaIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KliaIfService.class);

	/**
	 * 모집인 등록 전문 생성 (L0100)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL01ReqMsg buildL01(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL01ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL01ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setEntryDt(CmmIfUtil.nvl(param.get("entryDt")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setEducationYn(CmmIfUtil.nvl(param.get("educationYn")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		LOGGER.debug("build L0100 " + msg);
		return msg;
	}


	/**
	 * 모집인 변경 전문 생성 (L0200)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL02ReqMsg buildL02(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL02ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL02ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setEducationYn(CmmIfUtil.nvl(param.get("educationYn")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setEntryDt(CmmIfUtil.nvl(param.get("entryDt")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		LOGGER.debug("build L0200 " + msg);
		return msg;
	}


	/**
	 * 모집인 해촉 전문 생성 (L0300)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL03ReqMsg buildL03(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL03ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL03ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setEntryDt(CmmIfUtil.nvl(param.get("entryDt")));
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setEducationYn(CmmIfUtil.nvl(param.get("educationYn")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		LOGGER.debug("build L0300 " + msg);
		return msg;
	}


	/**
	 * 모집인 조회 전문 생성 (L0400)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL04ReqMsg buildL04(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL04ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL04ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setEducationYn(CmmIfUtil.nvl(param.get("educationYn")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setEntryDt(CmmIfUtil.nvl(param.get("entryDt")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		LOGGER.debug("build L0400 " + msg);
		return msg;
	}


	/**
	 * 불완전판매 정보 등록 전문 생성 (L1100)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL11ReqMsg buildL11(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL11ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL11ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		LOGGER.debug("build L1100 " + msg);
		return msg;
	}


	/**
	 * 계약 이첩 전문 생성 (L1200)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL12ReqMsg buildL12(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL12ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL12ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setViolationCnt(CmmIfUtil.nvl(param.get("violationCnt")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setLicenseTypeCd(CmmIfUtil.nvl(param.get("licenseTypeCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setGaCd(CmmIfUtil.nvl(param.get("gaCd")));
		msg.setAgentTypeCd(CmmIfUtil.nvl(param.get("agentTypeCd")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setAgentJuminNo(CmmIfUtil.nvl(param.get("agentJuminNo")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setAgentNm(CmmIfUtil.nvl(param.get("agentNm")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setRetireDt(CmmIfUtil.nvl(param.get("retireDt")));
		msg.setAgentRegNo(CmmIfUtil.nvl(param.get("agentRegNo")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setEducationYn(CmmIfUtil.nvl(param.get("educationYn")));
		msg.setEntryDt(CmmIfUtil.nvl(param.get("entryDt")));
		msg.setOrgCd(CmmIfUtil.nvl(param.get("orgCd")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		LOGGER.debug("build L1200 " + msg);
		return msg;
	}


	/**
	 * 보험금 청구 접수 공유 전문 생성 (L2100)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL21ReqMsg buildL21(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL21ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL21ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		LOGGER.debug("build L2100 " + msg);
		return msg;
	}


	/**
	 * 상품 공시정보 등록 전문 생성 (L3100)
	 */
	public kr.co.nurilife.nbs.extif.msg.klia.KliaL31ReqMsg buildL31(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.klia.KliaL31ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.klia.KliaL31ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		LOGGER.debug("build L3100 " + msg);
		return msg;
	}

}
