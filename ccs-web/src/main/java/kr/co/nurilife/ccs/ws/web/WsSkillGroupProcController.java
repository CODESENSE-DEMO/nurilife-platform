package kr.co.nurilife.ccs.ws.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupFlow;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupProcService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupVO;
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
 * @Class Name : WsSkillGroupProcController.java
 * @Description : 스킬그룹 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     권혁진         최초생성
 * @ 2023.04.25     장혜린         CSR-2023-0866 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsSkillGroupProcController {

	@Resource(name = "wsSkillGroupService")
	private WsSkillGroupService wsSkillGroupService;

	@Resource(name = "wsSkillGroupProcService")
	private WsSkillGroupProcService wsSkillGroupProcService;

	/**
	 * 스킬그룹 처리 화면
	 */
	@RequestMapping(value = "/ws/wsSkillGroup/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("skillNo") String skillNo, ModelMap model) throws Exception {
		WsSkillGroupVO vo = new WsSkillGroupVO();
		vo.setSkillNo(skillNo);
		vo = wsSkillGroupService.selectWsSkillGroup(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", WsSkillGroupFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", WsSkillGroupFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", wsSkillGroupProcService.retrieveHistory(skillNo));
		return "ws/wsSkillGroup/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ws/wsSkillGroup/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("skillNo") String skillNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(skillNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", WsSkillGroupFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("skillNo", skillNo);
		return "redirect:/ws/wsSkillGroup/proc.do";
	}

	private void apply(String skillNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			wsSkillGroupProcService.allocate(skillNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			wsSkillGroupProcService.begin(skillNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			wsSkillGroupProcService.transfer(skillNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			wsSkillGroupProcService.finish(skillNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			wsSkillGroupProcService.terminate(skillNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 스킬그룹 상태별 현황
	 */
	@RequestMapping(value = "/ws/wsSkillGroup/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", wsSkillGroupProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", WsSkillGroupFlow.RULE.getStateNames());
		return "ws/wsSkillGroup/summary";
	}
}
