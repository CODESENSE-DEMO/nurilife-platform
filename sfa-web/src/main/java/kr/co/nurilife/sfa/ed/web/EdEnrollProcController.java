package kr.co.nurilife.sfa.ed.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdEnrollFlow;
import kr.co.nurilife.sfa.ed.service.EdEnrollProcService;
import kr.co.nurilife.sfa.ed.service.EdEnrollService;
import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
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
 * @Class Name : EdEnrollProcController.java
 * @Description : 수강신청 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     서준호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdEnrollProcController {

	@Resource(name = "edEnrollService")
	private EdEnrollService edEnrollService;

	@Resource(name = "edEnrollProcService")
	private EdEnrollProcService edEnrollProcService;

	/**
	 * 수강신청 처리 화면
	 */
	@RequestMapping(value = "/ed/edEnroll/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("enrollNo") String enrollNo, ModelMap model) throws Exception {
		EdEnrollVO vo = new EdEnrollVO();
		vo.setEnrollNo(enrollNo);
		vo = edEnrollService.retrieveEdEnroll(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", EdEnrollFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", EdEnrollFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", edEnrollProcService.retrieveHistory(enrollNo));
		return "ed/edEnroll/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ed/edEnroll/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("enrollNo") String enrollNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(enrollNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", EdEnrollFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("enrollNo", enrollNo);
		return "redirect:/ed/edEnroll/proc.do";
	}

	private void apply(String enrollNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			edEnrollProcService.assign(enrollNo, user, reasonCn);
		} else if ("start".equals(action)) {
			edEnrollProcService.start(enrollNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			edEnrollProcService.hold(enrollNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			edEnrollProcService.complete(enrollNo, user, reasonCn);
		} else if ("close".equals(action)) {
			edEnrollProcService.close(enrollNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 수강신청 상태별 현황
	 */
	@RequestMapping(value = "/ed/edEnroll/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", edEnrollProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", EdEnrollFlow.RULE.getStateNames());
		return "ed/edEnroll/summary";
	}
}
