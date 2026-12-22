package kr.co.nurilife.dws.ft.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactClaimFlow;
import kr.co.nurilife.dws.ft.service.FtFactClaimProcService;
import kr.co.nurilife.dws.ft.service.FtFactClaimService;
import kr.co.nurilife.dws.ft.service.FtFactClaimVO;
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
 * @Class Name : FtFactClaimProcController.java
 * @Description : 보험금팩트 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     정수진         최초생성
 * @ 2023.02.15     한승우         CSR-2023-0143 컬럼 추가에 따른 수정
 * @ 2024.02.14     신미경         CSR-2024-0838 운영 오류 수정
 * @ 2024.04.13     정수진         CSR-2024-0847 성능 개선(인덱스 힌트 추가)
 * @ 2024.10.20     장혜린         CSR-2024-0516 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactClaimProcController {

	@Resource(name = "ftFactClaimService")
	private FtFactClaimService ftFactClaimService;

	@Resource(name = "ftFactClaimProcService")
	private FtFactClaimProcService ftFactClaimProcService;

	/**
	 * 보험금팩트 처리 화면
	 */
	@RequestMapping(value = "/ft/ftFactClaim/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("factClaimNo") String factClaimNo, ModelMap model) throws Exception {
		FtFactClaimVO vo = new FtFactClaimVO();
		vo.setFactClaimNo(factClaimNo);
		vo = ftFactClaimService.retrieveFtFactClaim(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", FtFactClaimFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", FtFactClaimFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ftFactClaimProcService.retrieveHistory(factClaimNo));
		return "ft/ftFactClaim/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ft/ftFactClaim/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("factClaimNo") String factClaimNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(factClaimNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", FtFactClaimFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("factClaimNo", factClaimNo);
		return "redirect:/ft/ftFactClaim/proc.do";
	}

	private void apply(String factClaimNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			ftFactClaimProcService.extract(factClaimNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			ftFactClaimProcService.cleanse(factClaimNo, user, reasonCn);
		} else if ("load".equals(action)) {
			ftFactClaimProcService.load(factClaimNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			ftFactClaimProcService.verify(factClaimNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			ftFactClaimProcService.fail(factClaimNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 보험금팩트 상태별 현황
	 */
	@RequestMapping(value = "/ft/ftFactClaim/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ftFactClaimProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", FtFactClaimFlow.RULE.getStateNames());
		return "ft/ftFactClaim/summary";
	}
}
