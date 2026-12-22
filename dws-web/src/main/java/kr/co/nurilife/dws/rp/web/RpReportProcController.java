package kr.co.nurilife.dws.rp.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpReportFlow;
import kr.co.nurilife.dws.rp.service.RpReportProcService;
import kr.co.nurilife.dws.rp.service.RpReportService;
import kr.co.nurilife.dws.rp.service.RpReportVO;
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
 * @Class Name : RpReportProcController.java
 * @Description : 정형보고서 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     임재현         최초생성
 * @ 2020.06.04     김성훈         CSR-2020-0559 신규 상품 대응
 * @ 2023.12.09     강민호         CSR-2023-0026 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpReportProcController {

	@Resource(name = "rpReportService")
	private RpReportService rpReportService;

	@Resource(name = "rpReportProcService")
	private RpReportProcService rpReportProcService;

	/**
	 * 정형보고서 처리 화면
	 */
	@RequestMapping(value = "/rp/rpReport/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("reportNo") String reportNo, ModelMap model) throws Exception {
		RpReportVO vo = new RpReportVO();
		vo.setReportNo(reportNo);
		vo = rpReportService.retrieveRpReport(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RpReportFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RpReportFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rpReportProcService.retrieveHistory(reportNo));
		return "rp/rpReport/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rp/rpReport/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("reportNo") String reportNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(reportNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RpReportFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("reportNo", reportNo);
		return "redirect:/rp/rpReport/proc.do";
	}

	private void apply(String reportNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			rpReportProcService.extract(reportNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			rpReportProcService.cleanse(reportNo, user, reasonCn);
		} else if ("load".equals(action)) {
			rpReportProcService.load(reportNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			rpReportProcService.verify(reportNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			rpReportProcService.fail(reportNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 정형보고서 상태별 현황
	 */
	@RequestMapping(value = "/rp/rpReport/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rpReportProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RpReportFlow.RULE.getStateNames());
		return "rp/rpReport/summary";
	}
}
