package kr.co.nurilife.fis.gl.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlAccountFlow;
import kr.co.nurilife.fis.gl.service.GlAccountProcService;
import kr.co.nurilife.fis.gl.service.GlAccountService;
import kr.co.nurilife.fis.gl.service.GlAccountVO;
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
 * @Class Name : GlAccountProcController.java
 * @Description : 계정과목 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     오지은         최초생성
 * @ 2013.10.21     서준호         CSR-2013-0715 검색조건 기본값 변경
 * @ 2019.09.11     강민호         CSR-2019-0371 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlAccountProcController {

	@Resource(name = "glAccountService")
	private GlAccountService glAccountService;

	@Resource(name = "glAccountProcService")
	private GlAccountProcService glAccountProcService;

	/**
	 * 계정과목 처리 화면
	 */
	@RequestMapping(value = "/gl/glAccount/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("acctCd") String acctCd, ModelMap model) throws Exception {
		GlAccountVO vo = new GlAccountVO();
		vo.setAcctCd(acctCd);
		vo = glAccountService.selectGlAccount(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", GlAccountFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", GlAccountFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", glAccountProcService.retrieveHistory(acctCd));
		return "gl/glAccount/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/gl/glAccount/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("acctCd") String acctCd, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(acctCd, action, reasonCn, user);
			redirect.addFlashAttribute("message", GlAccountFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("acctCd", acctCd);
		return "redirect:/gl/glAccount/proc.do";
	}

	private void apply(String acctCd, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			glAccountProcService.requestAprv(acctCd, user, reasonCn);
		} else if ("approve".equals(action)) {
			glAccountProcService.approve(acctCd, user, reasonCn);
		} else if ("reject".equals(action)) {
			glAccountProcService.reject(acctCd, user, reasonCn);
		} else if ("post".equals(action)) {
			glAccountProcService.post(acctCd, user, reasonCn);
		} else if ("cancel".equals(action)) {
			glAccountProcService.cancel(acctCd, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 계정과목 상태별 현황
	 */
	@RequestMapping(value = "/gl/glAccount/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", glAccountProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", GlAccountFlow.RULE.getStateNames());
		return "gl/glAccount/summary";
	}
}
