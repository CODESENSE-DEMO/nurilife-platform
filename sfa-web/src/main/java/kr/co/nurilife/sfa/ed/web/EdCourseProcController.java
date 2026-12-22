package kr.co.nurilife.sfa.ed.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdCourseFlow;
import kr.co.nurilife.sfa.ed.service.EdCourseProcService;
import kr.co.nurilife.sfa.ed.service.EdCourseService;
import kr.co.nurilife.sfa.ed.service.EdCourseVO;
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
 * @Class Name : EdCourseProcController.java
 * @Description : 교육과정 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     서준호         최초생성
 * @ 2016.09.26     조은비         CSR-2016-0516 페이징 오류 수정
 * @ 2022.09.17     임재현         CSR-2022-0865 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdCourseProcController {

	@Resource(name = "edCourseService")
	private EdCourseService edCourseService;

	@Resource(name = "edCourseProcService")
	private EdCourseProcService edCourseProcService;

	/**
	 * 교육과정 처리 화면
	 */
	@RequestMapping(value = "/ed/edCourse/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("courseNo") String courseNo, ModelMap model) throws Exception {
		EdCourseVO vo = new EdCourseVO();
		vo.setCourseNo(courseNo);
		vo = edCourseService.retrieveEdCourse(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", EdCourseFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", EdCourseFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", edCourseProcService.retrieveHistory(courseNo));
		return "ed/edCourse/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ed/edCourse/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("courseNo") String courseNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(courseNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", EdCourseFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("courseNo", courseNo);
		return "redirect:/ed/edCourse/proc.do";
	}

	private void apply(String courseNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			edCourseProcService.assign(courseNo, user, reasonCn);
		} else if ("start".equals(action)) {
			edCourseProcService.start(courseNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			edCourseProcService.hold(courseNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			edCourseProcService.complete(courseNo, user, reasonCn);
		} else if ("close".equals(action)) {
			edCourseProcService.close(courseNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 교육과정 상태별 현황
	 */
	@RequestMapping(value = "/ed/edCourse/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", edCourseProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", EdCourseFlow.RULE.getStateNames());
		return "ed/edCourse/summary";
	}
}
