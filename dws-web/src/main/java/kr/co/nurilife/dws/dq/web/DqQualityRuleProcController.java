package kr.co.nurilife.dws.dq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityRuleFlow;
import kr.co.nurilife.dws.dq.service.DqQualityRuleProcService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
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
 * @Class Name : DqQualityRuleProcController.java
 * @Description : 품질규칙 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     강민호         최초생성
 * @ 2019.11.06     박지영         CSR-2019-0790 차세대 전환 대응
 * @ 2020.02.24     윤태식         CSR-2020-0362 페이징 오류 수정
 * @ 2022.02.17     권혁진         CSR-2022-0246 운영 오류 수정
 * @ 2024.06.10     서준호         CSR-2024-0881 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityRuleProcController {

	@Resource(name = "dqQualityRuleService")
	private DqQualityRuleService dqQualityRuleService;

	@Resource(name = "dqQualityRuleProcService")
	private DqQualityRuleProcService dqQualityRuleProcService;

	/**
	 * 품질규칙 처리 화면
	 */
	@RequestMapping(value = "/dq/dqQualityRule/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("dqRuleNo") String dqRuleNo, ModelMap model) throws Exception {
		DqQualityRuleVO vo = new DqQualityRuleVO();
		vo.setDqRuleNo(dqRuleNo);
		vo = dqQualityRuleService.retrieveDqQualityRule(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", DqQualityRuleFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", DqQualityRuleFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", dqQualityRuleProcService.retrieveHistory(dqRuleNo));
		return "dq/dqQualityRule/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/dq/dqQualityRule/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("dqRuleNo") String dqRuleNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(dqRuleNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", DqQualityRuleFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("dqRuleNo", dqRuleNo);
		return "redirect:/dq/dqQualityRule/proc.do";
	}

	private void apply(String dqRuleNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			dqQualityRuleProcService.extract(dqRuleNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			dqQualityRuleProcService.cleanse(dqRuleNo, user, reasonCn);
		} else if ("load".equals(action)) {
			dqQualityRuleProcService.load(dqRuleNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			dqQualityRuleProcService.verify(dqRuleNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			dqQualityRuleProcService.fail(dqRuleNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 품질규칙 상태별 현황
	 */
	@RequestMapping(value = "/dq/dqQualityRule/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", dqQualityRuleProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", DqQualityRuleFlow.RULE.getStateNames());
		return "dq/dqQualityRule/summary";
	}
}
