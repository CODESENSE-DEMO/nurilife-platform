package kr.co.nurilife.sfa.ac.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcProposalFlow;
import kr.co.nurilife.sfa.ac.service.AcProposalProcService;
import kr.co.nurilife.sfa.ac.service.AcProposalService;
import kr.co.nurilife.sfa.ac.service.AcProposalVO;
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
 * @Class Name : AcProposalProcController.java
 * @Description : 가입설계 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     서준호         최초생성
 * @ 2016.06.28     강민호         CSR-2016-0089 권한 체크 추가
 * @ 2020.01.16     최동욱         CSR-2020-0557 상품 개정 반영
 * @ 2020.10.28     서준호         CSR-2020-0442 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcProposalProcController {

	@Resource(name = "acProposalService")
	private AcProposalService acProposalService;

	@Resource(name = "acProposalProcService")
	private AcProposalProcService acProposalProcService;

	/**
	 * 가입설계 처리 화면
	 */
	@RequestMapping(value = "/ac/acProposal/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("proposalNo") String proposalNo, ModelMap model) throws Exception {
		AcProposalVO vo = new AcProposalVO();
		vo.setProposalNo(proposalNo);
		vo = acProposalService.retrieveAcProposal(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", AcProposalFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", AcProposalFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", acProposalProcService.retrieveHistory(proposalNo));
		return "ac/acProposal/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ac/acProposal/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("proposalNo") String proposalNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(proposalNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", AcProposalFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("proposalNo", proposalNo);
		return "redirect:/ac/acProposal/proc.do";
	}

	private void apply(String proposalNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			acProposalProcService.assign(proposalNo, user, reasonCn);
		} else if ("start".equals(action)) {
			acProposalProcService.start(proposalNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			acProposalProcService.hold(proposalNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			acProposalProcService.complete(proposalNo, user, reasonCn);
		} else if ("close".equals(action)) {
			acProposalProcService.close(proposalNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 가입설계 상태별 현황
	 */
	@RequestMapping(value = "/ac/acProposal/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", acProposalProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", AcProposalFlow.RULE.getStateNames());
		return "ac/acProposal/summary";
	}
}
