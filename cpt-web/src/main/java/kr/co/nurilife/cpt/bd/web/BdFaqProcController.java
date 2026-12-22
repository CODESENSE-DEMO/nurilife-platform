package kr.co.nurilife.cpt.bd.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdFaqFlow;
import kr.co.nurilife.cpt.bd.service.BdFaqProcService;
import kr.co.nurilife.cpt.bd.service.BdFaqService;
import kr.co.nurilife.cpt.bd.service.BdFaqVO;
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
 * @Class Name : BdFaqProcController.java
 * @Description : 자주묻는질문 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     윤태식         최초생성
 * @ 2019.03.03     한승우         CSR-2019-0005 차세대 전환 대응
 * @ 2020.11.17     이정민         CSR-2020-0303 정렬순서 변경
 * @ 2022.10.08     권혁진         CSR-2022-0194 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdFaqProcController {

	@Resource(name = "bdFaqService")
	private BdFaqService bdFaqService;

	@Resource(name = "bdFaqProcService")
	private BdFaqProcService bdFaqProcService;

	/**
	 * 자주묻는질문 처리 화면
	 */
	@RequestMapping(value = "/bd/bdFaq/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("faqNo") String faqNo, ModelMap model) throws Exception {
		BdFaqVO vo = new BdFaqVO();
		vo.setFaqNo(faqNo);
		vo = bdFaqService.retrieveBdFaq(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", BdFaqFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", BdFaqFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", bdFaqProcService.retrieveHistory(faqNo));
		return "bd/bdFaq/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/bd/bdFaq/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("faqNo") String faqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(faqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", BdFaqFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("faqNo", faqNo);
		return "redirect:/bd/bdFaq/proc.do";
	}

	private void apply(String faqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			bdFaqProcService.verify(faqNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			bdFaqProcService.receive(faqNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			bdFaqProcService.supplement(faqNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			bdFaqProcService.complete(faqNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			bdFaqProcService.withdraw(faqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 자주묻는질문 상태별 현황
	 */
	@RequestMapping(value = "/bd/bdFaq/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", bdFaqProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", BdFaqFlow.RULE.getStateNames());
		return "bd/bdFaq/summary";
	}
}
