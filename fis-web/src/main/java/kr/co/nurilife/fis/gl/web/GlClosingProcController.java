package kr.co.nurilife.fis.gl.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlClosingFlow;
import kr.co.nurilife.fis.gl.service.GlClosingProcService;
import kr.co.nurilife.fis.gl.service.GlClosingService;
import kr.co.nurilife.fis.gl.service.GlClosingVO;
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
 * @Class Name : GlClosingProcController.java
 * @Description : 결산작업 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     조은비         최초생성
 * @ 2021.10.08     황보람         CSR-2021-0046 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlClosingProcController {

	@Resource(name = "glClosingService")
	private GlClosingService glClosingService;

	@Resource(name = "glClosingProcService")
	private GlClosingProcService glClosingProcService;

	/**
	 * 결산작업 처리 화면
	 */
	@RequestMapping(value = "/gl/glClosing/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("closingNo") String closingNo, ModelMap model) throws Exception {
		GlClosingVO vo = new GlClosingVO();
		vo.setClosingNo(closingNo);
		vo = glClosingService.selectGlClosing(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", GlClosingFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", GlClosingFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", glClosingProcService.retrieveHistory(closingNo));
		return "gl/glClosing/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/gl/glClosing/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("closingNo") String closingNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(closingNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", GlClosingFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("closingNo", closingNo);
		return "redirect:/gl/glClosing/proc.do";
	}

	private void apply(String closingNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			glClosingProcService.requestAprv(closingNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			glClosingProcService.approve(closingNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			glClosingProcService.reject(closingNo, user, reasonCn);
		} else if ("post".equals(action)) {
			glClosingProcService.post(closingNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			glClosingProcService.cancel(closingNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 결산작업 상태별 현황
	 */
	@RequestMapping(value = "/gl/glClosing/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", glClosingProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", GlClosingFlow.RULE.getStateNames());
		return "gl/glClosing/summary";
	}
}
