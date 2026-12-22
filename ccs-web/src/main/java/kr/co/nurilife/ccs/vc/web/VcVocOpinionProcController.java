package kr.co.nurilife.ccs.vc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionFlow;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionProcService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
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
 * @Class Name : VcVocOpinionProcController.java
 * @Description : 고객의소리 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     장혜린         최초생성
 * @ 2015.02.20     한승우         CSR-2015-0107 페이징 오류 수정
 * @ 2017.08.27     박지영         CSR-2017-0530 성능 개선(인덱스 힌트 추가)
 * @ 2024.03.25     박지영         CSR-2024-0519 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcVocOpinionProcController {

	@Resource(name = "vcVocOpinionService")
	private VcVocOpinionService vcVocOpinionService;

	@Resource(name = "vcVocOpinionProcService")
	private VcVocOpinionProcService vcVocOpinionProcService;

	/**
	 * 고객의소리 처리 화면
	 */
	@RequestMapping(value = "/vc/vcVocOpinion/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("vocNo") String vocNo, ModelMap model) throws Exception {
		VcVocOpinionVO vo = new VcVocOpinionVO();
		vo.setVocNo(vocNo);
		vo = vcVocOpinionService.selectVcVocOpinion(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", VcVocOpinionFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", VcVocOpinionFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", vcVocOpinionProcService.retrieveHistory(vocNo));
		return "vc/vcVocOpinion/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/vc/vcVocOpinion/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("vocNo") String vocNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(vocNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", VcVocOpinionFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("vocNo", vocNo);
		return "redirect:/vc/vcVocOpinion/proc.do";
	}

	private void apply(String vocNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			vcVocOpinionProcService.allocate(vocNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			vcVocOpinionProcService.begin(vocNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			vcVocOpinionProcService.transfer(vocNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			vcVocOpinionProcService.finish(vocNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			vcVocOpinionProcService.terminate(vocNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 고객의소리 상태별 현황
	 */
	@RequestMapping(value = "/vc/vcVocOpinion/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", vcVocOpinionProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", VcVocOpinionFlow.RULE.getStateNames());
		return "vc/vcVocOpinion/summary";
	}
}
