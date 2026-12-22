package kr.co.nurilife.cpt.bd.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdBannerFlow;
import kr.co.nurilife.cpt.bd.service.BdBannerProcService;
import kr.co.nurilife.cpt.bd.service.BdBannerService;
import kr.co.nurilife.cpt.bd.service.BdBannerVO;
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
 * @Class Name : BdBannerProcController.java
 * @Description : 배너 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     강민호         최초생성
 * @ 2019.07.11     한승우         CSR-2019-0445 컬럼 추가에 따른 수정
 * @ 2021.09.24     이정민         CSR-2021-0707 컬럼 추가에 따른 수정
 * @ 2022.04.07     임재현         CSR-2022-0283 운영 오류 수정
 * @ 2024.11.28     신미경         CSR-2024-0726 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdBannerProcController {

	@Resource(name = "bdBannerService")
	private BdBannerService bdBannerService;

	@Resource(name = "bdBannerProcService")
	private BdBannerProcService bdBannerProcService;

	/**
	 * 배너 처리 화면
	 */
	@RequestMapping(value = "/bd/bdBanner/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("bannerNo") String bannerNo, ModelMap model) throws Exception {
		BdBannerVO vo = new BdBannerVO();
		vo.setBannerNo(bannerNo);
		vo = bdBannerService.retrieveBdBanner(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", BdBannerFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", BdBannerFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", bdBannerProcService.retrieveHistory(bannerNo));
		return "bd/bdBanner/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/bd/bdBanner/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("bannerNo") String bannerNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(bannerNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", BdBannerFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("bannerNo", bannerNo);
		return "redirect:/bd/bdBanner/proc.do";
	}

	private void apply(String bannerNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			bdBannerProcService.verify(bannerNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			bdBannerProcService.receive(bannerNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			bdBannerProcService.supplement(bannerNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			bdBannerProcService.complete(bannerNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			bdBannerProcService.withdraw(bannerNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 배너 상태별 현황
	 */
	@RequestMapping(value = "/bd/bdBanner/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", bdBannerProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", BdBannerFlow.RULE.getStateNames());
		return "bd/bdBanner/summary";
	}
}
