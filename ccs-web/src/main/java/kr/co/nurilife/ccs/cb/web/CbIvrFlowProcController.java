package kr.co.nurilife.ccs.cb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowFlow;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowProcService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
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
 * @Class Name : CbIvrFlowProcController.java
 * @Description : ARS시나리오 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     신미경         최초생성
 * @ 2014.10.26     이정민         CSR-2014-0766 정렬순서 변경
 * @ 2017.05.15     장혜린         CSR-2017-0617 화면 항목 변경
 * @ 2024.11.01     박지영         CSR-2024-0685 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbIvrFlowProcController {

	@Resource(name = "cbIvrFlowService")
	private CbIvrFlowService cbIvrFlowService;

	@Resource(name = "cbIvrFlowProcService")
	private CbIvrFlowProcService cbIvrFlowProcService;

	/**
	 * ARS시나리오 처리 화면
	 */
	@RequestMapping(value = "/cb/cbIvrFlow/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("ivrFlowNo") String ivrFlowNo, ModelMap model) throws Exception {
		CbIvrFlowVO vo = new CbIvrFlowVO();
		vo.setIvrFlowNo(ivrFlowNo);
		vo = cbIvrFlowService.selectCbIvrFlow(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CbIvrFlowFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CbIvrFlowFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", cbIvrFlowProcService.retrieveHistory(ivrFlowNo));
		return "cb/cbIvrFlow/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/cb/cbIvrFlow/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("ivrFlowNo") String ivrFlowNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(ivrFlowNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CbIvrFlowFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("ivrFlowNo", ivrFlowNo);
		return "redirect:/cb/cbIvrFlow/proc.do";
	}

	private void apply(String ivrFlowNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			cbIvrFlowProcService.allocate(ivrFlowNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			cbIvrFlowProcService.begin(ivrFlowNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			cbIvrFlowProcService.transfer(ivrFlowNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			cbIvrFlowProcService.finish(ivrFlowNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			cbIvrFlowProcService.terminate(ivrFlowNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * ARS시나리오 상태별 현황
	 */
	@RequestMapping(value = "/cb/cbIvrFlow/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", cbIvrFlowProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CbIvrFlowFlow.RULE.getStateNames());
		return "cb/cbIvrFlow/summary";
	}
}
