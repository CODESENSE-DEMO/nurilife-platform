package kr.co.nurilife.ccs.sm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmTemplateFlow;
import kr.co.nurilife.ccs.sm.service.SmTemplateProcService;
import kr.co.nurilife.ccs.sm.service.SmTemplateService;
import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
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
 * @Class Name : SmTemplateProcController.java
 * @Description : 메시지템플릿 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     이정민         최초생성
 * @ 2017.08.06     조은비         CSR-2017-0510 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmTemplateProcController {

	@Resource(name = "smTemplateService")
	private SmTemplateService smTemplateService;

	@Resource(name = "smTemplateProcService")
	private SmTemplateProcService smTemplateProcService;

	/**
	 * 메시지템플릿 처리 화면
	 */
	@RequestMapping(value = "/sm/smTemplate/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("templateNo") String templateNo, ModelMap model) throws Exception {
		SmTemplateVO vo = new SmTemplateVO();
		vo.setTemplateNo(templateNo);
		vo = smTemplateService.selectSmTemplate(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", SmTemplateFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", SmTemplateFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", smTemplateProcService.retrieveHistory(templateNo));
		return "sm/smTemplate/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/sm/smTemplate/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("templateNo") String templateNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(templateNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", SmTemplateFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("templateNo", templateNo);
		return "redirect:/sm/smTemplate/proc.do";
	}

	private void apply(String templateNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			smTemplateProcService.allocate(templateNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			smTemplateProcService.begin(templateNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			smTemplateProcService.transfer(templateNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			smTemplateProcService.finish(templateNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			smTemplateProcService.terminate(templateNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 메시지템플릿 상태별 현황
	 */
	@RequestMapping(value = "/sm/smTemplate/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", smTemplateProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", SmTemplateFlow.RULE.getStateNames());
		return "sm/smTemplate/summary";
	}
}
