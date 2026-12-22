package kr.co.nurilife.fis.rs.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsReserveFlow;
import kr.co.nurilife.fis.rs.service.RsReserveProcService;
import kr.co.nurilife.fis.rs.service.RsReserveService;
import kr.co.nurilife.fis.rs.service.RsReserveVO;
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
 * @Class Name : RsReserveProcController.java
 * @Description : 책임준비금 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     박지영         최초생성
 * @ 2018.12.01     정수진         CSR-2018-0031 권한 체크 추가
 * @ 2021.06.14     강민호         CSR-2021-0070 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsReserveProcController {

	@Resource(name = "rsReserveService")
	private RsReserveService rsReserveService;

	@Resource(name = "rsReserveProcService")
	private RsReserveProcService rsReserveProcService;

	/**
	 * 책임준비금 처리 화면
	 */
	@RequestMapping(value = "/rs/rsReserve/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("reserveNo") String reserveNo, ModelMap model) throws Exception {
		RsReserveVO vo = new RsReserveVO();
		vo.setReserveNo(reserveNo);
		vo = rsReserveService.selectRsReserve(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RsReserveFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RsReserveFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rsReserveProcService.retrieveHistory(reserveNo));
		return "rs/rsReserve/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rs/rsReserve/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("reserveNo") String reserveNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(reserveNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RsReserveFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("reserveNo", reserveNo);
		return "redirect:/rs/rsReserve/proc.do";
	}

	private void apply(String reserveNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			rsReserveProcService.requestAprv(reserveNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			rsReserveProcService.approve(reserveNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			rsReserveProcService.reject(reserveNo, user, reasonCn);
		} else if ("post".equals(action)) {
			rsReserveProcService.post(reserveNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			rsReserveProcService.cancel(reserveNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 책임준비금 상태별 현황
	 */
	@RequestMapping(value = "/rs/rsReserve/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rsReserveProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RsReserveFlow.RULE.getStateNames());
		return "rs/rsReserve/summary";
	}
}
