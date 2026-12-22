package kr.co.nurilife.dws.gv.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvAccessGrantFlow;
import kr.co.nurilife.dws.gv.service.GvAccessGrantProcService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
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
 * @Class Name : GvAccessGrantProcController.java
 * @Description : 데이터권한 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvAccessGrantProcController {

	@Resource(name = "gvAccessGrantService")
	private GvAccessGrantService gvAccessGrantService;

	@Resource(name = "gvAccessGrantProcService")
	private GvAccessGrantProcService gvAccessGrantProcService;

	/**
	 * 데이터권한 처리 화면
	 */
	@RequestMapping(value = "/gv/gvAccessGrant/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("grantNo") String grantNo, ModelMap model) throws Exception {
		GvAccessGrantVO vo = new GvAccessGrantVO();
		vo.setGrantNo(grantNo);
		vo = gvAccessGrantService.retrieveGvAccessGrant(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", GvAccessGrantFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", GvAccessGrantFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", gvAccessGrantProcService.retrieveHistory(grantNo));
		return "gv/gvAccessGrant/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/gv/gvAccessGrant/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("grantNo") String grantNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(grantNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", GvAccessGrantFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("grantNo", grantNo);
		return "redirect:/gv/gvAccessGrant/proc.do";
	}

	private void apply(String grantNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			gvAccessGrantProcService.extract(grantNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			gvAccessGrantProcService.cleanse(grantNo, user, reasonCn);
		} else if ("load".equals(action)) {
			gvAccessGrantProcService.load(grantNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			gvAccessGrantProcService.verify(grantNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			gvAccessGrantProcService.fail(grantNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 데이터권한 상태별 현황
	 */
	@RequestMapping(value = "/gv/gvAccessGrant/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", gvAccessGrantProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", GvAccessGrantFlow.RULE.getStateNames());
		return "gv/gvAccessGrant/summary";
	}
}
