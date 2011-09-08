package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : NtsIfService.java
 * @Description : [NTS 국세청] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class NtsIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NtsIfService.class);

	/**
	 * 연말정산 보험료 납입내역 전문 생성 (N0100)
	 */
	public kr.co.nurilife.nbs.extif.msg.nts.NtsN01ReqMsg buildN01(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.nts.NtsN01ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.nts.NtsN01ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setPayerBizNo(CmmIfUtil.nvl(param.get("payerBizNo")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setTaxTypeCd(CmmIfUtil.nvl(param.get("taxTypeCd")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setPaidAmt(CmmIfUtil.nvl(param.get("paidAmt")));
		msg.setDeductAmt(CmmIfUtil.nvl(param.get("deductAmt")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setLocalTaxAmt(CmmIfUtil.nvl(param.get("localTaxAmt")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setTaxYear(CmmIfUtil.nvl(param.get("taxYear")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setIncomeAmt(CmmIfUtil.nvl(param.get("incomeAmt")));
		msg.setPayMonth(CmmIfUtil.nvl(param.get("payMonth")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setWithholdAmt(CmmIfUtil.nvl(param.get("withholdAmt")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		LOGGER.debug("build N0100 " + msg);
		return msg;
	}


	/**
	 * 연금소득 지급명세 전문 생성 (N0200)
	 */
	public kr.co.nurilife.nbs.extif.msg.nts.NtsN02ReqMsg buildN02(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.nts.NtsN02ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.nts.NtsN02ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setIncomeAmt(CmmIfUtil.nvl(param.get("incomeAmt")));
		msg.setPayMonth(CmmIfUtil.nvl(param.get("payMonth")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setLocalTaxAmt(CmmIfUtil.nvl(param.get("localTaxAmt")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setTaxYear(CmmIfUtil.nvl(param.get("taxYear")));
		msg.setPaidAmt(CmmIfUtil.nvl(param.get("paidAmt")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setPayerBizNo(CmmIfUtil.nvl(param.get("payerBizNo")));
		msg.setWithholdAmt(CmmIfUtil.nvl(param.get("withholdAmt")));
		msg.setTaxTypeCd(CmmIfUtil.nvl(param.get("taxTypeCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setDeductAmt(CmmIfUtil.nvl(param.get("deductAmt")));
		LOGGER.debug("build N0200 " + msg);
		return msg;
	}


	/**
	 * 해약환급금 이자소득 지급명세 전문 생성 (N0300)
	 */
	public kr.co.nurilife.nbs.extif.msg.nts.NtsN03ReqMsg buildN03(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.nts.NtsN03ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.nts.NtsN03ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setTaxYear(CmmIfUtil.nvl(param.get("taxYear")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setPayerBizNo(CmmIfUtil.nvl(param.get("payerBizNo")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setDeductAmt(CmmIfUtil.nvl(param.get("deductAmt")));
		msg.setWithholdAmt(CmmIfUtil.nvl(param.get("withholdAmt")));
		msg.setTaxTypeCd(CmmIfUtil.nvl(param.get("taxTypeCd")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setIncomeAmt(CmmIfUtil.nvl(param.get("incomeAmt")));
		msg.setLocalTaxAmt(CmmIfUtil.nvl(param.get("localTaxAmt")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setPayMonth(CmmIfUtil.nvl(param.get("payMonth")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setPaidAmt(CmmIfUtil.nvl(param.get("paidAmt")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		LOGGER.debug("build N0300 " + msg);
		return msg;
	}


	/**
	 * 보험금 기타소득 지급명세 전문 생성 (N0400)
	 */
	public kr.co.nurilife.nbs.extif.msg.nts.NtsN04ReqMsg buildN04(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.nts.NtsN04ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.nts.NtsN04ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setPaidAmt(CmmIfUtil.nvl(param.get("paidAmt")));
		msg.setIncomeAmt(CmmIfUtil.nvl(param.get("incomeAmt")));
		msg.setWithholdAmt(CmmIfUtil.nvl(param.get("withholdAmt")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setLocalTaxAmt(CmmIfUtil.nvl(param.get("localTaxAmt")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setPayerBizNo(CmmIfUtil.nvl(param.get("payerBizNo")));
		msg.setPayMonth(CmmIfUtil.nvl(param.get("payMonth")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setDeductAmt(CmmIfUtil.nvl(param.get("deductAmt")));
		msg.setTaxTypeCd(CmmIfUtil.nvl(param.get("taxTypeCd")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		msg.setTaxYear(CmmIfUtil.nvl(param.get("taxYear")));
		LOGGER.debug("build N0400 " + msg);
		return msg;
	}

}
