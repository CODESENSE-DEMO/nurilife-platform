package kr.co.nurilife.sfa.ac.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcVisitFlow;
import kr.co.nurilife.sfa.ac.service.AcVisitProcService;
import kr.co.nurilife.sfa.ac.service.AcVisitService;
import kr.co.nurilife.sfa.ac.service.AcVisitVO;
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
 * @Class Name : AcVisitProcController.java
 * @Description : 방문활동 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     박지영         최초생성
 * @ 2016.06.23     임재현         CSR-2016-0184 권한 체크 추가
 * @ 2022.01.17     신미경         CSR-2022-0635 정렬순서 변경
 * @ 2024.05.03     황보람         CSR-2024-0091 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcVisitProcController {

	@Resource(name = "acVisitService")
	private AcVisitService acVisitService;

	@Resource(name = "acVisitProcService")
	private AcVisitProcService acVisitProcService;

	/**
	 * 방문활동 처리 화면
	 */
	@RequestMapping(value = "/ac/acVisit/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("visitNo") String visitNo, ModelMap model) throws Exception {
		AcVisitVO vo = new AcVisitVO();
		vo.setVisitNo(visitNo);
		vo = acVisitService.retrieveAcVisit(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", AcVisitFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", AcVisitFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", acVisitProcService.retrieveHistory(visitNo));
		return "ac/acVisit/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ac/acVisit/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("visitNo") String visitNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(visitNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", AcVisitFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("visitNo", visitNo);
		return "redirect:/ac/acVisit/proc.do";
	}

	private void apply(String visitNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			acVisitProcService.assign(visitNo, user, reasonCn);
		} else if ("start".equals(action)) {
			acVisitProcService.start(visitNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			acVisitProcService.hold(visitNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			acVisitProcService.complete(visitNo, user, reasonCn);
		} else if ("close".equals(action)) {
			acVisitProcService.close(visitNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 방문활동 상태별 현황
	 */
	@RequestMapping(value = "/ac/acVisit/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", acVisitProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", AcVisitFlow.RULE.getStateNames());
		return "ac/acVisit/summary";
	}
}
