package kr.co.nurilife.sfa.pf.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfTargetFlow;
import kr.co.nurilife.sfa.pf.service.PfTargetProcService;
import kr.co.nurilife.sfa.pf.service.PfTargetService;
import kr.co.nurilife.sfa.pf.service.PfTargetVO;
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
 * @Class Name : PfTargetProcController.java
 * @Description : 영업목표 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfTargetProcController {

	@Resource(name = "pfTargetService")
	private PfTargetService pfTargetService;

	@Resource(name = "pfTargetProcService")
	private PfTargetProcService pfTargetProcService;

	/**
	 * 영업목표 처리 화면
	 */
	@RequestMapping(value = "/pf/pfTarget/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("targetNo") String targetNo, ModelMap model) throws Exception {
		PfTargetVO vo = new PfTargetVO();
		vo.setTargetNo(targetNo);
		vo = pfTargetService.retrievePfTarget(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PfTargetFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PfTargetFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pfTargetProcService.retrieveHistory(targetNo));
		return "pf/pfTarget/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/pf/pfTarget/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("targetNo") String targetNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(targetNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PfTargetFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("targetNo", targetNo);
		return "redirect:/pf/pfTarget/proc.do";
	}

	private void apply(String targetNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			pfTargetProcService.assign(targetNo, user, reasonCn);
		} else if ("start".equals(action)) {
			pfTargetProcService.start(targetNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			pfTargetProcService.hold(targetNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pfTargetProcService.complete(targetNo, user, reasonCn);
		} else if ("close".equals(action)) {
			pfTargetProcService.close(targetNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 영업목표 상태별 현황
	 */
	@RequestMapping(value = "/pf/pfTarget/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pfTargetProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PfTargetFlow.RULE.getStateNames());
		return "pf/pfTarget/summary";
	}
}
