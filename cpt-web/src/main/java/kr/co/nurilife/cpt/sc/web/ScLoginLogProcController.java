package kr.co.nurilife.cpt.sc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScLoginLogFlow;
import kr.co.nurilife.cpt.sc.service.ScLoginLogProcService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogVO;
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
 * @Class Name : ScLoginLogProcController.java
 * @Description : 로그인기록 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     강민호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScLoginLogProcController {

	@Resource(name = "scLoginLogService")
	private ScLoginLogService scLoginLogService;

	@Resource(name = "scLoginLogProcService")
	private ScLoginLogProcService scLoginLogProcService;

	/**
	 * 로그인기록 처리 화면
	 */
	@RequestMapping(value = "/sc/scLoginLog/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("loginLogNo") String loginLogNo, ModelMap model) throws Exception {
		ScLoginLogVO vo = new ScLoginLogVO();
		vo.setLoginLogNo(loginLogNo);
		vo = scLoginLogService.retrieveScLoginLog(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ScLoginLogFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ScLoginLogFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", scLoginLogProcService.retrieveHistory(loginLogNo));
		return "sc/scLoginLog/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/sc/scLoginLog/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("loginLogNo") String loginLogNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(loginLogNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ScLoginLogFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("loginLogNo", loginLogNo);
		return "redirect:/sc/scLoginLog/proc.do";
	}

	private void apply(String loginLogNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			scLoginLogProcService.verify(loginLogNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			scLoginLogProcService.receive(loginLogNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			scLoginLogProcService.supplement(loginLogNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			scLoginLogProcService.complete(loginLogNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			scLoginLogProcService.withdraw(loginLogNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 로그인기록 상태별 현황
	 */
	@RequestMapping(value = "/sc/scLoginLog/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", scLoginLogProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ScLoginLogFlow.RULE.getStateNames());
		return "sc/scLoginLog/summary";
	}
}
