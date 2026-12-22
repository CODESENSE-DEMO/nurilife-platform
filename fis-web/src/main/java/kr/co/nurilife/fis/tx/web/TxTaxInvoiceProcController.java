package kr.co.nurilife.fis.tx.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceFlow;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceProcService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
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
 * @Class Name : TxTaxInvoiceProcController.java
 * @Description : 세금계산서 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     강민호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxTaxInvoiceProcController {

	@Resource(name = "txTaxInvoiceService")
	private TxTaxInvoiceService txTaxInvoiceService;

	@Resource(name = "txTaxInvoiceProcService")
	private TxTaxInvoiceProcService txTaxInvoiceProcService;

	/**
	 * 세금계산서 처리 화면
	 */
	@RequestMapping(value = "/tx/txTaxInvoice/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("invoiceNo") String invoiceNo, ModelMap model) throws Exception {
		TxTaxInvoiceVO vo = new TxTaxInvoiceVO();
		vo.setInvoiceNo(invoiceNo);
		vo = txTaxInvoiceService.selectTxTaxInvoice(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", TxTaxInvoiceFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", TxTaxInvoiceFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", txTaxInvoiceProcService.retrieveHistory(invoiceNo));
		return "tx/txTaxInvoice/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/tx/txTaxInvoice/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("invoiceNo") String invoiceNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(invoiceNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", TxTaxInvoiceFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("invoiceNo", invoiceNo);
		return "redirect:/tx/txTaxInvoice/proc.do";
	}

	private void apply(String invoiceNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			txTaxInvoiceProcService.requestAprv(invoiceNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			txTaxInvoiceProcService.approve(invoiceNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			txTaxInvoiceProcService.reject(invoiceNo, user, reasonCn);
		} else if ("post".equals(action)) {
			txTaxInvoiceProcService.post(invoiceNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			txTaxInvoiceProcService.cancel(invoiceNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 세금계산서 상태별 현황
	 */
	@RequestMapping(value = "/tx/txTaxInvoice/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", txTaxInvoiceProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", TxTaxInvoiceFlow.RULE.getStateNames());
		return "tx/txTaxInvoice/summary";
	}
}
