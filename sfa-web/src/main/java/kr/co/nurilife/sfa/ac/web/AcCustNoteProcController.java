package kr.co.nurilife.sfa.ac.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcCustNoteFlow;
import kr.co.nurilife.sfa.ac.service.AcCustNoteProcService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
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
 * @Class Name : AcCustNoteProcController.java
 * @Description : 고객메모 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     서준호         최초생성
 * @ 2019.06.28     정수진         CSR-2019-0483 개인정보 마스킹 적용
 * @ 2020.05.13     조은비         CSR-2020-0032 금감원 지적사항 반영
 * @ 2024.02.24     장혜린         CSR-2024-0490 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcCustNoteProcController {

	@Resource(name = "acCustNoteService")
	private AcCustNoteService acCustNoteService;

	@Resource(name = "acCustNoteProcService")
	private AcCustNoteProcService acCustNoteProcService;

	/**
	 * 고객메모 처리 화면
	 */
	@RequestMapping(value = "/ac/acCustNote/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("noteNo") String noteNo, ModelMap model) throws Exception {
		AcCustNoteVO vo = new AcCustNoteVO();
		vo.setNoteNo(noteNo);
		vo = acCustNoteService.retrieveAcCustNote(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", AcCustNoteFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", AcCustNoteFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", acCustNoteProcService.retrieveHistory(noteNo));
		return "ac/acCustNote/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ac/acCustNote/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("noteNo") String noteNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(noteNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", AcCustNoteFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("noteNo", noteNo);
		return "redirect:/ac/acCustNote/proc.do";
	}

	private void apply(String noteNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			acCustNoteProcService.assign(noteNo, user, reasonCn);
		} else if ("start".equals(action)) {
			acCustNoteProcService.start(noteNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			acCustNoteProcService.hold(noteNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			acCustNoteProcService.complete(noteNo, user, reasonCn);
		} else if ("close".equals(action)) {
			acCustNoteProcService.close(noteNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 고객메모 상태별 현황
	 */
	@RequestMapping(value = "/ac/acCustNote/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", acCustNoteProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", AcCustNoteFlow.RULE.getStateNames());
		return "ac/acCustNote/summary";
	}
}
