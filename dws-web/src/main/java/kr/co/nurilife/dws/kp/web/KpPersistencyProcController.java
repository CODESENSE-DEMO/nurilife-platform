package kr.co.nurilife.dws.kp.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpPersistencyFlow;
import kr.co.nurilife.dws.kp.service.KpPersistencyProcService;
import kr.co.nurilife.dws.kp.service.KpPersistencyService;
import kr.co.nurilife.dws.kp.service.KpPersistencyVO;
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
 * @Class Name : KpPersistencyProcController.java
 * @Description : 유지율지표 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     정수진         최초생성
 * @ 2018.07.22     박지영         CSR-2018-0387 성능 개선(인덱스 힌트 추가)
 * @ 2024.11.23     권혁진         CSR-2024-0796 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpPersistencyProcController {

	@Resource(name = "kpPersistencyService")
	private KpPersistencyService kpPersistencyService;

	@Resource(name = "kpPersistencyProcService")
	private KpPersistencyProcService kpPersistencyProcService;

	/**
	 * 유지율지표 처리 화면
	 */
	@RequestMapping(value = "/kp/kpPersistency/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("persistNo") String persistNo, ModelMap model) throws Exception {
		KpPersistencyVO vo = new KpPersistencyVO();
		vo.setPersistNo(persistNo);
		vo = kpPersistencyService.retrieveKpPersistency(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", KpPersistencyFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", KpPersistencyFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", kpPersistencyProcService.retrieveHistory(persistNo));
		return "kp/kpPersistency/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/kp/kpPersistency/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("persistNo") String persistNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(persistNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", KpPersistencyFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("persistNo", persistNo);
		return "redirect:/kp/kpPersistency/proc.do";
	}

	private void apply(String persistNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			kpPersistencyProcService.extract(persistNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			kpPersistencyProcService.cleanse(persistNo, user, reasonCn);
		} else if ("load".equals(action)) {
			kpPersistencyProcService.load(persistNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			kpPersistencyProcService.verify(persistNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			kpPersistencyProcService.fail(persistNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 유지율지표 상태별 현황
	 */
	@RequestMapping(value = "/kp/kpPersistency/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", kpPersistencyProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", KpPersistencyFlow.RULE.getStateNames());
		return "kp/kpPersistency/summary";
	}
}
