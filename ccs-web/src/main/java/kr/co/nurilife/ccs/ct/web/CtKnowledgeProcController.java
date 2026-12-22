package kr.co.nurilife.ccs.ct.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeFlow;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeProcService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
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
 * @Class Name : CtKnowledgeProcController.java
 * @Description : 지식정보 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     강민호         최초생성
 * @ 2014.07.01     이정민         CSR-2014-0170 컬럼 추가에 따른 수정
 * @ 2014.08.25     이정민         CSR-2014-0303 금감원 지적사항 반영
 * @ 2019.11.18     강민호         CSR-2019-0286 성능 개선(인덱스 힌트 추가)
 * @ 2020.05.06     황보람         CSR-2020-0673 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtKnowledgeProcController {

	@Resource(name = "ctKnowledgeService")
	private CtKnowledgeService ctKnowledgeService;

	@Resource(name = "ctKnowledgeProcService")
	private CtKnowledgeProcService ctKnowledgeProcService;

	/**
	 * 지식정보 처리 화면
	 */
	@RequestMapping(value = "/ct/ctKnowledge/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("knowNo") String knowNo, ModelMap model) throws Exception {
		CtKnowledgeVO vo = new CtKnowledgeVO();
		vo.setKnowNo(knowNo);
		vo = ctKnowledgeService.selectCtKnowledge(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CtKnowledgeFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CtKnowledgeFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ctKnowledgeProcService.retrieveHistory(knowNo));
		return "ct/ctKnowledge/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ct/ctKnowledge/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("knowNo") String knowNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(knowNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CtKnowledgeFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("knowNo", knowNo);
		return "redirect:/ct/ctKnowledge/proc.do";
	}

	private void apply(String knowNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			ctKnowledgeProcService.allocate(knowNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			ctKnowledgeProcService.begin(knowNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			ctKnowledgeProcService.transfer(knowNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			ctKnowledgeProcService.finish(knowNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			ctKnowledgeProcService.terminate(knowNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 지식정보 상태별 현황
	 */
	@RequestMapping(value = "/ct/ctKnowledge/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ctKnowledgeProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CtKnowledgeFlow.RULE.getStateNames());
		return "ct/ctKnowledge/summary";
	}
}
