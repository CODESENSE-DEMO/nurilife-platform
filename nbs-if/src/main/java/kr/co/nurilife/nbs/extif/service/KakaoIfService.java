package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : KakaoIfService.java
 * @Description : [KKO 알림톡 중계사] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class KakaoIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KakaoIfService.class);

	/**
	 * 알림톡 발송 요청 전문 생성 (K0100)
	 */
	public kr.co.nurilife.nbs.extif.msg.kakao.KakaoK01ReqMsg buildK01(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kakao.KakaoK01ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kakao.KakaoK01ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setRegistNo(CmmIfUtil.nvl(param.get("registNo")));
		msg.setMainRiderCd(CmmIfUtil.nvl(param.get("mainRiderCd")));
		msg.setBenefNm(CmmIfUtil.nvl(param.get("benefNm")));
		msg.setSendDt(CmmIfUtil.nvl(param.get("sendDt")));
		msg.setContDt(CmmIfUtil.nvl(param.get("contDt")));
		msg.setCancelDt(CmmIfUtil.nvl(param.get("cancelDt")));
		msg.setPayCycleCd(CmmIfUtil.nvl(param.get("payCycleCd")));
		msg.setRecvNm(CmmIfUtil.nvl(param.get("recvNm")));
		msg.setInsuredJuminNo(CmmIfUtil.nvl(param.get("insuredJuminNo")));
		msg.setCallbackNo(CmmIfUtil.nvl(param.get("callbackNo")));
		msg.setRecvMobileNo(CmmIfUtil.nvl(param.get("recvMobileNo")));
		msg.setProdNm(CmmIfUtil.nvl(param.get("prodNm")));
		msg.setRiderCnt(CmmIfUtil.nvl(param.get("riderCnt")));
		msg.setMsgBody(CmmIfUtil.nvl(param.get("msgBody")));
		msg.setDeliveryStatCd(CmmIfUtil.nvl(param.get("deliveryStatCd")));
		msg.setCancelReasonCd(CmmIfUtil.nvl(param.get("cancelReasonCd")));
		msg.setMsgTitle(CmmIfUtil.nvl(param.get("msgTitle")));
		msg.setPayTermYy(CmmIfUtil.nvl(param.get("payTermYy")));
		msg.setExpDt(CmmIfUtil.nvl(param.get("expDt")));
		msg.setTemplateCd(CmmIfUtil.nvl(param.get("templateCd")));
		msg.setProdCd(CmmIfUtil.nvl(param.get("prodCd")));
		msg.setProdTypeCd(CmmIfUtil.nvl(param.get("prodTypeCd")));
		msg.setReturnReasonCd(CmmIfUtil.nvl(param.get("returnReasonCd")));
		msg.setContNo(CmmIfUtil.nvl(param.get("contNo")));
		msg.setPremium(CmmIfUtil.nvl(param.get("premium")));
		msg.setContractorJuminNo(CmmIfUtil.nvl(param.get("contractorJuminNo")));
		msg.setContStatCd(CmmIfUtil.nvl(param.get("contStatCd")));
		msg.setSumAssured(CmmIfUtil.nvl(param.get("sumAssured")));
		msg.setInsuredNm(CmmIfUtil.nvl(param.get("insuredNm")));
		msg.setInsTermYy(CmmIfUtil.nvl(param.get("insTermYy")));
		msg.setContractorNm(CmmIfUtil.nvl(param.get("contractorNm")));
		msg.setLapseDt(CmmIfUtil.nvl(param.get("lapseDt")));
		msg.setDocTypeCd(CmmIfUtil.nvl(param.get("docTypeCd")));
		LOGGER.debug("build K0100 " + msg);
		return msg;
	}


	/**
	 * 알림톡 발송 결과 전문 생성 (K0200)
	 */
	public kr.co.nurilife.nbs.extif.msg.kakao.KakaoK02ReqMsg buildK02(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.kakao.KakaoK02ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.kakao.KakaoK02ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setMsgBody(CmmIfUtil.nvl(param.get("msgBody")));
		msg.setSendDt(CmmIfUtil.nvl(param.get("sendDt")));
		msg.setRecvMobileNo(CmmIfUtil.nvl(param.get("recvMobileNo")));
		msg.setMsgTitle(CmmIfUtil.nvl(param.get("msgTitle")));
		msg.setRegistNo(CmmIfUtil.nvl(param.get("registNo")));
		msg.setDeliveryStatCd(CmmIfUtil.nvl(param.get("deliveryStatCd")));
		msg.setDocTypeCd(CmmIfUtil.nvl(param.get("docTypeCd")));
		msg.setReturnReasonCd(CmmIfUtil.nvl(param.get("returnReasonCd")));
		msg.setTemplateCd(CmmIfUtil.nvl(param.get("templateCd")));
		msg.setCallbackNo(CmmIfUtil.nvl(param.get("callbackNo")));
		msg.setRecvNm(CmmIfUtil.nvl(param.get("recvNm")));
		LOGGER.debug("build K0200 " + msg);
		return msg;
	}

}
