package kr.co.nurilife.dws.st.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StEtlJobFlow;
import kr.co.nurilife.dws.st.service.StEtlJobProcService;
import kr.co.nurilife.dws.st.service.StEtlJobService;
import kr.co.nurilife.dws.st.service.StEtlJobVO;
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
 * @Class Name : StEtlJobProcController.java
 * @Description : 적재작업 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     정수진         최초생성
 * @ 2019.03.03     한승우         CSR-2019-0520 개인정보 마스킹 적용
 * @ 2019.12.14     강민호         CSR-2019-0865 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StEtlJobProcController {

	@Resource(name = "stEtlJobService")
	private StEtlJobService stEtlJobService;

	@Resource(name = "stEtlJobProcService")
	private StEtlJobProcService stEtlJobProcService;

	/**
	 * 적재작업 처리 화면
	 */
	@RequestMapping(value = "/st/stEtlJob/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("etlJobNo") String etlJobNo, ModelMap model) throws Exception {
		StEtlJobVO vo = new StEtlJobVO();
		vo.setEtlJobNo(etlJobNo);
		vo = stEtlJobService.retrieveStEtlJob(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", StEtlJobFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", StEtlJobFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", stEtlJobProcService.retrieveHistory(etlJobNo));
		return "st/stEtlJob/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/st/stEtlJob/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("etlJobNo") String etlJobNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(etlJobNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", StEtlJobFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("etlJobNo", etlJobNo);
		return "redirect:/st/stEtlJob/proc.do";
	}

	private void apply(String etlJobNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			stEtlJobProcService.extract(etlJobNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			stEtlJobProcService.cleanse(etlJobNo, user, reasonCn);
		} else if ("load".equals(action)) {
			stEtlJobProcService.load(etlJobNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			stEtlJobProcService.verify(etlJobNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			stEtlJobProcService.fail(etlJobNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 적재작업 상태별 현황
	 */
	@RequestMapping(value = "/st/stEtlJob/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", stEtlJobProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", StEtlJobFlow.RULE.getStateNames());
		return "st/stEtlJob/summary";
	}
}
