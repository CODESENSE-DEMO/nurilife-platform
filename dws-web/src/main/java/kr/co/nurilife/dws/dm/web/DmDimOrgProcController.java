package kr.co.nurilife.dws.dm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimOrgFlow;
import kr.co.nurilife.dws.dm.service.DmDimOrgProcService;
import kr.co.nurilife.dws.dm.service.DmDimOrgService;
import kr.co.nurilife.dws.dm.service.DmDimOrgVO;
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
 * @Class Name : DmDimOrgProcController.java
 * @Description : 조직차원 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     윤태식         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimOrgProcController {

	@Resource(name = "dmDimOrgService")
	private DmDimOrgService dmDimOrgService;

	@Resource(name = "dmDimOrgProcService")
	private DmDimOrgProcService dmDimOrgProcService;

	/**
	 * 조직차원 처리 화면
	 */
	@RequestMapping(value = "/dm/dmDimOrg/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("orgKey") String orgKey, ModelMap model) throws Exception {
		DmDimOrgVO vo = new DmDimOrgVO();
		vo.setOrgKey(orgKey);
		vo = dmDimOrgService.retrieveDmDimOrg(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", DmDimOrgFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", DmDimOrgFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", dmDimOrgProcService.retrieveHistory(orgKey));
		return "dm/dmDimOrg/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/dm/dmDimOrg/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("orgKey") String orgKey, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(orgKey, action, reasonCn, user);
			redirect.addFlashAttribute("message", DmDimOrgFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("orgKey", orgKey);
		return "redirect:/dm/dmDimOrg/proc.do";
	}

	private void apply(String orgKey, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			dmDimOrgProcService.extract(orgKey, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			dmDimOrgProcService.cleanse(orgKey, user, reasonCn);
		} else if ("load".equals(action)) {
			dmDimOrgProcService.load(orgKey, user, reasonCn);
		} else if ("verify".equals(action)) {
			dmDimOrgProcService.verify(orgKey, user, reasonCn);
		} else if ("fail".equals(action)) {
			dmDimOrgProcService.fail(orgKey, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 조직차원 상태별 현황
	 */
	@RequestMapping(value = "/dm/dmDimOrg/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", dmDimOrgProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", DmDimOrgFlow.RULE.getStateNames());
		return "dm/dmDimOrg/summary";
	}
}
