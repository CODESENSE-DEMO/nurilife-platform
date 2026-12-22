package kr.co.nurilife.cpt.py.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyAutoTransferFlow;
import kr.co.nurilife.cpt.py.service.PyAutoTransferProcService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferVO;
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
 * @Class Name : PyAutoTransferProcController.java
 * @Description : 자동이체신청 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     이정민         최초생성
 * @ 2023.01.12     이정민         CSR-2023-0717 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyAutoTransferProcController {

	@Resource(name = "pyAutoTransferService")
	private PyAutoTransferService pyAutoTransferService;

	@Resource(name = "pyAutoTransferProcService")
	private PyAutoTransferProcService pyAutoTransferProcService;

	/**
	 * 자동이체신청 처리 화면
	 */
	@RequestMapping(value = "/py/pyAutoTransfer/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("autoTransferNo") String autoTransferNo, ModelMap model) throws Exception {
		PyAutoTransferVO vo = new PyAutoTransferVO();
		vo.setAutoTransferNo(autoTransferNo);
		vo = pyAutoTransferService.retrievePyAutoTransfer(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PyAutoTransferFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PyAutoTransferFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pyAutoTransferProcService.retrieveHistory(autoTransferNo));
		return "py/pyAutoTransfer/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/py/pyAutoTransfer/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("autoTransferNo") String autoTransferNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(autoTransferNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PyAutoTransferFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("autoTransferNo", autoTransferNo);
		return "redirect:/py/pyAutoTransfer/proc.do";
	}

	private void apply(String autoTransferNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			pyAutoTransferProcService.verify(autoTransferNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			pyAutoTransferProcService.receive(autoTransferNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			pyAutoTransferProcService.supplement(autoTransferNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pyAutoTransferProcService.complete(autoTransferNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			pyAutoTransferProcService.withdraw(autoTransferNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 자동이체신청 상태별 현황
	 */
	@RequestMapping(value = "/py/pyAutoTransfer/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pyAutoTransferProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PyAutoTransferFlow.RULE.getStateNames());
		return "py/pyAutoTransfer/summary";
	}
}
