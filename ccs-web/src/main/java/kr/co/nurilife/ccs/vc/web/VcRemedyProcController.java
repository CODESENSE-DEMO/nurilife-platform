package kr.co.nurilife.ccs.vc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcRemedyFlow;
import kr.co.nurilife.ccs.vc.service.VcRemedyProcService;
import kr.co.nurilife.ccs.vc.service.VcRemedyService;
import kr.co.nurilife.ccs.vc.service.VcRemedyVO;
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
 * @Class Name : VcRemedyProcController.java
 * @Description : 개선과제 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     장혜린         최초생성
 * @ 2018.12.04     정수진         CSR-2018-0500 페이징 오류 수정
 * @ 2019.01.06     장혜린         CSR-2019-0507 정렬순서 변경
 * @ 2019.09.25     장혜린         CSR-2019-0081 개인정보 마스킹 적용
 * @ 2024.03.09     권혁진         CSR-2024-0384 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcRemedyProcController {

	@Resource(name = "vcRemedyService")
	private VcRemedyService vcRemedyService;

	@Resource(name = "vcRemedyProcService")
	private VcRemedyProcService vcRemedyProcService;

	/**
	 * 개선과제 처리 화면
	 */
	@RequestMapping(value = "/vc/vcRemedy/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("remedyNo") String remedyNo, ModelMap model) throws Exception {
		VcRemedyVO vo = new VcRemedyVO();
		vo.setRemedyNo(remedyNo);
		vo = vcRemedyService.selectVcRemedy(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", VcRemedyFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", VcRemedyFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", vcRemedyProcService.retrieveHistory(remedyNo));
		return "vc/vcRemedy/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/vc/vcRemedy/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("remedyNo") String remedyNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(remedyNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", VcRemedyFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("remedyNo", remedyNo);
		return "redirect:/vc/vcRemedy/proc.do";
	}

	private void apply(String remedyNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			vcRemedyProcService.allocate(remedyNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			vcRemedyProcService.begin(remedyNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			vcRemedyProcService.transfer(remedyNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			vcRemedyProcService.finish(remedyNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			vcRemedyProcService.terminate(remedyNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 개선과제 상태별 현황
	 */
	@RequestMapping(value = "/vc/vcRemedy/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", vcRemedyProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", VcRemedyFlow.RULE.getStateNames());
		return "vc/vcRemedy/summary";
	}
}
