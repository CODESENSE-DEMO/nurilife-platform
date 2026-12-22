package kr.co.nurilife.fis.rs.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsDacFlow;
import kr.co.nurilife.fis.rs.service.RsDacProcService;
import kr.co.nurilife.fis.rs.service.RsDacService;
import kr.co.nurilife.fis.rs.service.RsDacVO;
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
 * @Class Name : RsDacProcController.java
 * @Description : 이연신계약비 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     황보람         최초생성
 * @ 2017.02.14     오지은         CSR-2017-0575 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsDacProcController {

	@Resource(name = "rsDacService")
	private RsDacService rsDacService;

	@Resource(name = "rsDacProcService")
	private RsDacProcService rsDacProcService;

	/**
	 * 이연신계약비 처리 화면
	 */
	@RequestMapping(value = "/rs/rsDac/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("dacNo") String dacNo, ModelMap model) throws Exception {
		RsDacVO vo = new RsDacVO();
		vo.setDacNo(dacNo);
		vo = rsDacService.selectRsDac(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RsDacFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RsDacFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rsDacProcService.retrieveHistory(dacNo));
		return "rs/rsDac/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rs/rsDac/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("dacNo") String dacNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(dacNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RsDacFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("dacNo", dacNo);
		return "redirect:/rs/rsDac/proc.do";
	}

	private void apply(String dacNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			rsDacProcService.requestAprv(dacNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			rsDacProcService.approve(dacNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			rsDacProcService.reject(dacNo, user, reasonCn);
		} else if ("post".equals(action)) {
			rsDacProcService.post(dacNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			rsDacProcService.cancel(dacNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 이연신계약비 상태별 현황
	 */
	@RequestMapping(value = "/rs/rsDac/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rsDacProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RsDacFlow.RULE.getStateNames());
		return "rs/rsDac/summary";
	}
}
