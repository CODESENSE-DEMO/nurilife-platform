package kr.co.nurilife.dws.dm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimCustomerFlow;
import kr.co.nurilife.dws.dm.service.DmDimCustomerProcService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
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
 * @Class Name : DmDimCustomerProcController.java
 * @Description : 고객차원 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     조은비         최초생성
 * @ 2018.01.18     최동욱         CSR-2018-0039 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimCustomerProcController {

	@Resource(name = "dmDimCustomerService")
	private DmDimCustomerService dmDimCustomerService;

	@Resource(name = "dmDimCustomerProcService")
	private DmDimCustomerProcService dmDimCustomerProcService;

	/**
	 * 고객차원 처리 화면
	 */
	@RequestMapping(value = "/dm/dmDimCustomer/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("custKey") String custKey, ModelMap model) throws Exception {
		DmDimCustomerVO vo = new DmDimCustomerVO();
		vo.setCustKey(custKey);
		vo = dmDimCustomerService.retrieveDmDimCustomer(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", DmDimCustomerFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", DmDimCustomerFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", dmDimCustomerProcService.retrieveHistory(custKey));
		return "dm/dmDimCustomer/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/dm/dmDimCustomer/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("custKey") String custKey, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(custKey, action, reasonCn, user);
			redirect.addFlashAttribute("message", DmDimCustomerFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("custKey", custKey);
		return "redirect:/dm/dmDimCustomer/proc.do";
	}

	private void apply(String custKey, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			dmDimCustomerProcService.extract(custKey, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			dmDimCustomerProcService.cleanse(custKey, user, reasonCn);
		} else if ("load".equals(action)) {
			dmDimCustomerProcService.load(custKey, user, reasonCn);
		} else if ("verify".equals(action)) {
			dmDimCustomerProcService.verify(custKey, user, reasonCn);
		} else if ("fail".equals(action)) {
			dmDimCustomerProcService.fail(custKey, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 고객차원 상태별 현황
	 */
	@RequestMapping(value = "/dm/dmDimCustomer/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", dmDimCustomerProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", DmDimCustomerFlow.RULE.getStateNames());
		return "dm/dmDimCustomer/summary";
	}
}
