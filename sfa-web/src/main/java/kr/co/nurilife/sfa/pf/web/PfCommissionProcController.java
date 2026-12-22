package kr.co.nurilife.sfa.pf.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfCommissionFlow;
import kr.co.nurilife.sfa.pf.service.PfCommissionProcService;
import kr.co.nurilife.sfa.pf.service.PfCommissionService;
import kr.co.nurilife.sfa.pf.service.PfCommissionVO;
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
 * @Class Name : PfCommissionProcController.java
 * @Description : 모집수수료 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfCommissionProcController {

	@Resource(name = "pfCommissionService")
	private PfCommissionService pfCommissionService;

	@Resource(name = "pfCommissionProcService")
	private PfCommissionProcService pfCommissionProcService;

	/**
	 * 모집수수료 처리 화면
	 */
	@RequestMapping(value = "/pf/pfCommission/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("commNo") String commNo, ModelMap model) throws Exception {
		PfCommissionVO vo = new PfCommissionVO();
		vo.setCommNo(commNo);
		vo = pfCommissionService.retrievePfCommission(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PfCommissionFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PfCommissionFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pfCommissionProcService.retrieveHistory(commNo));
		return "pf/pfCommission/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/pf/pfCommission/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("commNo") String commNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(commNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PfCommissionFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("commNo", commNo);
		return "redirect:/pf/pfCommission/proc.do";
	}

	private void apply(String commNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			pfCommissionProcService.assign(commNo, user, reasonCn);
		} else if ("start".equals(action)) {
			pfCommissionProcService.start(commNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			pfCommissionProcService.hold(commNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pfCommissionProcService.complete(commNo, user, reasonCn);
		} else if ("close".equals(action)) {
			pfCommissionProcService.close(commNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 모집수수료 상태별 현황
	 */
	@RequestMapping(value = "/pf/pfCommission/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pfCommissionProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PfCommissionFlow.RULE.getStateNames());
		return "pf/pfCommission/summary";
	}
}
