package kr.co.nurilife.sfa.pf.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfAwardFlow;
import kr.co.nurilife.sfa.pf.service.PfAwardProcService;
import kr.co.nurilife.sfa.pf.service.PfAwardService;
import kr.co.nurilife.sfa.pf.service.PfAwardVO;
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
 * @Class Name : PfAwardProcController.java
 * @Description : 시상 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfAwardProcController {

	@Resource(name = "pfAwardService")
	private PfAwardService pfAwardService;

	@Resource(name = "pfAwardProcService")
	private PfAwardProcService pfAwardProcService;

	/**
	 * 시상 처리 화면
	 */
	@RequestMapping(value = "/pf/pfAward/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("awardNo") String awardNo, ModelMap model) throws Exception {
		PfAwardVO vo = new PfAwardVO();
		vo.setAwardNo(awardNo);
		vo = pfAwardService.retrievePfAward(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PfAwardFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PfAwardFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pfAwardProcService.retrieveHistory(awardNo));
		return "pf/pfAward/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/pf/pfAward/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("awardNo") String awardNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(awardNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PfAwardFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("awardNo", awardNo);
		return "redirect:/pf/pfAward/proc.do";
	}

	private void apply(String awardNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			pfAwardProcService.assign(awardNo, user, reasonCn);
		} else if ("start".equals(action)) {
			pfAwardProcService.start(awardNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			pfAwardProcService.hold(awardNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pfAwardProcService.complete(awardNo, user, reasonCn);
		} else if ("close".equals(action)) {
			pfAwardProcService.close(awardNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 시상 상태별 현황
	 */
	@RequestMapping(value = "/pf/pfAward/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pfAwardProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PfAwardFlow.RULE.getStateNames());
		return "pf/pfAward/summary";
	}
}
