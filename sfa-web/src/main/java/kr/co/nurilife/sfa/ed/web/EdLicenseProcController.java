package kr.co.nurilife.sfa.ed.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdLicenseFlow;
import kr.co.nurilife.sfa.ed.service.EdLicenseProcService;
import kr.co.nurilife.sfa.ed.service.EdLicenseService;
import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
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
 * @Class Name : EdLicenseProcController.java
 * @Description : 판매자격 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     정수진         최초생성
 * @ 2023.09.23     한승우         CSR-2023-0470 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdLicenseProcController {

	@Resource(name = "edLicenseService")
	private EdLicenseService edLicenseService;

	@Resource(name = "edLicenseProcService")
	private EdLicenseProcService edLicenseProcService;

	/**
	 * 판매자격 처리 화면
	 */
	@RequestMapping(value = "/ed/edLicense/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("licenseNo") String licenseNo, ModelMap model) throws Exception {
		EdLicenseVO vo = new EdLicenseVO();
		vo.setLicenseNo(licenseNo);
		vo = edLicenseService.retrieveEdLicense(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", EdLicenseFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", EdLicenseFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", edLicenseProcService.retrieveHistory(licenseNo));
		return "ed/edLicense/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ed/edLicense/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("licenseNo") String licenseNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(licenseNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", EdLicenseFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("licenseNo", licenseNo);
		return "redirect:/ed/edLicense/proc.do";
	}

	private void apply(String licenseNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			edLicenseProcService.assign(licenseNo, user, reasonCn);
		} else if ("start".equals(action)) {
			edLicenseProcService.start(licenseNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			edLicenseProcService.hold(licenseNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			edLicenseProcService.complete(licenseNo, user, reasonCn);
		} else if ("close".equals(action)) {
			edLicenseProcService.close(licenseNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 판매자격 상태별 현황
	 */
	@RequestMapping(value = "/ed/edLicense/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", edLicenseProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", EdLicenseFlow.RULE.getStateNames());
		return "ed/edLicense/summary";
	}
}
