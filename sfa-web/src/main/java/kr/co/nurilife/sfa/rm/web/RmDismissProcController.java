package kr.co.nurilife.sfa.rm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmDismissFlow;
import kr.co.nurilife.sfa.rm.service.RmDismissProcService;
import kr.co.nurilife.sfa.rm.service.RmDismissService;
import kr.co.nurilife.sfa.rm.service.RmDismissVO;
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
 * @Class Name : RmDismissProcController.java
 * @Description : 해촉 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     권혁진         최초생성
 * @ 2019.08.22     신미경         CSR-2019-0352 컬럼 추가에 따른 수정
 * @ 2021.04.24     정수진         CSR-2021-0490 상품 개정 반영
 * @ 2022.10.06     황보람         CSR-2022-0602 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmDismissProcController {

	@Resource(name = "rmDismissService")
	private RmDismissService rmDismissService;

	@Resource(name = "rmDismissProcService")
	private RmDismissProcService rmDismissProcService;

	/**
	 * 해촉 처리 화면
	 */
	@RequestMapping(value = "/rm/rmDismiss/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("dismissNo") String dismissNo, ModelMap model) throws Exception {
		RmDismissVO vo = new RmDismissVO();
		vo.setDismissNo(dismissNo);
		vo = rmDismissService.retrieveRmDismiss(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RmDismissFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RmDismissFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rmDismissProcService.retrieveHistory(dismissNo));
		return "rm/rmDismiss/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rm/rmDismiss/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("dismissNo") String dismissNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(dismissNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RmDismissFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("dismissNo", dismissNo);
		return "redirect:/rm/rmDismiss/proc.do";
	}

	private void apply(String dismissNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			rmDismissProcService.assign(dismissNo, user, reasonCn);
		} else if ("start".equals(action)) {
			rmDismissProcService.start(dismissNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			rmDismissProcService.hold(dismissNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rmDismissProcService.complete(dismissNo, user, reasonCn);
		} else if ("close".equals(action)) {
			rmDismissProcService.close(dismissNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 해촉 상태별 현황
	 */
	@RequestMapping(value = "/rm/rmDismiss/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rmDismissProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RmDismissFlow.RULE.getStateNames());
		return "rm/rmDismiss/summary";
	}
}
