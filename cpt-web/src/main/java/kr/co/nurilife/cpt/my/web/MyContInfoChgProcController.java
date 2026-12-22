package kr.co.nurilife.cpt.my.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyContInfoChgFlow;
import kr.co.nurilife.cpt.my.service.MyContInfoChgProcService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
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
 * @Class Name : MyContInfoChgProcController.java
 * @Description : 계약정보변경 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     최동욱         최초생성
 * @ 2020.01.28     신미경         CSR-2020-0275 금감원 지적사항 반영
 * @ 2021.05.12     윤태식         CSR-2021-0035 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyContInfoChgProcController {

	@Resource(name = "myContInfoChgService")
	private MyContInfoChgService myContInfoChgService;

	@Resource(name = "myContInfoChgProcService")
	private MyContInfoChgProcService myContInfoChgProcService;

	/**
	 * 계약정보변경 처리 화면
	 */
	@RequestMapping(value = "/my/myContInfoChg/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("chgReqNo") String chgReqNo, ModelMap model) throws Exception {
		MyContInfoChgVO vo = new MyContInfoChgVO();
		vo.setChgReqNo(chgReqNo);
		vo = myContInfoChgService.retrieveMyContInfoChg(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", MyContInfoChgFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", MyContInfoChgFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", myContInfoChgProcService.retrieveHistory(chgReqNo));
		return "my/myContInfoChg/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/my/myContInfoChg/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("chgReqNo") String chgReqNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(chgReqNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", MyContInfoChgFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("chgReqNo", chgReqNo);
		return "redirect:/my/myContInfoChg/proc.do";
	}

	private void apply(String chgReqNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			myContInfoChgProcService.verify(chgReqNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			myContInfoChgProcService.receive(chgReqNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			myContInfoChgProcService.supplement(chgReqNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			myContInfoChgProcService.complete(chgReqNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			myContInfoChgProcService.withdraw(chgReqNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 계약정보변경 상태별 현황
	 */
	@RequestMapping(value = "/my/myContInfoChg/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", myContInfoChgProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", MyContInfoChgFlow.RULE.getStateNames());
		return "my/myContInfoChg/summary";
	}
}
