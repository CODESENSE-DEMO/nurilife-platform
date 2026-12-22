package kr.co.nurilife.cpt.rq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqClaimReqFlow;
import kr.co.nurilife.cpt.rq.service.RqClaimReqProcService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqVO;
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
 * @Class Name : RqClaimReqProcController.java
 * @Description : 보험금청구 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     오지은         최초생성
 * @ 2019.09.11     이정민         CSR-2019-0771 컬럼 추가에 따른 수정
 * @ 2020.03.10     신미경         CSR-2020-0229 화면 항목 변경
 * @ 2020.11.12     장혜린         CSR-2020-0692 정렬순서 변경
 * @ 2023.05.12     신미경         CSR-2023-0637 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqClaimReqProcController {

	@Resource(name = "rqClaimReqService")
	private RqClaimReqService rqClaimReqService;

	@Resource(name = "rqClaimReqProcService")
	private RqClaimReqProcService rqClaimReqProcService;

	/**
	 * 보험금청구 처리 화면
	 */
	@RequestMapping(value = "/rq/rqClaimReq/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("claimReqNo") String claimReqNo, ModelMap model) throws Exception {
		RqClaimReqVO vo = new RqClaimReqVO();
		vo.setClaimReqNo(claimReqNo);
		vo = rqClaimReqService.retrieveRqClaimReq(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RqClaimReqFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RqClaimReqFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rqClaimReqProcService.retrieveHistory(claimReqNo));
		return "rq/rqClaimReq/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rq/rqClaimReq/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("claimReqNo") String claimReqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(claimReqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RqClaimReqFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("claimReqNo", claimReqNo);
		return "redirect:/rq/rqClaimReq/proc.do";
	}

	private void apply(String claimReqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			rqClaimReqProcService.verify(claimReqNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			rqClaimReqProcService.receive(claimReqNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			rqClaimReqProcService.supplement(claimReqNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rqClaimReqProcService.complete(claimReqNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			rqClaimReqProcService.withdraw(claimReqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 보험금청구 상태별 현황
	 */
	@RequestMapping(value = "/rq/rqClaimReq/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rqClaimReqProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RqClaimReqFlow.RULE.getStateNames());
		return "rq/rqClaimReq/summary";
	}
}
