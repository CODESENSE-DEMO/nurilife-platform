package kr.co.nurilife.sfa.ld.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdLeadFlow;
import kr.co.nurilife.sfa.ld.service.LdLeadProcService;
import kr.co.nurilife.sfa.ld.service.LdLeadService;
import kr.co.nurilife.sfa.ld.service.LdLeadVO;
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
 * @Class Name : LdLeadProcController.java
 * @Description : 가망고객 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     윤태식         최초생성
 * @ 2016.02.04     권혁진         CSR-2016-0227 상품 개정 반영
 * @ 2017.12.08     서준호         CSR-2017-0409 성능 개선(인덱스 힌트 추가)
 * @ 2021.09.27     윤태식         CSR-2021-0794 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdLeadProcController {

	@Resource(name = "ldLeadService")
	private LdLeadService ldLeadService;

	@Resource(name = "ldLeadProcService")
	private LdLeadProcService ldLeadProcService;

	/**
	 * 가망고객 처리 화면
	 */
	@RequestMapping(value = "/ld/ldLead/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("leadNo") String leadNo, ModelMap model) throws Exception {
		LdLeadVO vo = new LdLeadVO();
		vo.setLeadNo(leadNo);
		vo = ldLeadService.retrieveLdLead(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", LdLeadFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", LdLeadFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ldLeadProcService.retrieveHistory(leadNo));
		return "ld/ldLead/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ld/ldLead/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("leadNo") String leadNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(leadNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", LdLeadFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("leadNo", leadNo);
		return "redirect:/ld/ldLead/proc.do";
	}

	private void apply(String leadNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			ldLeadProcService.assign(leadNo, user, reasonCn);
		} else if ("start".equals(action)) {
			ldLeadProcService.start(leadNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			ldLeadProcService.hold(leadNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			ldLeadProcService.complete(leadNo, user, reasonCn);
		} else if ("close".equals(action)) {
			ldLeadProcService.close(leadNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 가망고객 상태별 현황
	 */
	@RequestMapping(value = "/ld/ldLead/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ldLeadProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", LdLeadFlow.RULE.getStateNames());
		return "ld/ldLead/summary";
	}
}
