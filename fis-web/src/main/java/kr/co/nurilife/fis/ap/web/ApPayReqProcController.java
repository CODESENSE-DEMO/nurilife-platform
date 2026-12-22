package kr.co.nurilife.fis.ap.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApPayReqFlow;
import kr.co.nurilife.fis.ap.service.ApPayReqProcService;
import kr.co.nurilife.fis.ap.service.ApPayReqService;
import kr.co.nurilife.fis.ap.service.ApPayReqVO;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * @Class Name : ApPayReqProcController.java
 * @Description : 지급요청 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApPayReqProcController {

	@Resource(name = "apPayReqService")
	private ApPayReqService apPayReqService;

	@Resource(name = "apPayReqProcService")
	private ApPayReqProcService apPayReqProcService;

	/**
	 * 지급요청 처리 화면
	 */
	@RequestMapping(value = "/ap/apPayReq/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("payReqNo") String payReqNo, ModelMap model) throws Exception {
		ApPayReqVO vo = new ApPayReqVO();
		vo.setPayReqNo(payReqNo);
		vo = apPayReqService.selectApPayReq(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ApPayReqFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ApPayReqFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", apPayReqProcService.retrieveHistory(payReqNo));
		return "ap/apPayReq/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ap/apPayReq/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("payReqNo") String payReqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(payReqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ApPayReqFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("payReqNo", payReqNo);
		return "redirect:/ap/apPayReq/proc.do";
	}

	private void apply(String payReqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			apPayReqProcService.requestAprv(payReqNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			apPayReqProcService.approve(payReqNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			apPayReqProcService.reject(payReqNo, user, reasonCn);
		} else if ("post".equals(action)) {
			apPayReqProcService.post(payReqNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			apPayReqProcService.cancel(payReqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 지급요청 상태별 현황
	 */
	@RequestMapping(value = "/ap/apPayReq/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", apPayReqProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ApPayReqFlow.RULE.getStateNames());
		return "ap/apPayReq/summary";
	}
}
