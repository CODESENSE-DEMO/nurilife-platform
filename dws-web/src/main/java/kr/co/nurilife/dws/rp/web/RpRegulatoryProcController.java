package kr.co.nurilife.dws.rp.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpRegulatoryFlow;
import kr.co.nurilife.dws.rp.service.RpRegulatoryProcService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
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
 * @Class Name : RpRegulatoryProcController.java
 * @Description : 감독보고 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     김성훈         최초생성
 * @ 2018.05.25     권혁진         CSR-2018-0294 금감원 지적사항 반영
 * @ 2018.12.27     정수진         CSR-2018-0581 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpRegulatoryProcController {

	@Resource(name = "rpRegulatoryService")
	private RpRegulatoryService rpRegulatoryService;

	@Resource(name = "rpRegulatoryProcService")
	private RpRegulatoryProcService rpRegulatoryProcService;

	/**
	 * 감독보고 처리 화면
	 */
	@RequestMapping(value = "/rp/rpRegulatory/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("regReportNo") String regReportNo, ModelMap model) throws Exception {
		RpRegulatoryVO vo = new RpRegulatoryVO();
		vo.setRegReportNo(regReportNo);
		vo = rpRegulatoryService.retrieveRpRegulatory(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RpRegulatoryFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RpRegulatoryFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rpRegulatoryProcService.retrieveHistory(regReportNo));
		return "rp/rpRegulatory/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rp/rpRegulatory/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("regReportNo") String regReportNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(regReportNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RpRegulatoryFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("regReportNo", regReportNo);
		return "redirect:/rp/rpRegulatory/proc.do";
	}

	private void apply(String regReportNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			rpRegulatoryProcService.extract(regReportNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			rpRegulatoryProcService.cleanse(regReportNo, user, reasonCn);
		} else if ("load".equals(action)) {
			rpRegulatoryProcService.load(regReportNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			rpRegulatoryProcService.verify(regReportNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			rpRegulatoryProcService.fail(regReportNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 감독보고 상태별 현황
	 */
	@RequestMapping(value = "/rp/rpRegulatory/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rpRegulatoryProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RpRegulatoryFlow.RULE.getStateNames());
		return "rp/rpRegulatory/summary";
	}
}
