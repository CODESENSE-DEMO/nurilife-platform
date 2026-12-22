package kr.co.nurilife.cpt.py.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyRefundFlow;
import kr.co.nurilife.cpt.py.service.PyRefundProcService;
import kr.co.nurilife.cpt.py.service.PyRefundService;
import kr.co.nurilife.cpt.py.service.PyRefundVO;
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
 * @Class Name : PyRefundProcController.java
 * @Description : 환급금지급 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     조은비         최초생성
 * @ 2020.01.01     이정민         CSR-2020-0678 개인정보 마스킹 적용
 * @ 2021.03.25     김성훈         CSR-2021-0108 권한 체크 추가
 * @ 2023.10.21     권혁진         CSR-2023-0826 신규 상품 대응
 * @ 2024.08.28     서준호         CSR-2024-0776 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyRefundProcController {

	@Resource(name = "pyRefundService")
	private PyRefundService pyRefundService;

	@Resource(name = "pyRefundProcService")
	private PyRefundProcService pyRefundProcService;

	/**
	 * 환급금지급 처리 화면
	 */
	@RequestMapping(value = "/py/pyRefund/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("refundNo") String refundNo, ModelMap model) throws Exception {
		PyRefundVO vo = new PyRefundVO();
		vo.setRefundNo(refundNo);
		vo = pyRefundService.retrievePyRefund(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", PyRefundFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", PyRefundFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", pyRefundProcService.retrieveHistory(refundNo));
		return "py/pyRefund/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/py/pyRefund/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("refundNo") String refundNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(refundNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", PyRefundFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("refundNo", refundNo);
		return "redirect:/py/pyRefund/proc.do";
	}

	private void apply(String refundNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			pyRefundProcService.verify(refundNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			pyRefundProcService.receive(refundNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			pyRefundProcService.supplement(refundNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			pyRefundProcService.complete(refundNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			pyRefundProcService.withdraw(refundNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 환급금지급 상태별 현황
	 */
	@RequestMapping(value = "/py/pyRefund/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", pyRefundProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", PyRefundFlow.RULE.getStateNames());
		return "py/pyRefund/summary";
	}
}
