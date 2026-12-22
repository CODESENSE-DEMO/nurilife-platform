package kr.co.nurilife.cpt.mb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbMemberFlow;
import kr.co.nurilife.cpt.mb.service.MbMemberProcService;
import kr.co.nurilife.cpt.mb.service.MbMemberService;
import kr.co.nurilife.cpt.mb.service.MbMemberVO;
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
 * @Class Name : MbMemberProcController.java
 * @Description : 포털회원 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     신미경         최초생성
 * @ 2022.12.26     황보람         CSR-2022-0451 권한 체크 추가
 * @ 2023.11.17     장혜린         CSR-2023-0179 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbMemberProcController {

	@Resource(name = "mbMemberService")
	private MbMemberService mbMemberService;

	@Resource(name = "mbMemberProcService")
	private MbMemberProcService mbMemberProcService;

	/**
	 * 포털회원 처리 화면
	 */
	@RequestMapping(value = "/mb/mbMember/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("memberNo") String memberNo, ModelMap model) throws Exception {
		MbMemberVO vo = new MbMemberVO();
		vo.setMemberNo(memberNo);
		vo = mbMemberService.retrieveMbMember(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", MbMemberFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", MbMemberFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", mbMemberProcService.retrieveHistory(memberNo));
		return "mb/mbMember/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/mb/mbMember/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("memberNo") String memberNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(memberNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", MbMemberFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("memberNo", memberNo);
		return "redirect:/mb/mbMember/proc.do";
	}

	private void apply(String memberNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			mbMemberProcService.verify(memberNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			mbMemberProcService.receive(memberNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			mbMemberProcService.supplement(memberNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			mbMemberProcService.complete(memberNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			mbMemberProcService.withdraw(memberNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 포털회원 상태별 현황
	 */
	@RequestMapping(value = "/mb/mbMember/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", mbMemberProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", MbMemberFlow.RULE.getStateNames());
		return "mb/mbMember/summary";
	}
}
