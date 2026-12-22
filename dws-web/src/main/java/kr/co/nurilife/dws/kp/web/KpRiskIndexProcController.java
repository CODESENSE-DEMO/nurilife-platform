package kr.co.nurilife.dws.kp.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpRiskIndexFlow;
import kr.co.nurilife.dws.kp.service.KpRiskIndexProcService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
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
 * @Class Name : KpRiskIndexProcController.java
 * @Description : 리스크지표 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     정수진         최초생성
 * @ 2023.06.11     서준호         CSR-2023-0337 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpRiskIndexProcController {

	@Resource(name = "kpRiskIndexService")
	private KpRiskIndexService kpRiskIndexService;

	@Resource(name = "kpRiskIndexProcService")
	private KpRiskIndexProcService kpRiskIndexProcService;

	/**
	 * 리스크지표 처리 화면
	 */
	@RequestMapping(value = "/kp/kpRiskIndex/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("riskNo") String riskNo, ModelMap model) throws Exception {
		KpRiskIndexVO vo = new KpRiskIndexVO();
		vo.setRiskNo(riskNo);
		vo = kpRiskIndexService.retrieveKpRiskIndex(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", KpRiskIndexFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", KpRiskIndexFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", kpRiskIndexProcService.retrieveHistory(riskNo));
		return "kp/kpRiskIndex/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/kp/kpRiskIndex/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("riskNo") String riskNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(riskNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", KpRiskIndexFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("riskNo", riskNo);
		return "redirect:/kp/kpRiskIndex/proc.do";
	}

	private void apply(String riskNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			kpRiskIndexProcService.extract(riskNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			kpRiskIndexProcService.cleanse(riskNo, user, reasonCn);
		} else if ("load".equals(action)) {
			kpRiskIndexProcService.load(riskNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			kpRiskIndexProcService.verify(riskNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			kpRiskIndexProcService.fail(riskNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 리스크지표 상태별 현황
	 */
	@RequestMapping(value = "/kp/kpRiskIndex/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", kpRiskIndexProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", KpRiskIndexFlow.RULE.getStateNames());
		return "kp/kpRiskIndex/summary";
	}
}
