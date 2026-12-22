package kr.co.nurilife.sfa.rm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmContTransferFlow;
import kr.co.nurilife.sfa.rm.service.RmContTransferProcService;
import kr.co.nurilife.sfa.rm.service.RmContTransferService;
import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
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
 * @Class Name : RmContTransferProcController.java
 * @Description : 계약이관 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     임재현         최초생성
 * @ 2019.04.09     서준호         CSR-2019-0170 불필요 로그 정리
 * @ 2020.08.03     정수진         CSR-2020-0828 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmContTransferProcController {

	@Resource(name = "rmContTransferService")
	private RmContTransferService rmContTransferService;

	@Resource(name = "rmContTransferProcService")
	private RmContTransferProcService rmContTransferProcService;

	/**
	 * 계약이관 처리 화면
	 */
	@RequestMapping(value = "/rm/rmContTransfer/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("contTransferNo") String contTransferNo, ModelMap model) throws Exception {
		RmContTransferVO vo = new RmContTransferVO();
		vo.setContTransferNo(contTransferNo);
		vo = rmContTransferService.retrieveRmContTransfer(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", RmContTransferFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", RmContTransferFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", rmContTransferProcService.retrieveHistory(contTransferNo));
		return "rm/rmContTransfer/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/rm/rmContTransfer/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("contTransferNo") String contTransferNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(contTransferNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", RmContTransferFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("contTransferNo", contTransferNo);
		return "redirect:/rm/rmContTransfer/proc.do";
	}

	private void apply(String contTransferNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			rmContTransferProcService.assign(contTransferNo, user, reasonCn);
		} else if ("start".equals(action)) {
			rmContTransferProcService.start(contTransferNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			rmContTransferProcService.hold(contTransferNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			rmContTransferProcService.complete(contTransferNo, user, reasonCn);
		} else if ("close".equals(action)) {
			rmContTransferProcService.close(contTransferNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 계약이관 상태별 현황
	 */
	@RequestMapping(value = "/rm/rmContTransfer/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", rmContTransferProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", RmContTransferFlow.RULE.getStateNames());
		return "rm/rmContTransfer/summary";
	}
}
