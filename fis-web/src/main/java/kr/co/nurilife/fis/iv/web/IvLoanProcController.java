package kr.co.nurilife.fis.iv.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvLoanFlow;
import kr.co.nurilife.fis.iv.service.IvLoanProcService;
import kr.co.nurilife.fis.iv.service.IvLoanService;
import kr.co.nurilife.fis.iv.service.IvLoanVO;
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
 * @Class Name : IvLoanProcController.java
 * @Description : 대출자산 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvLoanProcController {

	@Resource(name = "ivLoanService")
	private IvLoanService ivLoanService;

	@Resource(name = "ivLoanProcService")
	private IvLoanProcService ivLoanProcService;

	/**
	 * 대출자산 처리 화면
	 */
	@RequestMapping(value = "/iv/ivLoan/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("loanNo") String loanNo, ModelMap model) throws Exception {
		IvLoanVO vo = new IvLoanVO();
		vo.setLoanNo(loanNo);
		vo = ivLoanService.selectIvLoan(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", IvLoanFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", IvLoanFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ivLoanProcService.retrieveHistory(loanNo));
		return "iv/ivLoan/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/iv/ivLoan/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("loanNo") String loanNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(loanNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", IvLoanFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("loanNo", loanNo);
		return "redirect:/iv/ivLoan/proc.do";
	}

	private void apply(String loanNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			ivLoanProcService.requestAprv(loanNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			ivLoanProcService.approve(loanNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			ivLoanProcService.reject(loanNo, user, reasonCn);
		} else if ("post".equals(action)) {
			ivLoanProcService.post(loanNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			ivLoanProcService.cancel(loanNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 대출자산 상태별 현황
	 */
	@RequestMapping(value = "/iv/ivLoan/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ivLoanProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", IvLoanFlow.RULE.getStateNames());
		return "iv/ivLoan/summary";
	}
}
