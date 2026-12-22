package kr.co.nurilife.dws.st.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StChangeLogFlow;
import kr.co.nurilife.dws.st.service.StChangeLogProcService;
import kr.co.nurilife.dws.st.service.StChangeLogService;
import kr.co.nurilife.dws.st.service.StChangeLogVO;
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
 * @Class Name : StChangeLogProcController.java
 * @Description : 변경분수집 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     신미경         최초생성
 * @ 2020.09.17     서준호         CSR-2020-0800 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StChangeLogProcController {

	@Resource(name = "stChangeLogService")
	private StChangeLogService stChangeLogService;

	@Resource(name = "stChangeLogProcService")
	private StChangeLogProcService stChangeLogProcService;

	/**
	 * 변경분수집 처리 화면
	 */
	@RequestMapping(value = "/st/stChangeLog/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("changeLogNo") String changeLogNo, ModelMap model) throws Exception {
		StChangeLogVO vo = new StChangeLogVO();
		vo.setChangeLogNo(changeLogNo);
		vo = stChangeLogService.retrieveStChangeLog(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", StChangeLogFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", StChangeLogFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", stChangeLogProcService.retrieveHistory(changeLogNo));
		return "st/stChangeLog/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/st/stChangeLog/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("changeLogNo") String changeLogNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(changeLogNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", StChangeLogFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("changeLogNo", changeLogNo);
		return "redirect:/st/stChangeLog/proc.do";
	}

	private void apply(String changeLogNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			stChangeLogProcService.extract(changeLogNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			stChangeLogProcService.cleanse(changeLogNo, user, reasonCn);
		} else if ("load".equals(action)) {
			stChangeLogProcService.load(changeLogNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			stChangeLogProcService.verify(changeLogNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			stChangeLogProcService.fail(changeLogNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 변경분수집 상태별 현황
	 */
	@RequestMapping(value = "/st/stChangeLog/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", stChangeLogProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", StChangeLogFlow.RULE.getStateNames());
		return "st/stChangeLog/summary";
	}
}
