package kr.co.nurilife.cpt.mb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeFlow;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeProcService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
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
 * @Class Name : MbTermsAgreeProcController.java
 * @Description : 약관동의 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     한승우         최초생성
 * @ 2019.04.19     김성훈         CSR-2019-0595 컬럼 추가에 따른 수정
 * @ 2022.03.08     김성훈         CSR-2022-0677 차세대 전환 대응
 * @ 2023.01.24     임재현         CSR-2023-0577 차세대 전환 대응
 * @ 2023.06.13     신미경         CSR-2023-0414 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbTermsAgreeProcController {

	@Resource(name = "mbTermsAgreeService")
	private MbTermsAgreeService mbTermsAgreeService;

	@Resource(name = "mbTermsAgreeProcService")
	private MbTermsAgreeProcService mbTermsAgreeProcService;

	/**
	 * 약관동의 처리 화면
	 */
	@RequestMapping(value = "/mb/mbTermsAgree/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("agreeNo") String agreeNo, ModelMap model) throws Exception {
		MbTermsAgreeVO vo = new MbTermsAgreeVO();
		vo.setAgreeNo(agreeNo);
		vo = mbTermsAgreeService.retrieveMbTermsAgree(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", MbTermsAgreeFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", MbTermsAgreeFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", mbTermsAgreeProcService.retrieveHistory(agreeNo));
		return "mb/mbTermsAgree/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/mb/mbTermsAgree/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("agreeNo") String agreeNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(agreeNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", MbTermsAgreeFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("agreeNo", agreeNo);
		return "redirect:/mb/mbTermsAgree/proc.do";
	}

	private void apply(String agreeNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			mbTermsAgreeProcService.verify(agreeNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			mbTermsAgreeProcService.receive(agreeNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			mbTermsAgreeProcService.supplement(agreeNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			mbTermsAgreeProcService.complete(agreeNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			mbTermsAgreeProcService.withdraw(agreeNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 약관동의 상태별 현황
	 */
	@RequestMapping(value = "/mb/mbTermsAgree/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", mbTermsAgreeProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", MbTermsAgreeFlow.RULE.getStateNames());
		return "mb/mbTermsAgree/summary";
	}
}
