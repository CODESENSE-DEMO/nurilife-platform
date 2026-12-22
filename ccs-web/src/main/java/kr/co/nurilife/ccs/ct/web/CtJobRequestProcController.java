package kr.co.nurilife.ccs.ct.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtJobRequestFlow;
import kr.co.nurilife.ccs.ct.service.CtJobRequestProcService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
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
 * @Class Name : CtJobRequestProcController.java
 * @Description : 업무의뢰 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtJobRequestProcController {

	@Resource(name = "ctJobRequestService")
	private CtJobRequestService ctJobRequestService;

	@Resource(name = "ctJobRequestProcService")
	private CtJobRequestProcService ctJobRequestProcService;

	/**
	 * 업무의뢰 처리 화면
	 */
	@RequestMapping(value = "/ct/ctJobRequest/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("jobReqNo") String jobReqNo, ModelMap model) throws Exception {
		CtJobRequestVO vo = new CtJobRequestVO();
		vo.setJobReqNo(jobReqNo);
		vo = ctJobRequestService.selectCtJobRequest(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CtJobRequestFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CtJobRequestFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ctJobRequestProcService.retrieveHistory(jobReqNo));
		return "ct/ctJobRequest/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ct/ctJobRequest/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("jobReqNo") String jobReqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(jobReqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CtJobRequestFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("jobReqNo", jobReqNo);
		return "redirect:/ct/ctJobRequest/proc.do";
	}

	private void apply(String jobReqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			ctJobRequestProcService.allocate(jobReqNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			ctJobRequestProcService.begin(jobReqNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			ctJobRequestProcService.transfer(jobReqNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			ctJobRequestProcService.finish(jobReqNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			ctJobRequestProcService.terminate(jobReqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 업무의뢰 상태별 현황
	 */
	@RequestMapping(value = "/ct/ctJobRequest/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ctJobRequestProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CtJobRequestFlow.RULE.getStateNames());
		return "ct/ctJobRequest/summary";
	}
}
