package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : KftcIfService.java
 * @Description : [KFTC 금융결제원] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class KftcIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KftcIfService.class);

	/**
	 * 출금이체 신청 등록 전문 생성 (E1100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE11ReqMsg buildE11(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE11ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE11ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		LOGGER.debug("build E1100 " + msg);
		return msg;
	}


	/**
	 * 출금이체 해지 전문 생성 (E1200)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE12ReqMsg buildE12(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE12ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE12ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		LOGGER.debug("build E1200 " + msg);
		return msg;
	}


	/**
	 * 출금 청구 전문 생성 (E2100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE21ReqMsg buildE21(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE21ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE21ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		LOGGER.debug("build E2100 " + msg);
		return msg;
	}


	/**
	 * 출금 결과 전문 생성 (E2200)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE22ReqMsg buildE22(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE22ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE22ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		LOGGER.debug("build E2200 " + msg);
		return msg;
	}


	/**
	 * 출금동의 증빙자료 등록 전문 생성 (E3100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE31ReqMsg buildE31(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE31ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE31ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		LOGGER.debug("build E3100 " + msg);
		return msg;
	}


	/**
	 * 계좌 실명 조회 전문 생성 (E4100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE41ReqMsg buildE41(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE41ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE41ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		LOGGER.debug("build E4100 " + msg);
		return msg;
	}


	/**
	 * 가상계좌 입금 통지 전문 생성 (E5100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE51ReqMsg buildE51(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE51ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE51ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		LOGGER.debug("build E5100 " + msg);
		return msg;
	}


	/**
	 * 보험금 지급 이체 전문 생성 (E6100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kftc.KftcE61ReqMsg buildE61(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kftc.KftcE61ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kftc.KftcE61ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setTransferDt(CmmIfUtil.nvl(param.get("transferDt")));
		msg.setBankCd(CmmIfUtil.nvl(param.get("bankCd")));
		msg.setTransferAmt(CmmIfUtil.nvl(param.get("transferAmt")));
		msg.setPayerNo(CmmIfUtil.nvl(param.get("payerNo")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setFeeAmt(CmmIfUtil.nvl(param.get("feeAmt")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setAgreeDt(CmmIfUtil.nvl(param.get("agreeDt")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setCmsInstCd(CmmIfUtil.nvl(param.get("cmsInstCd")));
		msg.setDepositorNm(CmmIfUtil.nvl(param.get("depositorNm")));
		msg.setDepositorJuminNo(CmmIfUtil.nvl(param.get("depositorJuminNo")));
		msg.setAcctNo(CmmIfUtil.nvl(param.get("acctNo")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setAgreeMethodCd(CmmIfUtil.nvl(param.get("agreeMethodCd")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		LOGGER.debug("build E6100 " + msg);
		return msg;
	}

}
