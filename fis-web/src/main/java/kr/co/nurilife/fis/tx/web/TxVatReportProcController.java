package kr.co.nurilife.fis.tx.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxVatReportFlow;
import kr.co.nurilife.fis.tx.service.TxVatReportProcService;
import kr.co.nurilife.fis.tx.service.TxVatReportService;
import kr.co.nurilife.fis.tx.service.TxVatReportVO;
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
 * @Class Name : TxVatReportProcController.java
 * @Description : 부가세신고 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     오지은         최초생성
 * @ 2014.06.23     오지은         CSR-2014-0855 검색조건 기본값 변경
 * @ 2016.06.16     권혁진         CSR-2016-0299 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxVatReportProcController {

	@Resource(name = "txVatReportService")
	private TxVatReportService txVatReportService;

	@Resource(name = "txVatReportProcService")
	private TxVatReportProcService txVatReportProcService;

	/**
	 * 부가세신고 처리 화면
	 */
	@RequestMapping(value = "/tx/txVatReport/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("vatReportNo") String vatReportNo, ModelMap model) throws Exception {
		TxVatReportVO vo = new TxVatReportVO();
		vo.setVatReportNo(vatReportNo);
		vo = txVatReportService.selectTxVatReport(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", TxVatReportFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", TxVatReportFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", txVatReportProcService.retrieveHistory(vatReportNo));
		return "tx/txVatReport/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/tx/txVatReport/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("vatReportNo") String vatReportNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(vatReportNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", TxVatReportFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("vatReportNo", vatReportNo);
		return "redirect:/tx/txVatReport/proc.do";
	}

	private void apply(String vatReportNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			txVatReportProcService.requestAprv(vatReportNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			txVatReportProcService.approve(vatReportNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			txVatReportProcService.reject(vatReportNo, user, reasonCn);
		} else if ("post".equals(action)) {
			txVatReportProcService.post(vatReportNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			txVatReportProcService.cancel(vatReportNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 부가세신고 상태별 현황
	 */
	@RequestMapping(value = "/tx/txVatReport/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", txVatReportProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", TxVatReportFlow.RULE.getStateNames());
		return "tx/txVatReport/summary";
	}
}
