package kr.co.nurilife.cpt.rq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqFlow;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqProcService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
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
 * @Class Name : RqSurrenderReqProcController.java
 * @Description : 해약신청 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     윤태식         최초생성
 * @ 2020.06.12     권혁진         CSR-2020-0454 컬럼 추가에 따른 수정
 * @ 2020.08.03     조은비         CSR-2020-0747 신규 상품 대응
 * @ 2023.04.15     강민호         CSR-2023-0886 정렬순서 변경
 * @ 2024.04.01     박지영         CSR-2024-0106 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqSurrenderReqProcController {

	@Resource(name = "rqSurrenderReqService")
	private RqSurrenderReqService rqSurrenderReqService;

	@Resource(name = "rqSurrenderReqProcService")
	private RqSurrenderReqProcService rqSurrenderReqProcService;

	/**
	 * 해약신청 처리 화면
	 */
	@RequestMapping(value = "/rq/rqSurrenderReq/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("surrReqNo") String surrReqNo, ModelMap model) throws Exception {
		RqSurrenderReqVO vo = new RqSurrenderReqVO();
		vo.setSurrReqNo(surrReqNo);
		vo = rqSurrenderReqService.retrieveRqSurrenderReq(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RqSurrenderReqFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RqSurrenderReqFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rqSurrenderReqProcService.retrieveHistory(surrReqNo));
		return "rq/rqSurrenderReq/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rq/rqSurrenderReq/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("surrReqNo") String surrReqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(surrReqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RqSurrenderReqFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("surrReqNo", surrReqNo);
		return "redirect:/rq/rqSurrenderReq/proc.do";
	}

	private void apply(String surrReqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			rqSurrenderReqProcService.verify(surrReqNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			rqSurrenderReqProcService.receive(surrReqNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			rqSurrenderReqProcService.supplement(surrReqNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rqSurrenderReqProcService.complete(surrReqNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			rqSurrenderReqProcService.withdraw(surrReqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 해약신청 상태별 현황
	 */
	@RequestMapping(value = "/rq/rqSurrenderReq/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rqSurrenderReqProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RqSurrenderReqFlow.RULE.getStateNames());
		return "rq/rqSurrenderReq/summary";
	}
}
