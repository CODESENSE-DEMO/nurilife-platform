package kr.co.nurilife.cpt.py.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyOnlinePayFlow;
import kr.co.nurilife.cpt.py.service.PyOnlinePayProcService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayVO;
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
 * @Class Name : PyOnlinePayProcController.java
 * @Description : 온라인납입 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     최동욱         최초생성
 * @ 2023.04.16     오지은         CSR-2023-0308 상품 개정 반영
 * @ 2024.10.12     서준호         CSR-2024-0146 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyOnlinePayProcController {

	@Resource(name = "pyOnlinePayService")
	private PyOnlinePayService pyOnlinePayService;

	@Resource(name = "pyOnlinePayProcService")
	private PyOnlinePayProcService pyOnlinePayProcService;

	/**
	 * 온라인납입 처리 화면
	 */
	@RequestMapping(value = "/py/pyOnlinePay/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("onlinePayNo") String onlinePayNo, ModelMap model) throws Exception {
		PyOnlinePayVO vo = new PyOnlinePayVO();
		vo.setOnlinePayNo(onlinePayNo);
		vo = pyOnlinePayService.retrievePyOnlinePay(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PyOnlinePayFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PyOnlinePayFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pyOnlinePayProcService.retrieveHistory(onlinePayNo));
		return "py/pyOnlinePay/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/py/pyOnlinePay/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("onlinePayNo") String onlinePayNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(onlinePayNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PyOnlinePayFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("onlinePayNo", onlinePayNo);
		return "redirect:/py/pyOnlinePay/proc.do";
	}

	private void apply(String onlinePayNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			pyOnlinePayProcService.verify(onlinePayNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			pyOnlinePayProcService.receive(onlinePayNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			pyOnlinePayProcService.supplement(onlinePayNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pyOnlinePayProcService.complete(onlinePayNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			pyOnlinePayProcService.withdraw(onlinePayNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 온라인납입 상태별 현황
	 */
	@RequestMapping(value = "/py/pyOnlinePay/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pyOnlinePayProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PyOnlinePayFlow.RULE.getStateNames());
		return "py/pyOnlinePay/summary";
	}
}
