package kr.co.nurilife.ccs.cb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbInCallFlow;
import kr.co.nurilife.ccs.cb.service.CbInCallProcService;
import kr.co.nurilife.ccs.cb.service.CbInCallService;
import kr.co.nurilife.ccs.cb.service.CbInCallVO;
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
 * @Class Name : CbInCallProcController.java
 * @Description : 인바운드콜 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     권혁진         최초생성
 * @ 2014.06.23     서준호         CSR-2014-0099 상품 개정 반영
 * @ 2016.06.07     정수진         CSR-2016-0034 정렬순서 변경
 * @ 2023.01.28     강민호         CSR-2023-0114 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbInCallProcController {

	@Resource(name = "cbInCallService")
	private CbInCallService cbInCallService;

	@Resource(name = "cbInCallProcService")
	private CbInCallProcService cbInCallProcService;

	/**
	 * 인바운드콜 처리 화면
	 */
	@RequestMapping(value = "/cb/cbInCall/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("callNo") String callNo, ModelMap model) throws Exception {
		CbInCallVO vo = new CbInCallVO();
		vo.setCallNo(callNo);
		vo = cbInCallService.selectCbInCall(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CbInCallFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CbInCallFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", cbInCallProcService.retrieveHistory(callNo));
		return "cb/cbInCall/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/cb/cbInCall/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("callNo") String callNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(callNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CbInCallFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("callNo", callNo);
		return "redirect:/cb/cbInCall/proc.do";
	}

	private void apply(String callNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			cbInCallProcService.allocate(callNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			cbInCallProcService.begin(callNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			cbInCallProcService.transfer(callNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			cbInCallProcService.finish(callNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			cbInCallProcService.terminate(callNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 인바운드콜 상태별 현황
	 */
	@RequestMapping(value = "/cb/cbInCall/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", cbInCallProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CbInCallFlow.RULE.getStateNames());
		return "cb/cbInCall/summary";
	}
}
