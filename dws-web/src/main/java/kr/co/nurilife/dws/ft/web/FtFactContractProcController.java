package kr.co.nurilife.dws.ft.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactContractFlow;
import kr.co.nurilife.dws.ft.service.FtFactContractProcService;
import kr.co.nurilife.dws.ft.service.FtFactContractService;
import kr.co.nurilife.dws.ft.service.FtFactContractVO;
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
 * @Class Name : FtFactContractProcController.java
 * @Description : 계약팩트 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     황보람         최초생성
 * @ 2019.06.23     조은비         CSR-2019-0748 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactContractProcController {

	@Resource(name = "ftFactContractService")
	private FtFactContractService ftFactContractService;

	@Resource(name = "ftFactContractProcService")
	private FtFactContractProcService ftFactContractProcService;

	/**
	 * 계약팩트 처리 화면
	 */
	@RequestMapping(value = "/ft/ftFactContract/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("factContNo") String factContNo, ModelMap model) throws Exception {
		FtFactContractVO vo = new FtFactContractVO();
		vo.setFactContNo(factContNo);
		vo = ftFactContractService.retrieveFtFactContract(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", FtFactContractFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", FtFactContractFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ftFactContractProcService.retrieveHistory(factContNo));
		return "ft/ftFactContract/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ft/ftFactContract/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("factContNo") String factContNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(factContNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", FtFactContractFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("factContNo", factContNo);
		return "redirect:/ft/ftFactContract/proc.do";
	}

	private void apply(String factContNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			ftFactContractProcService.extract(factContNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			ftFactContractProcService.cleanse(factContNo, user, reasonCn);
		} else if ("load".equals(action)) {
			ftFactContractProcService.load(factContNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			ftFactContractProcService.verify(factContNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			ftFactContractProcService.fail(factContNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 계약팩트 상태별 현황
	 */
	@RequestMapping(value = "/ft/ftFactContract/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ftFactContractProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", FtFactContractFlow.RULE.getStateNames());
		return "ft/ftFactContract/summary";
	}
}
