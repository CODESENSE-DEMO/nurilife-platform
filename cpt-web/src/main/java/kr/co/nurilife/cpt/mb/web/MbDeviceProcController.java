package kr.co.nurilife.cpt.mb.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbDeviceFlow;
import kr.co.nurilife.cpt.mb.service.MbDeviceProcService;
import kr.co.nurilife.cpt.mb.service.MbDeviceService;
import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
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
 * @Class Name : MbDeviceProcController.java
 * @Description : 등록기기 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     임재현         최초생성
 * @ 2023.02.02     강민호         CSR-2023-0886 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbDeviceProcController {

	@Resource(name = "mbDeviceService")
	private MbDeviceService mbDeviceService;

	@Resource(name = "mbDeviceProcService")
	private MbDeviceProcService mbDeviceProcService;

	/**
	 * 등록기기 처리 화면
	 */
	@RequestMapping(value = "/mb/mbDevice/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("deviceNo") String deviceNo, ModelMap model) throws Exception {
		MbDeviceVO vo = new MbDeviceVO();
		vo.setDeviceNo(deviceNo);
		vo = mbDeviceService.retrieveMbDevice(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", MbDeviceFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", MbDeviceFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", mbDeviceProcService.retrieveHistory(deviceNo));
		return "mb/mbDevice/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/mb/mbDevice/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("deviceNo") String deviceNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(deviceNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", MbDeviceFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("deviceNo", deviceNo);
		return "redirect:/mb/mbDevice/proc.do";
	}

	private void apply(String deviceNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			mbDeviceProcService.verify(deviceNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			mbDeviceProcService.receive(deviceNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			mbDeviceProcService.supplement(deviceNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			mbDeviceProcService.complete(deviceNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			mbDeviceProcService.withdraw(deviceNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 등록기기 상태별 현황
	 */
	@RequestMapping(value = "/mb/mbDevice/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", mbDeviceProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", MbDeviceFlow.RULE.getStateNames());
		return "mb/mbDevice/summary";
	}
}
