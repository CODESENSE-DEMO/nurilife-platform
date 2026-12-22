package kr.co.nurilife.dws.kp.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpKpiFlow;
import kr.co.nurilife.dws.kp.service.KpKpiProcService;
import kr.co.nurilife.dws.kp.service.KpKpiService;
import kr.co.nurilife.dws.kp.service.KpKpiVO;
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
 * @Class Name : KpKpiProcController.java
 * @Description : 핵심지표 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     김성훈         최초생성
 * @ 2024.07.06     조은비         CSR-2024-0315 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpKpiProcController {

	@Resource(name = "kpKpiService")
	private KpKpiService kpKpiService;

	@Resource(name = "kpKpiProcService")
	private KpKpiProcService kpKpiProcService;

	/**
	 * 핵심지표 처리 화면
	 */
	@RequestMapping(value = "/kp/kpKpi/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("kpiNo") String kpiNo, ModelMap model) throws Exception {
		KpKpiVO vo = new KpKpiVO();
		vo.setKpiNo(kpiNo);
		vo = kpKpiService.retrieveKpKpi(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", KpKpiFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", KpKpiFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", kpKpiProcService.retrieveHistory(kpiNo));
		return "kp/kpKpi/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/kp/kpKpi/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("kpiNo") String kpiNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(kpiNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", KpKpiFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("kpiNo", kpiNo);
		return "redirect:/kp/kpKpi/proc.do";
	}

	private void apply(String kpiNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			kpKpiProcService.extract(kpiNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			kpKpiProcService.cleanse(kpiNo, user, reasonCn);
		} else if ("load".equals(action)) {
			kpKpiProcService.load(kpiNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			kpKpiProcService.verify(kpiNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			kpKpiProcService.fail(kpiNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 핵심지표 상태별 현황
	 */
	@RequestMapping(value = "/kp/kpKpi/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", kpKpiProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", KpKpiFlow.RULE.getStateNames());
		return "kp/kpKpi/summary";
	}
}
