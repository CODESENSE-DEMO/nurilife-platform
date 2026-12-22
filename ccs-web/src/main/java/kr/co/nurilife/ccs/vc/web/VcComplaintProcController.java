package kr.co.nurilife.ccs.vc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcComplaintFlow;
import kr.co.nurilife.ccs.vc.service.VcComplaintProcService;
import kr.co.nurilife.ccs.vc.service.VcComplaintService;
import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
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
 * @Class Name : VcComplaintProcController.java
 * @Description : 민원 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcComplaintProcController {

	@Resource(name = "vcComplaintService")
	private VcComplaintService vcComplaintService;

	@Resource(name = "vcComplaintProcService")
	private VcComplaintProcService vcComplaintProcService;

	/**
	 * 민원 처리 화면
	 */
	@RequestMapping(value = "/vc/vcComplaint/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("complaintNo") String complaintNo, ModelMap model) throws Exception {
		VcComplaintVO vo = new VcComplaintVO();
		vo.setComplaintNo(complaintNo);
		vo = vcComplaintService.selectVcComplaint(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", VcComplaintFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", VcComplaintFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", vcComplaintProcService.retrieveHistory(complaintNo));
		return "vc/vcComplaint/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/vc/vcComplaint/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("complaintNo") String complaintNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(complaintNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", VcComplaintFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("complaintNo", complaintNo);
		return "redirect:/vc/vcComplaint/proc.do";
	}

	private void apply(String complaintNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			vcComplaintProcService.allocate(complaintNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			vcComplaintProcService.begin(complaintNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			vcComplaintProcService.transfer(complaintNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			vcComplaintProcService.finish(complaintNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			vcComplaintProcService.terminate(complaintNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 민원 상태별 현황
	 */
	@RequestMapping(value = "/vc/vcComplaint/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", vcComplaintProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", VcComplaintFlow.RULE.getStateNames());
		return "vc/vcComplaint/summary";
	}
}
