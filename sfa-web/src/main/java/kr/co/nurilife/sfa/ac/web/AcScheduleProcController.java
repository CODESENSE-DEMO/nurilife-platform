package kr.co.nurilife.sfa.ac.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcScheduleFlow;
import kr.co.nurilife.sfa.ac.service.AcScheduleProcService;
import kr.co.nurilife.sfa.ac.service.AcScheduleService;
import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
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
 * @Class Name : AcScheduleProcController.java
 * @Description : 영업일정 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     임재현         최초생성
 * @ 2023.05.05     장혜린         CSR-2023-0077 정렬순서 변경
 * @ 2023.07.09     박지영         CSR-2023-0826 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcScheduleProcController {

	@Resource(name = "acScheduleService")
	private AcScheduleService acScheduleService;

	@Resource(name = "acScheduleProcService")
	private AcScheduleProcService acScheduleProcService;

	/**
	 * 영업일정 처리 화면
	 */
	@RequestMapping(value = "/ac/acSchedule/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("scheduleNo") String scheduleNo, ModelMap model) throws Exception {
		AcScheduleVO vo = new AcScheduleVO();
		vo.setScheduleNo(scheduleNo);
		vo = acScheduleService.retrieveAcSchedule(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", AcScheduleFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", AcScheduleFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", acScheduleProcService.retrieveHistory(scheduleNo));
		return "ac/acSchedule/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ac/acSchedule/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("scheduleNo") String scheduleNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(scheduleNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", AcScheduleFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("scheduleNo", scheduleNo);
		return "redirect:/ac/acSchedule/proc.do";
	}

	private void apply(String scheduleNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			acScheduleProcService.assign(scheduleNo, user, reasonCn);
		} else if ("start".equals(action)) {
			acScheduleProcService.start(scheduleNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			acScheduleProcService.hold(scheduleNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			acScheduleProcService.complete(scheduleNo, user, reasonCn);
		} else if ("close".equals(action)) {
			acScheduleProcService.close(scheduleNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 영업일정 상태별 현황
	 */
	@RequestMapping(value = "/ac/acSchedule/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", acScheduleProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", AcScheduleFlow.RULE.getStateNames());
		return "ac/acSchedule/summary";
	}
}
