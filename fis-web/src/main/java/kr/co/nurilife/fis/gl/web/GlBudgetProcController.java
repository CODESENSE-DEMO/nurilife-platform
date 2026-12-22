package kr.co.nurilife.fis.gl.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlBudgetFlow;
import kr.co.nurilife.fis.gl.service.GlBudgetProcService;
import kr.co.nurilife.fis.gl.service.GlBudgetService;
import kr.co.nurilife.fis.gl.service.GlBudgetVO;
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
 * @Class Name : GlBudgetProcController.java
 * @Description : 예산 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     이정민         최초생성
 * @ 2018.03.09     최동욱         CSR-2018-0423 예외처리 보완
 * @ 2024.02.16     이정민         CSR-2024-0002 성능 개선(인덱스 힌트 추가)
 * @ 2024.02.25     김성훈         CSR-2024-0367 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlBudgetProcController {

	@Resource(name = "glBudgetService")
	private GlBudgetService glBudgetService;

	@Resource(name = "glBudgetProcService")
	private GlBudgetProcService glBudgetProcService;

	/**
	 * 예산 처리 화면
	 */
	@RequestMapping(value = "/gl/glBudget/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("budgetNo") String budgetNo, ModelMap model) throws Exception {
		GlBudgetVO vo = new GlBudgetVO();
		vo.setBudgetNo(budgetNo);
		vo = glBudgetService.selectGlBudget(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", GlBudgetFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", GlBudgetFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", glBudgetProcService.retrieveHistory(budgetNo));
		return "gl/glBudget/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/gl/glBudget/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("budgetNo") String budgetNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(budgetNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", GlBudgetFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("budgetNo", budgetNo);
		return "redirect:/gl/glBudget/proc.do";
	}

	private void apply(String budgetNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			glBudgetProcService.requestAprv(budgetNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			glBudgetProcService.approve(budgetNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			glBudgetProcService.reject(budgetNo, user, reasonCn);
		} else if ("post".equals(action)) {
			glBudgetProcService.post(budgetNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			glBudgetProcService.cancel(budgetNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 예산 상태별 현황
	 */
	@RequestMapping(value = "/gl/glBudget/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", glBudgetProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", GlBudgetFlow.RULE.getStateNames());
		return "gl/glBudget/summary";
	}
}
