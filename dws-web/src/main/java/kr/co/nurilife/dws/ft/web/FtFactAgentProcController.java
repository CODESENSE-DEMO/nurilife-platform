package kr.co.nurilife.dws.ft.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactAgentFlow;
import kr.co.nurilife.dws.ft.service.FtFactAgentProcService;
import kr.co.nurilife.dws.ft.service.FtFactAgentService;
import kr.co.nurilife.dws.ft.service.FtFactAgentVO;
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
 * @Class Name : FtFactAgentProcController.java
 * @Description : 설계사실적팩트 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     정수진         최초생성
 * @ 2019.04.07     윤태식         CSR-2019-0449 조회조건 추가
 * @ 2019.10.08     장혜린         CSR-2019-0016 신규 상품 대응
 * @ 2020.12.06     권혁진         CSR-2020-0192 예외처리 보완
 * @ 2024.12.27     정수진         CSR-2024-0496 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactAgentProcController {

	@Resource(name = "ftFactAgentService")
	private FtFactAgentService ftFactAgentService;

	@Resource(name = "ftFactAgentProcService")
	private FtFactAgentProcService ftFactAgentProcService;

	/**
	 * 설계사실적팩트 처리 화면
	 */
	@RequestMapping(value = "/ft/ftFactAgent/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("factAgentNo") String factAgentNo, ModelMap model) throws Exception {
		FtFactAgentVO vo = new FtFactAgentVO();
		vo.setFactAgentNo(factAgentNo);
		vo = ftFactAgentService.retrieveFtFactAgent(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", FtFactAgentFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", FtFactAgentFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ftFactAgentProcService.retrieveHistory(factAgentNo));
		return "ft/ftFactAgent/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ft/ftFactAgent/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("factAgentNo") String factAgentNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(factAgentNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", FtFactAgentFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("factAgentNo", factAgentNo);
		return "redirect:/ft/ftFactAgent/proc.do";
	}

	private void apply(String factAgentNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			ftFactAgentProcService.extract(factAgentNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			ftFactAgentProcService.cleanse(factAgentNo, user, reasonCn);
		} else if ("load".equals(action)) {
			ftFactAgentProcService.load(factAgentNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			ftFactAgentProcService.verify(factAgentNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			ftFactAgentProcService.fail(factAgentNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 설계사실적팩트 상태별 현황
	 */
	@RequestMapping(value = "/ft/ftFactAgent/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ftFactAgentProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", FtFactAgentFlow.RULE.getStateNames());
		return "ft/ftFactAgent/summary";
	}
}
