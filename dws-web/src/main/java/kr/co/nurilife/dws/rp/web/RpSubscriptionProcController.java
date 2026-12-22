package kr.co.nurilife.dws.rp.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpSubscriptionFlow;
import kr.co.nurilife.dws.rp.service.RpSubscriptionProcService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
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
 * @Class Name : RpSubscriptionProcController.java
 * @Description : 보고서구독 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     신미경         최초생성
 * @ 2019.12.03     오지은         CSR-2019-0059 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpSubscriptionProcController {

	@Resource(name = "rpSubscriptionService")
	private RpSubscriptionService rpSubscriptionService;

	@Resource(name = "rpSubscriptionProcService")
	private RpSubscriptionProcService rpSubscriptionProcService;

	/**
	 * 보고서구독 처리 화면
	 */
	@RequestMapping(value = "/rp/rpSubscription/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("subscNo") String subscNo, ModelMap model) throws Exception {
		RpSubscriptionVO vo = new RpSubscriptionVO();
		vo.setSubscNo(subscNo);
		vo = rpSubscriptionService.retrieveRpSubscription(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RpSubscriptionFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RpSubscriptionFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rpSubscriptionProcService.retrieveHistory(subscNo));
		return "rp/rpSubscription/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rp/rpSubscription/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("subscNo") String subscNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(subscNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RpSubscriptionFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("subscNo", subscNo);
		return "redirect:/rp/rpSubscription/proc.do";
	}

	private void apply(String subscNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			rpSubscriptionProcService.extract(subscNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			rpSubscriptionProcService.cleanse(subscNo, user, reasonCn);
		} else if ("load".equals(action)) {
			rpSubscriptionProcService.load(subscNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			rpSubscriptionProcService.verify(subscNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			rpSubscriptionProcService.fail(subscNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 보고서구독 상태별 현황
	 */
	@RequestMapping(value = "/rp/rpSubscription/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rpSubscriptionProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RpSubscriptionFlow.RULE.getStateNames());
		return "rp/rpSubscription/summary";
	}
}
