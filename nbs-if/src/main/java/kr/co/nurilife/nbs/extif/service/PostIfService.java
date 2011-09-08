package kr.co.nurilife.nbs.extif.service;

import java.util.Map;

import kr.co.nurilife.nbs.extif.CmmIfUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : PostIfService.java
 * @Description : [POST 우정사업본부] 요청 전문 생성 (업무 파라미터 Map -> 전문 VO)
 */
public class PostIfService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PostIfService.class);

	/**
	 * 등기우편 발송 의뢰 전문 생성 (P0100)
	 */
	public kr.co.nurilife.nbs.extif.msg.post.PostP01ReqMsg buildP01(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.post.PostP01ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.post.PostP01ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setMsgTitle(CmmIfUtil.nvl(param.get("msgTitle")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setTemplateCd(CmmIfUtil.nvl(param.get("templateCd")));
		msg.setCallbackNo(CmmIfUtil.nvl(param.get("callbackNo")));
		msg.setMsgBody(CmmIfUtil.nvl(param.get("msgBody")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setRecvNm(CmmIfUtil.nvl(param.get("recvNm")));
		msg.setDeliveryStatCd(CmmIfUtil.nvl(param.get("deliveryStatCd")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setRegistNo(CmmIfUtil.nvl(param.get("registNo")));
		msg.setRecvMobileNo(CmmIfUtil.nvl(param.get("recvMobileNo")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setDocTypeCd(CmmIfUtil.nvl(param.get("docTypeCd")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setReturnReasonCd(CmmIfUtil.nvl(param.get("returnReasonCd")));
		msg.setSendDt(CmmIfUtil.nvl(param.get("sendDt")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		LOGGER.debug("build P0100 " + msg);
		return msg;
	}


	/**
	 * 등기 배달 결과 전문 생성 (P0200)
	 */
	public kr.co.nurilife.nbs.extif.msg.post.PostP02ReqMsg buildP02(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.post.PostP02ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.post.PostP02ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setTotCnt(CmmIfUtil.nvl(param.get("totCnt")));
		msg.setSeqNo(CmmIfUtil.nvl(param.get("seqNo")));
		msg.setDeliveryStatCd(CmmIfUtil.nvl(param.get("deliveryStatCd")));
		msg.setDocTypeCd(CmmIfUtil.nvl(param.get("docTypeCd")));
		msg.setReturnReasonCd(CmmIfUtil.nvl(param.get("returnReasonCd")));
		msg.setMsgBody(CmmIfUtil.nvl(param.get("msgBody")));
		msg.setMsgTitle(CmmIfUtil.nvl(param.get("msgTitle")));
		msg.setRegistNo(CmmIfUtil.nvl(param.get("registNo")));
		msg.setTemplateCd(CmmIfUtil.nvl(param.get("templateCd")));
		msg.setRecvNm(CmmIfUtil.nvl(param.get("recvNm")));
		msg.setSendDt(CmmIfUtil.nvl(param.get("sendDt")));
		msg.setCallbackNo(CmmIfUtil.nvl(param.get("callbackNo")));
		msg.setRecvMobileNo(CmmIfUtil.nvl(param.get("recvMobileNo")));
		LOGGER.debug("build P0200 " + msg);
		return msg;
	}


	/**
	 * 반송 통지 전문 생성 (P0300)
	 */
	public kr.co.nurilife.nbs.extif.msg.post.PostP03ReqMsg buildP03(Map<String, String> param, String seqNo) {
		kr.co.nurilife.nbs.extif.msg.post.PostP03ReqMsg msg = new kr.co.nurilife.nbs.extif.msg.post.PostP03ReqMsg();
		msg.setSeqNo(seqNo);
		msg.setSendDtm(CmmIfUtil.now());
		msg.setMobileNo(CmmIfUtil.nvl(param.get("mobileNo")));
		msg.setSexCd(CmmIfUtil.nvl(param.get("sexCd")));
		msg.setMsgTitle(CmmIfUtil.nvl(param.get("msgTitle")));
		msg.setDeliveryStatCd(CmmIfUtil.nvl(param.get("deliveryStatCd")));
		msg.setAddr1(CmmIfUtil.nvl(param.get("addr1")));
		msg.setRecvNm(CmmIfUtil.nvl(param.get("recvNm")));
		msg.setSendDt(CmmIfUtil.nvl(param.get("sendDt")));
		msg.setRecvMobileNo(CmmIfUtil.nvl(param.get("recvMobileNo")));
		msg.setTemplateCd(CmmIfUtil.nvl(param.get("templateCd")));
		msg.setAddr2(CmmIfUtil.nvl(param.get("addr2")));
		msg.setReturnReasonCd(CmmIfUtil.nvl(param.get("returnReasonCd")));
		msg.setDocTypeCd(CmmIfUtil.nvl(param.get("docTypeCd")));
		msg.setRegistNo(CmmIfUtil.nvl(param.get("registNo")));
		msg.setCustGradeCd(CmmIfUtil.nvl(param.get("custGradeCd")));
		msg.setJobCd(CmmIfUtil.nvl(param.get("jobCd")));
		msg.setCiNo(CmmIfUtil.nvl(param.get("ciNo")));
		msg.setMsgBody(CmmIfUtil.nvl(param.get("msgBody")));
		msg.setZipCd(CmmIfUtil.nvl(param.get("zipCd")));
		msg.setTelNo(CmmIfUtil.nvl(param.get("telNo")));
		msg.setCallbackNo(CmmIfUtil.nvl(param.get("callbackNo")));
		msg.setEmail(CmmIfUtil.nvl(param.get("email")));
		msg.setForeignYn(CmmIfUtil.nvl(param.get("foreignYn")));
		msg.setBirthDt(CmmIfUtil.nvl(param.get("birthDt")));
		msg.setJuminNo(CmmIfUtil.nvl(param.get("juminNo")));
		msg.setCustNm(CmmIfUtil.nvl(param.get("custNm")));
		LOGGER.debug("build P0300 " + msg);
		return msg;
	}

}
