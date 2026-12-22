package kr.co.nurilife.cpt.sc.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertFlow;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertProcService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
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
 * @Class Name : ScFraudAlertProcController.java
 * @Description : 이상거래탐지 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     윤태식         최초생성
 * @ 2020.01.22     박지영         CSR-2020-0715 검색조건 기본값 변경
 * @ 2020.01.27     임재현         CSR-2020-0442 조회조건 추가
 * @ 2021.12.12     윤태식         CSR-2021-0526 권한 체크 추가
 * @ 2023.07.18     박지영         CSR-2023-0775 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScFraudAlertProcController {

	@Resource(name = "scFraudAlertService")
	private ScFraudAlertService scFraudAlertService;

	@Resource(name = "scFraudAlertProcService")
	private ScFraudAlertProcService scFraudAlertProcService;

	/**
	 * 이상거래탐지 처리 화면
	 */
	@RequestMapping(value = "/sc/scFraudAlert/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("alertNo") String alertNo, ModelMap model) throws Exception {
		ScFraudAlertVO vo = new ScFraudAlertVO();
		vo.setAlertNo(alertNo);
		vo = scFraudAlertService.retrieveScFraudAlert(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ScFraudAlertFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ScFraudAlertFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", scFraudAlertProcService.retrieveHistory(alertNo));
		return "sc/scFraudAlert/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/sc/scFraudAlert/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("alertNo") String alertNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(alertNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ScFraudAlertFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("alertNo", alertNo);
		return "redirect:/sc/scFraudAlert/proc.do";
	}

	private void apply(String alertNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			scFraudAlertProcService.verify(alertNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			scFraudAlertProcService.receive(alertNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			scFraudAlertProcService.supplement(alertNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			scFraudAlertProcService.complete(alertNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			scFraudAlertProcService.withdraw(alertNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 이상거래탐지 상태별 현황
	 */
	@RequestMapping(value = "/sc/scFraudAlert/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", scFraudAlertProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ScFraudAlertFlow.RULE.getStateNames());
		return "sc/scFraudAlert/summary";
	}
}
