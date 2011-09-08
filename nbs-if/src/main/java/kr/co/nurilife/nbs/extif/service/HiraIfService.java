package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : HiraIfService.java
 * @Description : [HIRA 실손청구 전산화 중계기관] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class HiraIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(HiraIfService.class);

	/**
	 * 실손 청구서 수신 전문 생성 (H0100)
	 */
	public kr.co.nurilife.nbs.extif.msg.hira.HiraH01ReqMsg buildH01(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.hira.HiraH01ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.hira.HiraH01ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setDrugAmt(CmmIfUtil.nvl(param.get("drugAmt")));
		msg.setNonCoveredAmt(CmmIfUtil.nvl(param.get("nonCoveredAmt")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setDeptCd(CmmIfUtil.nvl(param.get("deptCd")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setTreatEndDt(CmmIfUtil.nvl(param.get("treatEndDt")));
		msg.setSubDiagCd(CmmIfUtil.nvl(param.get("subDiagCd")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setFullCoveredAmt(CmmIfUtil.nvl(param.get("fullCoveredAmt")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setCoveredAmt(CmmIfUtil.nvl(param.get("coveredAmt")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setSurgeryCd(CmmIfUtil.nvl(param.get("surgeryCd")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setHospCd(CmmIfUtil.nvl(param.get("hospCd")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setDiagCd(CmmIfUtil.nvl(param.get("diagCd")));
		msg.setDoctorLicenseNo(CmmIfUtil.nvl(param.get("doctorLicenseNo")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setReceiptNo(CmmIfUtil.nvl(param.get("receiptNo")));
		msg.setTreatStartDt(CmmIfUtil.nvl(param.get("treatStartDt")));
		LOGGER.debug("build H0100 " + msg);
		return msg;
	}


	/**
	 * 진료비 영수증 전문 생성 (H0200)
	 */
	public kr.co.nurilife.nbs.extif.msg.hira.HiraH02ReqMsg buildH02(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.hira.HiraH02ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.hira.HiraH02ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setOutpatientCnt(CmmIfUtil.nvl(param.get("outpatientCnt")));
		msg.setNonCoveredAmt(CmmIfUtil.nvl(param.get("nonCoveredAmt")));
		msg.setSurgeryCd(CmmIfUtil.nvl(param.get("surgeryCd")));
		msg.setTotalAmt(CmmIfUtil.nvl(param.get("totalAmt")));
		msg.setHospCd(CmmIfUtil.nvl(param.get("hospCd")));
		msg.setSubDiagCd(CmmIfUtil.nvl(param.get("subDiagCd")));
		msg.setFullCoveredAmt(CmmIfUtil.nvl(param.get("fullCoveredAmt")));
		msg.setTreatEndDt(CmmIfUtil.nvl(param.get("treatEndDt")));
		msg.setInpatientDays(CmmIfUtil.nvl(param.get("inpatientDays")));
		msg.setTreatStartDt(CmmIfUtil.nvl(param.get("treatStartDt")));
		msg.setCoveredAmt(CmmIfUtil.nvl(param.get("coveredAmt")));
		msg.setReceiptNo(CmmIfUtil.nvl(param.get("receiptNo")));
		msg.setDrugAmt(CmmIfUtil.nvl(param.get("drugAmt")));
		msg.setDeptCd(CmmIfUtil.nvl(param.get("deptCd")));
		msg.setHospNm(CmmIfUtil.nvl(param.get("hospNm")));
		msg.setDiagCd(CmmIfUtil.nvl(param.get("diagCd")));
		msg.setDoctorLicenseNo(CmmIfUtil.nvl(param.get("doctorLicenseNo")));
		LOGGER.debug("build H0200 " + msg);
		return msg;
	}


	/**
	 * 진료비 세부내역 전문 생성 (H0300)
	 */
	public kr.co.nurilife.nbs.extif.msg.hira.HiraH03ReqMsg buildH03(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.hira.HiraH03ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.hira.HiraH03ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setDoctorLicenseNo(CmmIfUtil.nvl(param.get("doctorLicenseNo")));
		msg.setSurgeryCd(CmmIfUtil.nvl(param.get("surgeryCd")));
		msg.setTotalAmt(CmmIfUtil.nvl(param.get("totalAmt")));
		msg.setOutpatientCnt(CmmIfUtil.nvl(param.get("outpatientCnt")));
		msg.setInpatientDays(CmmIfUtil.nvl(param.get("inpatientDays")));
		msg.setTreatStartDt(CmmIfUtil.nvl(param.get("treatStartDt")));
		msg.setDeptCd(CmmIfUtil.nvl(param.get("deptCd")));
		msg.setFullCoveredAmt(CmmIfUtil.nvl(param.get("fullCoveredAmt")));
		msg.setNonCoveredAmt(CmmIfUtil.nvl(param.get("nonCoveredAmt")));
		msg.setReceiptNo(CmmIfUtil.nvl(param.get("receiptNo")));
		msg.setDrugAmt(CmmIfUtil.nvl(param.get("drugAmt")));
		msg.setHospCd(CmmIfUtil.nvl(param.get("hospCd")));
		msg.setDiagCd(CmmIfUtil.nvl(param.get("diagCd")));
		msg.setCoveredAmt(CmmIfUtil.nvl(param.get("coveredAmt")));
		msg.setSubDiagCd(CmmIfUtil.nvl(param.get("subDiagCd")));
		msg.setTreatEndDt(CmmIfUtil.nvl(param.get("treatEndDt")));
		msg.setHospNm(CmmIfUtil.nvl(param.get("hospNm")));
		LOGGER.debug("build H0300 " + msg);
		return msg;
	}


	/**
	 * 처방전 정보 전문 생성 (H0400)
	 */
	public kr.co.nurilife.nbs.extif.msg.hira.HiraH04ReqMsg buildH04(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.hira.HiraH04ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.hira.HiraH04ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setHospCd(CmmIfUtil.nvl(param.get("hospCd")));
		msg.setTotalAmt(CmmIfUtil.nvl(param.get("totalAmt")));
		msg.setFullCoveredAmt(CmmIfUtil.nvl(param.get("fullCoveredAmt")));
		msg.setDiagCd(CmmIfUtil.nvl(param.get("diagCd")));
		msg.setTreatStartDt(CmmIfUtil.nvl(param.get("treatStartDt")));
		msg.setDeptCd(CmmIfUtil.nvl(param.get("deptCd")));
		msg.setInpatientDays(CmmIfUtil.nvl(param.get("inpatientDays")));
		msg.setDrugAmt(CmmIfUtil.nvl(param.get("drugAmt")));
		msg.setDoctorLicenseNo(CmmIfUtil.nvl(param.get("doctorLicenseNo")));
		msg.setNonCoveredAmt(CmmIfUtil.nvl(param.get("nonCoveredAmt")));
		msg.setReceiptNo(CmmIfUtil.nvl(param.get("receiptNo")));
		msg.setCoveredAmt(CmmIfUtil.nvl(param.get("coveredAmt")));
		msg.setTreatEndDt(CmmIfUtil.nvl(param.get("treatEndDt")));
		msg.setOutpatientCnt(CmmIfUtil.nvl(param.get("outpatientCnt")));
		msg.setHospNm(CmmIfUtil.nvl(param.get("hospNm")));
		msg.setSubDiagCd(CmmIfUtil.nvl(param.get("subDiagCd")));
		msg.setSurgeryCd(CmmIfUtil.nvl(param.get("surgeryCd")));
		LOGGER.debug("build H0400 " + msg);
		return msg;
	}


	/**
	 * 처리결과 회신 전문 생성 (H0500)
	 */
	public kr.co.nurilife.nbs.extif.msg.hira.HiraH05ReqMsg buildH05(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.hira.HiraH05ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.hira.HiraH05ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		LOGGER.debug("build H0500 " + msg);
		return msg;
	}


	/**
	 * 추가서류 요청 전문 생성 (H0600)
	 */
	public kr.co.nurilife.nbs.extif.msg.hira.HiraH06ReqMsg buildH06(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.hira.HiraH06ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.hira.HiraH06ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setMsgBody(CmmIfUtil.nvl(param.get("msgBody")));
		msg.setAccidentPlace(CmmIfUtil.nvl(param.get("accidentPlace")));
		msg.setDenyReasonCd(CmmIfUtil.nvl(param.get("denyReasonCd")));
		msg.setClaimTypeCd(CmmIfUtil.nvl(param.get("claimTypeCd")));
		msg.setRecvMobileNo(CmmIfUtil.nvl(param.get("recvMobileNo")));
		msg.setClaimAmt(CmmIfUtil.nvl(param.get("claimAmt")));
		msg.setRecvNm(CmmIfUtil.nvl(param.get("recvNm")));
		msg.setPayAmt(CmmIfUtil.nvl(param.get("payAmt")));
		msg.setCallbackNo(CmmIfUtil.nvl(param.get("callbackNo")));
		msg.setClaimDt(CmmIfUtil.nvl(param.get("claimDt")));
		msg.setMsgTitle(CmmIfUtil.nvl(param.get("msgTitle")));
		msg.setSendDt(CmmIfUtil.nvl(param.get("sendDt")));
		msg.setPayDt(CmmIfUtil.nvl(param.get("payDt")));
		msg.setReturnReasonCd(CmmIfUtil.nvl(param.get("returnReasonCd")));
		msg.setClaimNo(CmmIfUtil.nvl(param.get("claimNo")));
		msg.setDocTypeCd(CmmIfUtil.nvl(param.get("docTypeCd")));
		msg.setTemplateCd(CmmIfUtil.nvl(param.get("templateCd")));
		msg.setRegistNo(CmmIfUtil.nvl(param.get("registNo")));
		msg.setDeliveryStatCd(CmmIfUtil.nvl(param.get("deliveryStatCd")));
		msg.setAccidentDt(CmmIfUtil.nvl(param.get("accidentDt")));
		msg.setAccidentCn(CmmIfUtil.nvl(param.get("accidentCn")));
		msg.setInvestYn(CmmIfUtil.nvl(param.get("investYn")));
		LOGGER.debug("build H0600 " + msg);
		return msg;
	}

}
