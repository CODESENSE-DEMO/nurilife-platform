package kr.co.nurilife.ccs.cb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbOutCallFlow;
import kr.co.nurilife.ccs.cb.service.CbOutCallProcService;
import kr.co.nurilife.ccs.cb.service.CbOutCallService;
import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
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
 * @Class Name : CbOutCallProcController.java
 * @Description : 아웃바운드콜 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     강민호         최초생성
 * @ 2020.04.14     이정민         CSR-2020-0595 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbOutCallProcController {

	@Resource(name = "cbOutCallService")
	private CbOutCallService cbOutCallService;

	@Resource(name = "cbOutCallProcService")
	private CbOutCallProcService cbOutCallProcService;

	/**
	 * 아웃바운드콜 처리 화면
	 */
	@RequestMapping(value = "/cb/cbOutCall/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("outCallNo") String outCallNo, ModelMap model) throws Exception {
		CbOutCallVO vo = new CbOutCallVO();
		vo.setOutCallNo(outCallNo);
		vo = cbOutCallService.selectCbOutCall(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CbOutCallFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CbOutCallFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", cbOutCallProcService.retrieveHistory(outCallNo));
		return "cb/cbOutCall/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/cb/cbOutCall/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("outCallNo") String outCallNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(outCallNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CbOutCallFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("outCallNo", outCallNo);
		return "redirect:/cb/cbOutCall/proc.do";
	}

	private void apply(String outCallNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			cbOutCallProcService.allocate(outCallNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			cbOutCallProcService.begin(outCallNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			cbOutCallProcService.transfer(outCallNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			cbOutCallProcService.finish(outCallNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			cbOutCallProcService.terminate(outCallNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 아웃바운드콜 상태별 현황
	 */
	@RequestMapping(value = "/cb/cbOutCall/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", cbOutCallProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CbOutCallFlow.RULE.getStateNames());
		return "cb/cbOutCall/summary";
	}
}
