package kr.co.nurilife.fis.gl.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlSlipFlow;
import kr.co.nurilife.fis.gl.service.GlSlipProcService;
import kr.co.nurilife.fis.gl.service.GlSlipService;
import kr.co.nurilife.fis.gl.service.GlSlipVO;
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
 * @Class Name : GlSlipProcController.java
 * @Description : 회계전표 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     권혁진         최초생성
 * @ 2016.03.02     서준호         CSR-2016-0596 불필요 로그 정리
 * @ 2020.03.02     임재현         CSR-2020-0741 검색조건 기본값 변경
 * @ 2024.09.17     최동욱         CSR-2024-0346 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlSlipProcController {

	@Resource(name = "glSlipService")
	private GlSlipService glSlipService;

	@Resource(name = "glSlipProcService")
	private GlSlipProcService glSlipProcService;

	/**
	 * 회계전표 처리 화면
	 */
	@RequestMapping(value = "/gl/glSlip/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("slipNo") String slipNo, ModelMap model) throws Exception {
		GlSlipVO vo = new GlSlipVO();
		vo.setSlipNo(slipNo);
		vo = glSlipService.selectGlSlip(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", GlSlipFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", GlSlipFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", glSlipProcService.retrieveHistory(slipNo));
		return "gl/glSlip/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/gl/glSlip/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("slipNo") String slipNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(slipNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", GlSlipFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("slipNo", slipNo);
		return "redirect:/gl/glSlip/proc.do";
	}

	private void apply(String slipNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			glSlipProcService.requestAprv(slipNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			glSlipProcService.approve(slipNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			glSlipProcService.reject(slipNo, user, reasonCn);
		} else if ("post".equals(action)) {
			glSlipProcService.post(slipNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			glSlipProcService.cancel(slipNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 회계전표 상태별 현황
	 */
	@RequestMapping(value = "/gl/glSlip/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", glSlipProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", GlSlipFlow.RULE.getStateNames());
		return "gl/glSlip/summary";
	}
}
