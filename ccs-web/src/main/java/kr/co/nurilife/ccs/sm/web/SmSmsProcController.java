package kr.co.nurilife.ccs.sm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmSmsFlow;
import kr.co.nurilife.ccs.sm.service.SmSmsProcService;
import kr.co.nurilife.ccs.sm.service.SmSmsService;
import kr.co.nurilife.ccs.sm.service.SmSmsVO;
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
 * @Class Name : SmSmsProcController.java
 * @Description : 문자발송 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     임재현         최초생성
 * @ 2015.04.24     권혁진         CSR-2015-0450 조회조건 추가
 * @ 2017.11.27     강민호         CSR-2017-0777 차세대 전환 대응
 * @ 2020.03.26     서준호         CSR-2020-0832 금감원 지적사항 반영
 * @ 2021.04.25     최동욱         CSR-2021-0264 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmSmsProcController {

	@Resource(name = "smSmsService")
	private SmSmsService smSmsService;

	@Resource(name = "smSmsProcService")
	private SmSmsProcService smSmsProcService;

	/**
	 * 문자발송 처리 화면
	 */
	@RequestMapping(value = "/sm/smSms/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("smsNo") String smsNo, ModelMap model) throws Exception {
		SmSmsVO vo = new SmSmsVO();
		vo.setSmsNo(smsNo);
		vo = smSmsService.selectSmSms(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", SmSmsFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", SmSmsFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", smSmsProcService.retrieveHistory(smsNo));
		return "sm/smSms/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/sm/smSms/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("smsNo") String smsNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(smsNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", SmSmsFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("smsNo", smsNo);
		return "redirect:/sm/smSms/proc.do";
	}

	private void apply(String smsNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			smSmsProcService.allocate(smsNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			smSmsProcService.begin(smsNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			smSmsProcService.transfer(smsNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			smSmsProcService.finish(smsNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			smSmsProcService.terminate(smsNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 문자발송 상태별 현황
	 */
	@RequestMapping(value = "/sm/smSms/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", smSmsProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", SmSmsFlow.RULE.getStateNames());
		return "sm/smSms/summary";
	}
}
