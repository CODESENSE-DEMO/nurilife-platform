package kr.co.nurilife.sfa.ld.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdReferralFlow;
import kr.co.nurilife.sfa.ld.service.LdReferralProcService;
import kr.co.nurilife.sfa.ld.service.LdReferralService;
import kr.co.nurilife.sfa.ld.service.LdReferralVO;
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
 * @Class Name : LdReferralProcController.java
 * @Description : 소개 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     오지은         최초생성
 * @ 2021.11.05     권혁진         CSR-2021-0529 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.11     이정민         CSR-2023-0231 화면 항목 변경
 * @ 2024.07.16     장혜린         CSR-2024-0491 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdReferralProcController {

	@Resource(name = "ldReferralService")
	private LdReferralService ldReferralService;

	@Resource(name = "ldReferralProcService")
	private LdReferralProcService ldReferralProcService;

	/**
	 * 소개 처리 화면
	 */
	@RequestMapping(value = "/ld/ldReferral/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("referNo") String referNo, ModelMap model) throws Exception {
		LdReferralVO vo = new LdReferralVO();
		vo.setReferNo(referNo);
		vo = ldReferralService.retrieveLdReferral(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", LdReferralFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", LdReferralFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ldReferralProcService.retrieveHistory(referNo));
		return "ld/ldReferral/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ld/ldReferral/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("referNo") String referNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(referNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", LdReferralFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("referNo", referNo);
		return "redirect:/ld/ldReferral/proc.do";
	}

	private void apply(String referNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			ldReferralProcService.assign(referNo, user, reasonCn);
		} else if ("start".equals(action)) {
			ldReferralProcService.start(referNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			ldReferralProcService.hold(referNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			ldReferralProcService.complete(referNo, user, reasonCn);
		} else if ("close".equals(action)) {
			ldReferralProcService.close(referNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 소개 상태별 현황
	 */
	@RequestMapping(value = "/ld/ldReferral/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ldReferralProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", LdReferralFlow.RULE.getStateNames());
		return "ld/ldReferral/summary";
	}
}
