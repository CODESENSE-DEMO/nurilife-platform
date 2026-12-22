package kr.co.nurilife.ccs.ct.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtScriptFlow;
import kr.co.nurilife.ccs.ct.service.CtScriptProcService;
import kr.co.nurilife.ccs.ct.service.CtScriptService;
import kr.co.nurilife.ccs.ct.service.CtScriptVO;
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
 * @Class Name : CtScriptProcController.java
 * @Description : 상담스크립트 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     윤태식         최초생성
 * @ 2014.01.17     한승우         CSR-2014-0422 화면 항목 변경
 * @ 2015.08.23     서준호         CSR-2015-0338 차세대 전환 대응
 * @ 2018.03.24     권혁진         CSR-2018-0772 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtScriptProcController {

	@Resource(name = "ctScriptService")
	private CtScriptService ctScriptService;

	@Resource(name = "ctScriptProcService")
	private CtScriptProcService ctScriptProcService;

	/**
	 * 상담스크립트 처리 화면
	 */
	@RequestMapping(value = "/ct/ctScript/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("scriptNo") String scriptNo, ModelMap model) throws Exception {
		CtScriptVO vo = new CtScriptVO();
		vo.setScriptNo(scriptNo);
		vo = ctScriptService.selectCtScript(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CtScriptFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CtScriptFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ctScriptProcService.retrieveHistory(scriptNo));
		return "ct/ctScript/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ct/ctScript/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("scriptNo") String scriptNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(scriptNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CtScriptFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("scriptNo", scriptNo);
		return "redirect:/ct/ctScript/proc.do";
	}

	private void apply(String scriptNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			ctScriptProcService.allocate(scriptNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			ctScriptProcService.begin(scriptNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			ctScriptProcService.transfer(scriptNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			ctScriptProcService.finish(scriptNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			ctScriptProcService.terminate(scriptNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 상담스크립트 상태별 현황
	 */
	@RequestMapping(value = "/ct/ctScript/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ctScriptProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CtScriptFlow.RULE.getStateNames());
		return "ct/ctScript/summary";
	}
}
