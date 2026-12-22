package kr.co.nurilife.ccs.qa.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaRecordingFlow;
import kr.co.nurilife.ccs.qa.service.QaRecordingProcService;
import kr.co.nurilife.ccs.qa.service.QaRecordingService;
import kr.co.nurilife.ccs.qa.service.QaRecordingVO;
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
 * @Class Name : QaRecordingProcController.java
 * @Description : 녹취 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     오지은         최초생성
 * @ 2014.12.17     오지은         CSR-2014-0365 차세대 전환 대응
 * @ 2023.06.07     박지영         CSR-2023-0643 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaRecordingProcController {

	@Resource(name = "qaRecordingService")
	private QaRecordingService qaRecordingService;

	@Resource(name = "qaRecordingProcService")
	private QaRecordingProcService qaRecordingProcService;

	/**
	 * 녹취 처리 화면
	 */
	@RequestMapping(value = "/qa/qaRecording/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("recordNo") String recordNo, ModelMap model) throws Exception {
		QaRecordingVO vo = new QaRecordingVO();
		vo.setRecordNo(recordNo);
		vo = qaRecordingService.selectQaRecording(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", QaRecordingFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", QaRecordingFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", qaRecordingProcService.retrieveHistory(recordNo));
		return "qa/qaRecording/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/qa/qaRecording/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("recordNo") String recordNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(recordNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", QaRecordingFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("recordNo", recordNo);
		return "redirect:/qa/qaRecording/proc.do";
	}

	private void apply(String recordNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			qaRecordingProcService.allocate(recordNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			qaRecordingProcService.begin(recordNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			qaRecordingProcService.transfer(recordNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			qaRecordingProcService.finish(recordNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			qaRecordingProcService.terminate(recordNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 녹취 상태별 현황
	 */
	@RequestMapping(value = "/qa/qaRecording/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", qaRecordingProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", QaRecordingFlow.RULE.getStateNames());
		return "qa/qaRecording/summary";
	}
}
