package kr.co.nurilife.sfa.pf.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfClawbackFlow;
import kr.co.nurilife.sfa.pf.service.PfClawbackProcService;
import kr.co.nurilife.sfa.pf.service.PfClawbackService;
import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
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
 * @Class Name : PfClawbackProcController.java
 * @Description : 환수 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     황보람         최초생성
 * @ 2018.02.01     윤태식         CSR-2018-0900 페이징 오류 수정
 * @ 2018.04.22     한승우         CSR-2018-0458 금감원 지적사항 반영
 * @ 2023.06.03     장혜린         CSR-2023-0776 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfClawbackProcController {

	@Resource(name = "pfClawbackService")
	private PfClawbackService pfClawbackService;

	@Resource(name = "pfClawbackProcService")
	private PfClawbackProcService pfClawbackProcService;

	/**
	 * 환수 처리 화면
	 */
	@RequestMapping(value = "/pf/pfClawback/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("clawbackNo") String clawbackNo, ModelMap model) throws Exception {
		PfClawbackVO vo = new PfClawbackVO();
		vo.setClawbackNo(clawbackNo);
		vo = pfClawbackService.retrievePfClawback(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PfClawbackFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PfClawbackFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pfClawbackProcService.retrieveHistory(clawbackNo));
		return "pf/pfClawback/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/pf/pfClawback/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("clawbackNo") String clawbackNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(clawbackNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PfClawbackFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("clawbackNo", clawbackNo);
		return "redirect:/pf/pfClawback/proc.do";
	}

	private void apply(String clawbackNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			pfClawbackProcService.assign(clawbackNo, user, reasonCn);
		} else if ("start".equals(action)) {
			pfClawbackProcService.start(clawbackNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			pfClawbackProcService.hold(clawbackNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pfClawbackProcService.complete(clawbackNo, user, reasonCn);
		} else if ("close".equals(action)) {
			pfClawbackProcService.close(clawbackNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 환수 상태별 현황
	 */
	@RequestMapping(value = "/pf/pfClawback/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pfClawbackProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PfClawbackFlow.RULE.getStateNames());
		return "pf/pfClawback/summary";
	}
}
