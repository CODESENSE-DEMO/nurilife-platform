package kr.co.nurilife.ccs.ct.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtConsultFlow;
import kr.co.nurilife.ccs.ct.service.CtConsultProcService;
import kr.co.nurilife.ccs.ct.service.CtConsultService;
import kr.co.nurilife.ccs.ct.service.CtConsultVO;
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
 * @Class Name : CtConsultProcController.java
 * @Description : 상담이력 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     한승우         최초생성
 * @ 2014.01.21     서준호         CSR-2014-0271 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtConsultProcController {

	@Resource(name = "ctConsultService")
	private CtConsultService ctConsultService;

	@Resource(name = "ctConsultProcService")
	private CtConsultProcService ctConsultProcService;

	/**
	 * 상담이력 처리 화면
	 */
	@RequestMapping(value = "/ct/ctConsult/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("consultNo") String consultNo, ModelMap model) throws Exception {
		CtConsultVO vo = new CtConsultVO();
		vo.setConsultNo(consultNo);
		vo = ctConsultService.selectCtConsult(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CtConsultFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CtConsultFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ctConsultProcService.retrieveHistory(consultNo));
		return "ct/ctConsult/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ct/ctConsult/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("consultNo") String consultNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(consultNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CtConsultFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("consultNo", consultNo);
		return "redirect:/ct/ctConsult/proc.do";
	}

	private void apply(String consultNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			ctConsultProcService.allocate(consultNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			ctConsultProcService.begin(consultNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			ctConsultProcService.transfer(consultNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			ctConsultProcService.finish(consultNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			ctConsultProcService.terminate(consultNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 상담이력 상태별 현황
	 */
	@RequestMapping(value = "/ct/ctConsult/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ctConsultProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CtConsultFlow.RULE.getStateNames());
		return "ct/ctConsult/summary";
	}
}
