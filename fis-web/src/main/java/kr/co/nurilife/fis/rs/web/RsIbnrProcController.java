package kr.co.nurilife.fis.rs.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsIbnrFlow;
import kr.co.nurilife.fis.rs.service.RsIbnrProcService;
import kr.co.nurilife.fis.rs.service.RsIbnrService;
import kr.co.nurilife.fis.rs.service.RsIbnrVO;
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
 * @Class Name : RsIbnrProcController.java
 * @Description : 미보고발생손해액 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     정수진         최초생성
 * @ 2019.07.19     강민호         CSR-2019-0687 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsIbnrProcController {

	@Resource(name = "rsIbnrService")
	private RsIbnrService rsIbnrService;

	@Resource(name = "rsIbnrProcService")
	private RsIbnrProcService rsIbnrProcService;

	/**
	 * 미보고발생손해액 처리 화면
	 */
	@RequestMapping(value = "/rs/rsIbnr/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("ibnrNo") String ibnrNo, ModelMap model) throws Exception {
		RsIbnrVO vo = new RsIbnrVO();
		vo.setIbnrNo(ibnrNo);
		vo = rsIbnrService.selectRsIbnr(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RsIbnrFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RsIbnrFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rsIbnrProcService.retrieveHistory(ibnrNo));
		return "rs/rsIbnr/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rs/rsIbnr/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("ibnrNo") String ibnrNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(ibnrNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RsIbnrFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("ibnrNo", ibnrNo);
		return "redirect:/rs/rsIbnr/proc.do";
	}

	private void apply(String ibnrNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			rsIbnrProcService.requestAprv(ibnrNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			rsIbnrProcService.approve(ibnrNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			rsIbnrProcService.reject(ibnrNo, user, reasonCn);
		} else if ("post".equals(action)) {
			rsIbnrProcService.post(ibnrNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			rsIbnrProcService.cancel(ibnrNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 미보고발생손해액 상태별 현황
	 */
	@RequestMapping(value = "/rs/rsIbnr/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rsIbnrProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RsIbnrFlow.RULE.getStateNames());
		return "rs/rsIbnr/summary";
	}
}
