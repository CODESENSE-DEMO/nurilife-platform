package kr.co.nurilife.sfa.ld.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseFlow;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseProcService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseVO;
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
 * @Class Name : LdDbPurchaseProcController.java
 * @Description : DB구매 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     오지은         최초생성
 * @ 2017.07.05     강민호         CSR-2017-0502 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdDbPurchaseProcController {

	@Resource(name = "ldDbPurchaseService")
	private LdDbPurchaseService ldDbPurchaseService;

	@Resource(name = "ldDbPurchaseProcService")
	private LdDbPurchaseProcService ldDbPurchaseProcService;

	/**
	 * DB구매 처리 화면
	 */
	@RequestMapping(value = "/ld/ldDbPurchase/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("purchaseNo") String purchaseNo, ModelMap model) throws Exception {
		LdDbPurchaseVO vo = new LdDbPurchaseVO();
		vo.setPurchaseNo(purchaseNo);
		vo = ldDbPurchaseService.retrieveLdDbPurchase(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", LdDbPurchaseFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", LdDbPurchaseFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ldDbPurchaseProcService.retrieveHistory(purchaseNo));
		return "ld/ldDbPurchase/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ld/ldDbPurchase/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("purchaseNo") String purchaseNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(purchaseNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", LdDbPurchaseFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("purchaseNo", purchaseNo);
		return "redirect:/ld/ldDbPurchase/proc.do";
	}

	private void apply(String purchaseNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			ldDbPurchaseProcService.assign(purchaseNo, user, reasonCn);
		} else if ("start".equals(action)) {
			ldDbPurchaseProcService.start(purchaseNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			ldDbPurchaseProcService.hold(purchaseNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			ldDbPurchaseProcService.complete(purchaseNo, user, reasonCn);
		} else if ("close".equals(action)) {
			ldDbPurchaseProcService.close(purchaseNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * DB구매 상태별 현황
	 */
	@RequestMapping(value = "/ld/ldDbPurchase/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ldDbPurchaseProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", LdDbPurchaseFlow.RULE.getStateNames());
		return "ld/ldDbPurchase/summary";
	}
}
