package kr.co.nurilife.ccs.sm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmDmFlow;
import kr.co.nurilife.ccs.sm.service.SmDmProcService;
import kr.co.nurilife.ccs.sm.service.SmDmService;
import kr.co.nurilife.ccs.sm.service.SmDmVO;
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
 * @Class Name : SmDmProcController.java
 * @Description : 우편발송 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     김성훈         최초생성
 * @ 2016.03.21     최동욱         CSR-2016-0058 개인정보 마스킹 적용
 * @ 2016.11.19     정수진         CSR-2016-0472 화면 항목 변경
 * @ 2017.01.16     한승우         CSR-2017-0699 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmDmProcController {

	@Resource(name = "smDmService")
	private SmDmService smDmService;

	@Resource(name = "smDmProcService")
	private SmDmProcService smDmProcService;

	/**
	 * 우편발송 처리 화면
	 */
	@RequestMapping(value = "/sm/smDm/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("dmNo") String dmNo, ModelMap model) throws Exception {
		SmDmVO vo = new SmDmVO();
		vo.setDmNo(dmNo);
		vo = smDmService.selectSmDm(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", SmDmFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", SmDmFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", smDmProcService.retrieveHistory(dmNo));
		return "sm/smDm/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/sm/smDm/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("dmNo") String dmNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(dmNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", SmDmFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("dmNo", dmNo);
		return "redirect:/sm/smDm/proc.do";
	}

	private void apply(String dmNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			smDmProcService.allocate(dmNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			smDmProcService.begin(dmNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			smDmProcService.transfer(dmNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			smDmProcService.finish(dmNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			smDmProcService.terminate(dmNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 우편발송 상태별 현황
	 */
	@RequestMapping(value = "/sm/smDm/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", smDmProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", SmDmFlow.RULE.getStateNames());
		return "sm/smDm/summary";
	}
}
