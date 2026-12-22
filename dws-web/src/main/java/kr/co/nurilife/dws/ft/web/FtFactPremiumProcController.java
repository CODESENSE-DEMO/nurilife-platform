package kr.co.nurilife.dws.ft.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactPremiumFlow;
import kr.co.nurilife.dws.ft.service.FtFactPremiumProcService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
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
 * @Class Name : FtFactPremiumProcController.java
 * @Description : 수입보험료팩트 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     정수진         최초생성
 * @ 2021.01.15     강민호         CSR-2021-0564 차세대 전환 대응
 * @ 2021.12.11     신미경         CSR-2021-0190 상품 개정 반영
 * @ 2022.04.18     임재현         CSR-2022-0806 권한 체크 추가
 * @ 2024.11.20     강민호         CSR-2024-0569 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactPremiumProcController {

	@Resource(name = "ftFactPremiumService")
	private FtFactPremiumService ftFactPremiumService;

	@Resource(name = "ftFactPremiumProcService")
	private FtFactPremiumProcService ftFactPremiumProcService;

	/**
	 * 수입보험료팩트 처리 화면
	 */
	@RequestMapping(value = "/ft/ftFactPremium/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("factPremNo") String factPremNo, ModelMap model) throws Exception {
		FtFactPremiumVO vo = new FtFactPremiumVO();
		vo.setFactPremNo(factPremNo);
		vo = ftFactPremiumService.retrieveFtFactPremium(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", FtFactPremiumFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", FtFactPremiumFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ftFactPremiumProcService.retrieveHistory(factPremNo));
		return "ft/ftFactPremium/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ft/ftFactPremium/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("factPremNo") String factPremNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(factPremNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", FtFactPremiumFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("factPremNo", factPremNo);
		return "redirect:/ft/ftFactPremium/proc.do";
	}

	private void apply(String factPremNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			ftFactPremiumProcService.extract(factPremNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			ftFactPremiumProcService.cleanse(factPremNo, user, reasonCn);
		} else if ("load".equals(action)) {
			ftFactPremiumProcService.load(factPremNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			ftFactPremiumProcService.verify(factPremNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			ftFactPremiumProcService.fail(factPremNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 수입보험료팩트 상태별 현황
	 */
	@RequestMapping(value = "/ft/ftFactPremium/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ftFactPremiumProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", FtFactPremiumFlow.RULE.getStateNames());
		return "ft/ftFactPremium/summary";
	}
}
