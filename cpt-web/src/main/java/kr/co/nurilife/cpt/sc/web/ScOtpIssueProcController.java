package kr.co.nurilife.cpt.sc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueFlow;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueProcService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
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
 * @Class Name : ScOtpIssueProcController.java
 * @Description : 인증번호발급 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     김성훈         최초생성
 * @ 2020.12.19     권혁진         CSR-2020-0828 컬럼 추가에 따른 수정
 * @ 2022.06.22     강민호         CSR-2022-0158 검색조건 기본값 변경
 * @ 2023.03.13     임재현         CSR-2023-0601 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScOtpIssueProcController {

	@Resource(name = "scOtpIssueService")
	private ScOtpIssueService scOtpIssueService;

	@Resource(name = "scOtpIssueProcService")
	private ScOtpIssueProcService scOtpIssueProcService;

	/**
	 * 인증번호발급 처리 화면
	 */
	@RequestMapping(value = "/sc/scOtpIssue/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("otpNo") String otpNo, ModelMap model) throws Exception {
		ScOtpIssueVO vo = new ScOtpIssueVO();
		vo.setOtpNo(otpNo);
		vo = scOtpIssueService.retrieveScOtpIssue(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ScOtpIssueFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ScOtpIssueFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", scOtpIssueProcService.retrieveHistory(otpNo));
		return "sc/scOtpIssue/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/sc/scOtpIssue/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("otpNo") String otpNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(otpNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ScOtpIssueFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("otpNo", otpNo);
		return "redirect:/sc/scOtpIssue/proc.do";
	}

	private void apply(String otpNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			scOtpIssueProcService.verify(otpNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			scOtpIssueProcService.receive(otpNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			scOtpIssueProcService.supplement(otpNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			scOtpIssueProcService.complete(otpNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			scOtpIssueProcService.withdraw(otpNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 인증번호발급 상태별 현황
	 */
	@RequestMapping(value = "/sc/scOtpIssue/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", scOtpIssueProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ScOtpIssueFlow.RULE.getStateNames());
		return "sc/scOtpIssue/summary";
	}
}
