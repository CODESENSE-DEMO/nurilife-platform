package kr.co.nurilife.ccs.cb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbCallbackFlow;
import kr.co.nurilife.ccs.cb.service.CbCallbackProcService;
import kr.co.nurilife.ccs.cb.service.CbCallbackService;
import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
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
 * @Class Name : CbCallbackProcController.java
 * @Description : 콜백 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbCallbackProcController {

	@Resource(name = "cbCallbackService")
	private CbCallbackService cbCallbackService;

	@Resource(name = "cbCallbackProcService")
	private CbCallbackProcService cbCallbackProcService;

	/**
	 * 콜백 처리 화면
	 */
	@RequestMapping(value = "/cb/cbCallback/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("callbackNo") String callbackNo, ModelMap model) throws Exception {
		CbCallbackVO vo = new CbCallbackVO();
		vo.setCallbackNo(callbackNo);
		vo = cbCallbackService.selectCbCallback(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CbCallbackFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CbCallbackFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", cbCallbackProcService.retrieveHistory(callbackNo));
		return "cb/cbCallback/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/cb/cbCallback/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("callbackNo") String callbackNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(callbackNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CbCallbackFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("callbackNo", callbackNo);
		return "redirect:/cb/cbCallback/proc.do";
	}

	private void apply(String callbackNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			cbCallbackProcService.allocate(callbackNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			cbCallbackProcService.begin(callbackNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			cbCallbackProcService.transfer(callbackNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			cbCallbackProcService.finish(callbackNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			cbCallbackProcService.terminate(callbackNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 콜백 상태별 현황
	 */
	@RequestMapping(value = "/cb/cbCallback/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", cbCallbackProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CbCallbackFlow.RULE.getStateNames());
		return "cb/cbCallback/summary";
	}
}
