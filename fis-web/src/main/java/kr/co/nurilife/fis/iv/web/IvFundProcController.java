package kr.co.nurilife.fis.iv.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvFundFlow;
import kr.co.nurilife.fis.iv.service.IvFundProcService;
import kr.co.nurilife.fis.iv.service.IvFundService;
import kr.co.nurilife.fis.iv.service.IvFundVO;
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
 * @Class Name : IvFundProcController.java
 * @Description : 수익증권 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     이정민         최초생성
 * @ 2020.05.02     장혜린         CSR-2020-0026 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvFundProcController {

	@Resource(name = "ivFundService")
	private IvFundService ivFundService;

	@Resource(name = "ivFundProcService")
	private IvFundProcService ivFundProcService;

	/**
	 * 수익증권 처리 화면
	 */
	@RequestMapping(value = "/iv/ivFund/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("fundNo") String fundNo, ModelMap model) throws Exception {
		IvFundVO vo = new IvFundVO();
		vo.setFundNo(fundNo);
		vo = ivFundService.selectIvFund(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", IvFundFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", IvFundFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ivFundProcService.retrieveHistory(fundNo));
		return "iv/ivFund/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/iv/ivFund/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("fundNo") String fundNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(fundNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", IvFundFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("fundNo", fundNo);
		return "redirect:/iv/ivFund/proc.do";
	}

	private void apply(String fundNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			ivFundProcService.requestAprv(fundNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			ivFundProcService.approve(fundNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			ivFundProcService.reject(fundNo, user, reasonCn);
		} else if ("post".equals(action)) {
			ivFundProcService.post(fundNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			ivFundProcService.cancel(fundNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 수익증권 상태별 현황
	 */
	@RequestMapping(value = "/iv/ivFund/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ivFundProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", IvFundFlow.RULE.getStateNames());
		return "iv/ivFund/summary";
	}
}
