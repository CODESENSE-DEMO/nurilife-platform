package kr.co.nurilife.ccs.qa.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaEvaluationFlow;
import kr.co.nurilife.ccs.qa.service.QaEvaluationProcService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationVO;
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
 * @Class Name : QaEvaluationProcController.java
 * @Description : 상담품질평가 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     임재현         최초생성
 * @ 2014.02.07     조은비         CSR-2014-0533 상품 개정 반영
 * @ 2022.05.02     임재현         CSR-2022-0116 차세대 전환 대응
 * @ 2023.10.20     윤태식         CSR-2023-0217 성능 개선(인덱스 힌트 추가)
 * @ 2024.09.13     조은비         CSR-2024-0169 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaEvaluationProcController {

	@Resource(name = "qaEvaluationService")
	private QaEvaluationService qaEvaluationService;

	@Resource(name = "qaEvaluationProcService")
	private QaEvaluationProcService qaEvaluationProcService;

	/**
	 * 상담품질평가 처리 화면
	 */
	@RequestMapping(value = "/qa/qaEvaluation/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("evalNo") String evalNo, ModelMap model) throws Exception {
		QaEvaluationVO vo = new QaEvaluationVO();
		vo.setEvalNo(evalNo);
		vo = qaEvaluationService.selectQaEvaluation(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", QaEvaluationFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", QaEvaluationFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", qaEvaluationProcService.retrieveHistory(evalNo));
		return "qa/qaEvaluation/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/qa/qaEvaluation/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("evalNo") String evalNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(evalNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", QaEvaluationFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("evalNo", evalNo);
		return "redirect:/qa/qaEvaluation/proc.do";
	}

	private void apply(String evalNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			qaEvaluationProcService.allocate(evalNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			qaEvaluationProcService.begin(evalNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			qaEvaluationProcService.transfer(evalNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			qaEvaluationProcService.finish(evalNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			qaEvaluationProcService.terminate(evalNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 상담품질평가 상태별 현황
	 */
	@RequestMapping(value = "/qa/qaEvaluation/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", qaEvaluationProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", QaEvaluationFlow.RULE.getStateNames());
		return "qa/qaEvaluation/summary";
	}
}
