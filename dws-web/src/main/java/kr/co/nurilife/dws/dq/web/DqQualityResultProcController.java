package kr.co.nurilife.dws.dq.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityResultFlow;
import kr.co.nurilife.dws.dq.service.DqQualityResultProcService;
import kr.co.nurilife.dws.dq.service.DqQualityResultService;
import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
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
 * @Class Name : DqQualityResultProcController.java
 * @Description : 품질점검결과 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     장혜린         최초생성
 * @ 2018.01.06     권혁진         CSR-2018-0286 컬럼 추가에 따른 수정
 * @ 2024.10.12     장혜린         CSR-2024-0774 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityResultProcController {

	@Resource(name = "dqQualityResultService")
	private DqQualityResultService dqQualityResultService;

	@Resource(name = "dqQualityResultProcService")
	private DqQualityResultProcService dqQualityResultProcService;

	/**
	 * 품질점검결과 처리 화면
	 */
	@RequestMapping(value = "/dq/dqQualityResult/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("dqResultNo") String dqResultNo, ModelMap model) throws Exception {
		DqQualityResultVO vo = new DqQualityResultVO();
		vo.setDqResultNo(dqResultNo);
		vo = dqQualityResultService.retrieveDqQualityResult(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", DqQualityResultFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", DqQualityResultFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", dqQualityResultProcService.retrieveHistory(dqResultNo));
		return "dq/dqQualityResult/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/dq/dqQualityResult/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("dqResultNo") String dqResultNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(dqResultNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", DqQualityResultFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("dqResultNo", dqResultNo);
		return "redirect:/dq/dqQualityResult/proc.do";
	}

	private void apply(String dqResultNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			dqQualityResultProcService.extract(dqResultNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			dqQualityResultProcService.cleanse(dqResultNo, user, reasonCn);
		} else if ("load".equals(action)) {
			dqQualityResultProcService.load(dqResultNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			dqQualityResultProcService.verify(dqResultNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			dqQualityResultProcService.fail(dqResultNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 품질점검결과 상태별 현황
	 */
	@RequestMapping(value = "/dq/dqQualityResult/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", dqQualityResultProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", DqQualityResultFlow.RULE.getStateNames());
		return "dq/dqQualityResult/summary";
	}
}
