package kr.co.nurilife.fis.ar.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArReceivableFlow;
import kr.co.nurilife.fis.ar.service.ArReceivableProcService;
import kr.co.nurilife.fis.ar.service.ArReceivableService;
import kr.co.nurilife.fis.ar.service.ArReceivableVO;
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
 * @Class Name : ArReceivableProcController.java
 * @Description : 미수채권 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     박지영         최초생성
 * @ 2024.04.10     이정민         CSR-2024-0623 컬럼 추가에 따른 수정
 * @ 2024.06.07     권혁진         CSR-2024-0269 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArReceivableProcController {

	@Resource(name = "arReceivableService")
	private ArReceivableService arReceivableService;

	@Resource(name = "arReceivableProcService")
	private ArReceivableProcService arReceivableProcService;

	/**
	 * 미수채권 처리 화면
	 */
	@RequestMapping(value = "/ar/arReceivable/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("recvNo") String recvNo, ModelMap model) throws Exception {
		ArReceivableVO vo = new ArReceivableVO();
		vo.setRecvNo(recvNo);
		vo = arReceivableService.selectArReceivable(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ArReceivableFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ArReceivableFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", arReceivableProcService.retrieveHistory(recvNo));
		return "ar/arReceivable/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ar/arReceivable/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("recvNo") String recvNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(recvNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ArReceivableFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("recvNo", recvNo);
		return "redirect:/ar/arReceivable/proc.do";
	}

	private void apply(String recvNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			arReceivableProcService.requestAprv(recvNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			arReceivableProcService.approve(recvNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			arReceivableProcService.reject(recvNo, user, reasonCn);
		} else if ("post".equals(action)) {
			arReceivableProcService.post(recvNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			arReceivableProcService.cancel(recvNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 미수채권 상태별 현황
	 */
	@RequestMapping(value = "/ar/arReceivable/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", arReceivableProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ArReceivableFlow.RULE.getStateNames());
		return "ar/arReceivable/summary";
	}
}
