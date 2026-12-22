package kr.co.nurilife.sfa.cm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmPromotionFlow;
import kr.co.nurilife.sfa.cm.service.CmPromotionProcService;
import kr.co.nurilife.sfa.cm.service.CmPromotionService;
import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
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
 * @Class Name : CmPromotionProcController.java
 * @Description : 시책 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     강민호         최초생성
 * @ 2019.11.04     윤태식         CSR-2019-0690 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmPromotionProcController {

	@Resource(name = "cmPromotionService")
	private CmPromotionService cmPromotionService;

	@Resource(name = "cmPromotionProcService")
	private CmPromotionProcService cmPromotionProcService;

	/**
	 * 시책 처리 화면
	 */
	@RequestMapping(value = "/cm/cmPromotion/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("promoNo") String promoNo, ModelMap model) throws Exception {
		CmPromotionVO vo = new CmPromotionVO();
		vo.setPromoNo(promoNo);
		vo = cmPromotionService.retrieveCmPromotion(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CmPromotionFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CmPromotionFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", cmPromotionProcService.retrieveHistory(promoNo));
		return "cm/cmPromotion/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/cm/cmPromotion/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("promoNo") String promoNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(promoNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CmPromotionFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("promoNo", promoNo);
		return "redirect:/cm/cmPromotion/proc.do";
	}

	private void apply(String promoNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			cmPromotionProcService.assign(promoNo, user, reasonCn);
		} else if ("start".equals(action)) {
			cmPromotionProcService.start(promoNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			cmPromotionProcService.hold(promoNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			cmPromotionProcService.complete(promoNo, user, reasonCn);
		} else if ("close".equals(action)) {
			cmPromotionProcService.close(promoNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 시책 상태별 현황
	 */
	@RequestMapping(value = "/cm/cmPromotion/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", cmPromotionProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CmPromotionFlow.RULE.getStateNames());
		return "cm/cmPromotion/summary";
	}
}
