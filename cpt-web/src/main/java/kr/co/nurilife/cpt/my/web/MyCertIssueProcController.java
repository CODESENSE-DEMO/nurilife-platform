package kr.co.nurilife.cpt.my.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyCertIssueFlow;
import kr.co.nurilife.cpt.my.service.MyCertIssueProcService;
import kr.co.nurilife.cpt.my.service.MyCertIssueService;
import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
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
 * @Class Name : MyCertIssueProcController.java
 * @Description : 증명서발급 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     윤태식         최초생성
 * @ 2021.02.21     신미경         CSR-2021-0447 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyCertIssueProcController {

	@Resource(name = "myCertIssueService")
	private MyCertIssueService myCertIssueService;

	@Resource(name = "myCertIssueProcService")
	private MyCertIssueProcService myCertIssueProcService;

	/**
	 * 증명서발급 처리 화면
	 */
	@RequestMapping(value = "/my/myCertIssue/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("certNo") String certNo, ModelMap model) throws Exception {
		MyCertIssueVO vo = new MyCertIssueVO();
		vo.setCertNo(certNo);
		vo = myCertIssueService.retrieveMyCertIssue(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", MyCertIssueFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", MyCertIssueFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", myCertIssueProcService.retrieveHistory(certNo));
		return "my/myCertIssue/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/my/myCertIssue/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("certNo") String certNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(certNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", MyCertIssueFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("certNo", certNo);
		return "redirect:/my/myCertIssue/proc.do";
	}

	private void apply(String certNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			myCertIssueProcService.verify(certNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			myCertIssueProcService.receive(certNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			myCertIssueProcService.supplement(certNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			myCertIssueProcService.complete(certNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			myCertIssueProcService.withdraw(certNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 증명서발급 상태별 현황
	 */
	@RequestMapping(value = "/my/myCertIssue/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", myCertIssueProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", MyCertIssueFlow.RULE.getStateNames());
		return "my/myCertIssue/summary";
	}
}
