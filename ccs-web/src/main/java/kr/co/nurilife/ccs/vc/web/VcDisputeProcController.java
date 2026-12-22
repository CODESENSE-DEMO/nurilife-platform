package kr.co.nurilife.ccs.vc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcDisputeFlow;
import kr.co.nurilife.ccs.vc.service.VcDisputeProcService;
import kr.co.nurilife.ccs.vc.service.VcDisputeService;
import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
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
 * @Class Name : VcDisputeProcController.java
 * @Description : 분쟁조정 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     서준호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcDisputeProcController {

	@Resource(name = "vcDisputeService")
	private VcDisputeService vcDisputeService;

	@Resource(name = "vcDisputeProcService")
	private VcDisputeProcService vcDisputeProcService;

	/**
	 * 분쟁조정 처리 화면
	 */
	@RequestMapping(value = "/vc/vcDispute/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("disputeNo") String disputeNo, ModelMap model) throws Exception {
		VcDisputeVO vo = new VcDisputeVO();
		vo.setDisputeNo(disputeNo);
		vo = vcDisputeService.selectVcDispute(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", VcDisputeFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", VcDisputeFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", vcDisputeProcService.retrieveHistory(disputeNo));
		return "vc/vcDispute/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/vc/vcDispute/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("disputeNo") String disputeNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(disputeNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", VcDisputeFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("disputeNo", disputeNo);
		return "redirect:/vc/vcDispute/proc.do";
	}

	private void apply(String disputeNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			vcDisputeProcService.allocate(disputeNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			vcDisputeProcService.begin(disputeNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			vcDisputeProcService.transfer(disputeNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			vcDisputeProcService.finish(disputeNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			vcDisputeProcService.terminate(disputeNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 분쟁조정 상태별 현황
	 */
	@RequestMapping(value = "/vc/vcDispute/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", vcDisputeProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", VcDisputeFlow.RULE.getStateNames());
		return "vc/vcDispute/summary";
	}
}
