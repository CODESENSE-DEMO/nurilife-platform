package kr.co.nurilife.cpt.rq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqLoanReqFlow;
import kr.co.nurilife.cpt.rq.service.RqLoanReqProcService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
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
 * @Class Name : RqLoanReqProcController.java
 * @Description : 보험계약대출신청 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqLoanReqProcController {

	@Resource(name = "rqLoanReqService")
	private RqLoanReqService rqLoanReqService;

	@Resource(name = "rqLoanReqProcService")
	private RqLoanReqProcService rqLoanReqProcService;

	/**
	 * 보험계약대출신청 처리 화면
	 */
	@RequestMapping(value = "/rq/rqLoanReq/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("loanReqNo") String loanReqNo, ModelMap model) throws Exception {
		RqLoanReqVO vo = new RqLoanReqVO();
		vo.setLoanReqNo(loanReqNo);
		vo = rqLoanReqService.retrieveRqLoanReq(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RqLoanReqFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RqLoanReqFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rqLoanReqProcService.retrieveHistory(loanReqNo));
		return "rq/rqLoanReq/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rq/rqLoanReq/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("loanReqNo") String loanReqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(loanReqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RqLoanReqFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("loanReqNo", loanReqNo);
		return "redirect:/rq/rqLoanReq/proc.do";
	}

	private void apply(String loanReqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			rqLoanReqProcService.verify(loanReqNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			rqLoanReqProcService.receive(loanReqNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			rqLoanReqProcService.supplement(loanReqNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rqLoanReqProcService.complete(loanReqNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			rqLoanReqProcService.withdraw(loanReqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 보험계약대출신청 상태별 현황
	 */
	@RequestMapping(value = "/rq/rqLoanReq/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rqLoanReqProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RqLoanReqFlow.RULE.getStateNames());
		return "rq/rqLoanReq/summary";
	}
}
