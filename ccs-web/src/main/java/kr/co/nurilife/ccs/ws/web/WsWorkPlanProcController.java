package kr.co.nurilife.ccs.ws.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanFlow;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanProcService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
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
 * @Class Name : WsWorkPlanProcController.java
 * @Description : 근무계획 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     강민호         최초생성
 * @ 2020.08.08     오지은         CSR-2020-0265 불필요 로그 정리
 * @ 2023.07.07     이정민         CSR-2023-0709 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsWorkPlanProcController {

	@Resource(name = "wsWorkPlanService")
	private WsWorkPlanService wsWorkPlanService;

	@Resource(name = "wsWorkPlanProcService")
	private WsWorkPlanProcService wsWorkPlanProcService;

	/**
	 * 근무계획 처리 화면
	 */
	@RequestMapping(value = "/ws/wsWorkPlan/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("workPlanNo") String workPlanNo, ModelMap model) throws Exception {
		WsWorkPlanVO vo = new WsWorkPlanVO();
		vo.setWorkPlanNo(workPlanNo);
		vo = wsWorkPlanService.selectWsWorkPlan(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", WsWorkPlanFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", WsWorkPlanFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", wsWorkPlanProcService.retrieveHistory(workPlanNo));
		return "ws/wsWorkPlan/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ws/wsWorkPlan/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("workPlanNo") String workPlanNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(workPlanNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", WsWorkPlanFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("workPlanNo", workPlanNo);
		return "redirect:/ws/wsWorkPlan/proc.do";
	}

	private void apply(String workPlanNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			wsWorkPlanProcService.allocate(workPlanNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			wsWorkPlanProcService.begin(workPlanNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			wsWorkPlanProcService.transfer(workPlanNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			wsWorkPlanProcService.finish(workPlanNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			wsWorkPlanProcService.terminate(workPlanNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 근무계획 상태별 현황
	 */
	@RequestMapping(value = "/ws/wsWorkPlan/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", wsWorkPlanProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", WsWorkPlanFlow.RULE.getStateNames());
		return "ws/wsWorkPlan/summary";
	}
}
