package kr.co.nurilife.cpt.rq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqReservationFlow;
import kr.co.nurilife.cpt.rq.service.RqReservationProcService;
import kr.co.nurilife.cpt.rq.service.RqReservationService;
import kr.co.nurilife.cpt.rq.service.RqReservationVO;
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
 * @Class Name : RqReservationProcController.java
 * @Description : 상담예약 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     김성훈         최초생성
 * @ 2024.09.24     권혁진         CSR-2024-0500 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqReservationProcController {

	@Resource(name = "rqReservationService")
	private RqReservationService rqReservationService;

	@Resource(name = "rqReservationProcService")
	private RqReservationProcService rqReservationProcService;

	/**
	 * 상담예약 처리 화면
	 */
	@RequestMapping(value = "/rq/rqReservation/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("reserveNo") String reserveNo, ModelMap model) throws Exception {
		RqReservationVO vo = new RqReservationVO();
		vo.setReserveNo(reserveNo);
		vo = rqReservationService.retrieveRqReservation(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RqReservationFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RqReservationFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rqReservationProcService.retrieveHistory(reserveNo));
		return "rq/rqReservation/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rq/rqReservation/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("reserveNo") String reserveNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(reserveNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RqReservationFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("reserveNo", reserveNo);
		return "redirect:/rq/rqReservation/proc.do";
	}

	private void apply(String reserveNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			rqReservationProcService.verify(reserveNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			rqReservationProcService.receive(reserveNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			rqReservationProcService.supplement(reserveNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rqReservationProcService.complete(reserveNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			rqReservationProcService.withdraw(reserveNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 상담예약 상태별 현황
	 */
	@RequestMapping(value = "/rq/rqReservation/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rqReservationProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RqReservationFlow.RULE.getStateNames());
		return "rq/rqReservation/summary";
	}
}
