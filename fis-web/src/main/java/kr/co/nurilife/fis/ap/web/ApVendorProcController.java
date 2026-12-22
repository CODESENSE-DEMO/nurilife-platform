package kr.co.nurilife.fis.ap.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApVendorFlow;
import kr.co.nurilife.fis.ap.service.ApVendorProcService;
import kr.co.nurilife.fis.ap.service.ApVendorService;
import kr.co.nurilife.fis.ap.service.ApVendorVO;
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
 * @Class Name : ApVendorProcController.java
 * @Description : 거래처 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     박지영         최초생성
 * @ 2014.07.09     한승우         CSR-2014-0616 예외처리 보완
 * @ 2018.09.17     한승우         CSR-2018-0427 차세대 전환 대응
 * @ 2023.02.16     강민호         CSR-2023-0840 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApVendorProcController {

	@Resource(name = "apVendorService")
	private ApVendorService apVendorService;

	@Resource(name = "apVendorProcService")
	private ApVendorProcService apVendorProcService;

	/**
	 * 거래처 처리 화면
	 */
	@RequestMapping(value = "/ap/apVendor/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("vendorCd") String vendorCd, ModelMap model) throws Exception {
		ApVendorVO vo = new ApVendorVO();
		vo.setVendorCd(vendorCd);
		vo = apVendorService.selectApVendor(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ApVendorFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ApVendorFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", apVendorProcService.retrieveHistory(vendorCd));
		return "ap/apVendor/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ap/apVendor/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("vendorCd") String vendorCd, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(vendorCd, action, reasonCn, user);
			redirect.addFlashAttribute("message", ApVendorFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("vendorCd", vendorCd);
		return "redirect:/ap/apVendor/proc.do";
	}

	private void apply(String vendorCd, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			apVendorProcService.requestAprv(vendorCd, user, reasonCn);
		} else if ("approve".equals(action)) {
			apVendorProcService.approve(vendorCd, user, reasonCn);
		} else if ("reject".equals(action)) {
			apVendorProcService.reject(vendorCd, user, reasonCn);
		} else if ("post".equals(action)) {
			apVendorProcService.post(vendorCd, user, reasonCn);
		} else if ("cancel".equals(action)) {
			apVendorProcService.cancel(vendorCd, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 거래처 상태별 현황
	 */
	@RequestMapping(value = "/ap/apVendor/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", apVendorProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ApVendorFlow.RULE.getStateNames());
		return "ap/apVendor/summary";
	}
}
