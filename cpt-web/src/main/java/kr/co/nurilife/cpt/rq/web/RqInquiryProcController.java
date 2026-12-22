package kr.co.nurilife.cpt.rq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqInquiryFlow;
import kr.co.nurilife.cpt.rq.service.RqInquiryProcService;
import kr.co.nurilife.cpt.rq.service.RqInquiryService;
import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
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
 * @Class Name : RqInquiryProcController.java
 * @Description : 온라인문의 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     권혁진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqInquiryProcController {

	@Resource(name = "rqInquiryService")
	private RqInquiryService rqInquiryService;

	@Resource(name = "rqInquiryProcService")
	private RqInquiryProcService rqInquiryProcService;

	/**
	 * 온라인문의 처리 화면
	 */
	@RequestMapping(value = "/rq/rqInquiry/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("inquiryNo") String inquiryNo, ModelMap model) throws Exception {
		RqInquiryVO vo = new RqInquiryVO();
		vo.setInquiryNo(inquiryNo);
		vo = rqInquiryService.retrieveRqInquiry(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RqInquiryFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RqInquiryFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rqInquiryProcService.retrieveHistory(inquiryNo));
		return "rq/rqInquiry/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rq/rqInquiry/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("inquiryNo") String inquiryNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(inquiryNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RqInquiryFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("inquiryNo", inquiryNo);
		return "redirect:/rq/rqInquiry/proc.do";
	}

	private void apply(String inquiryNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			rqInquiryProcService.verify(inquiryNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			rqInquiryProcService.receive(inquiryNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			rqInquiryProcService.supplement(inquiryNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rqInquiryProcService.complete(inquiryNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			rqInquiryProcService.withdraw(inquiryNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 온라인문의 상태별 현황
	 */
	@RequestMapping(value = "/rq/rqInquiry/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rqInquiryProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RqInquiryFlow.RULE.getStateNames());
		return "rq/rqInquiry/summary";
	}
}
