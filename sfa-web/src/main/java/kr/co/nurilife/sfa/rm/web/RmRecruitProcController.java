package kr.co.nurilife.sfa.rm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmRecruitFlow;
import kr.co.nurilife.sfa.rm.service.RmRecruitProcService;
import kr.co.nurilife.sfa.rm.service.RmRecruitService;
import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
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
 * @Class Name : RmRecruitProcController.java
 * @Description : 위촉 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     조은비         최초생성
 * @ 2016.02.17     윤태식         CSR-2016-0241 신규 상품 대응
 * @ 2016.04.15     김성훈         CSR-2016-0028 예외처리 보완
 * @ 2018.02.24     이정민         CSR-2018-0132 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmRecruitProcController {

	@Resource(name = "rmRecruitService")
	private RmRecruitService rmRecruitService;

	@Resource(name = "rmRecruitProcService")
	private RmRecruitProcService rmRecruitProcService;

	/**
	 * 위촉 처리 화면
	 */
	@RequestMapping(value = "/rm/rmRecruit/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("recruitNo") String recruitNo, ModelMap model) throws Exception {
		RmRecruitVO vo = new RmRecruitVO();
		vo.setRecruitNo(recruitNo);
		vo = rmRecruitService.retrieveRmRecruit(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RmRecruitFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RmRecruitFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rmRecruitProcService.retrieveHistory(recruitNo));
		return "rm/rmRecruit/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rm/rmRecruit/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("recruitNo") String recruitNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(recruitNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RmRecruitFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("recruitNo", recruitNo);
		return "redirect:/rm/rmRecruit/proc.do";
	}

	private void apply(String recruitNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			rmRecruitProcService.assign(recruitNo, user, reasonCn);
		} else if ("start".equals(action)) {
			rmRecruitProcService.start(recruitNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			rmRecruitProcService.hold(recruitNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rmRecruitProcService.complete(recruitNo, user, reasonCn);
		} else if ("close".equals(action)) {
			rmRecruitProcService.close(recruitNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 위촉 상태별 현황
	 */
	@RequestMapping(value = "/rm/rmRecruit/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rmRecruitProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RmRecruitFlow.RULE.getStateNames());
		return "rm/rmRecruit/summary";
	}
}
