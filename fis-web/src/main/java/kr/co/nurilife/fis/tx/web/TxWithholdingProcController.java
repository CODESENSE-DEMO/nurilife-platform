package kr.co.nurilife.fis.tx.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxWithholdingFlow;
import kr.co.nurilife.fis.tx.service.TxWithholdingProcService;
import kr.co.nurilife.fis.tx.service.TxWithholdingService;
import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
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
 * @Class Name : TxWithholdingProcController.java
 * @Description : 원천세 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxWithholdingProcController {

	@Resource(name = "txWithholdingService")
	private TxWithholdingService txWithholdingService;

	@Resource(name = "txWithholdingProcService")
	private TxWithholdingProcService txWithholdingProcService;

	/**
	 * 원천세 처리 화면
	 */
	@RequestMapping(value = "/tx/txWithholding/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("withholdNo") String withholdNo, ModelMap model) throws Exception {
		TxWithholdingVO vo = new TxWithholdingVO();
		vo.setWithholdNo(withholdNo);
		vo = txWithholdingService.selectTxWithholding(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", TxWithholdingFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", TxWithholdingFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", txWithholdingProcService.retrieveHistory(withholdNo));
		return "tx/txWithholding/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/tx/txWithholding/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("withholdNo") String withholdNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(withholdNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", TxWithholdingFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("withholdNo", withholdNo);
		return "redirect:/tx/txWithholding/proc.do";
	}

	private void apply(String withholdNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			txWithholdingProcService.requestAprv(withholdNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			txWithholdingProcService.approve(withholdNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			txWithholdingProcService.reject(withholdNo, user, reasonCn);
		} else if ("post".equals(action)) {
			txWithholdingProcService.post(withholdNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			txWithholdingProcService.cancel(withholdNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 원천세 상태별 현황
	 */
	@RequestMapping(value = "/tx/txWithholding/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", txWithholdingProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", TxWithholdingFlow.RULE.getStateNames());
		return "tx/txWithholding/summary";
	}
}
