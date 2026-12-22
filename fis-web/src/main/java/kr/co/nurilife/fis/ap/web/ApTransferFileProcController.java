package kr.co.nurilife.fis.ap.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApTransferFileFlow;
import kr.co.nurilife.fis.ap.service.ApTransferFileProcService;
import kr.co.nurilife.fis.ap.service.ApTransferFileService;
import kr.co.nurilife.fis.ap.service.ApTransferFileVO;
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
 * @Class Name : ApTransferFileProcController.java
 * @Description : 이체파일 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     김성훈         최초생성
 * @ 2013.02.08     조은비         CSR-2013-0099 개인정보 마스킹 적용
 * @ 2016.01.23     최동욱         CSR-2016-0779 상품 개정 반영
 * @ 2016.06.03     김성훈         CSR-2016-0674 운영 오류 수정
 * @ 2019.05.12     이정민         CSR-2019-0811 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApTransferFileProcController {

	@Resource(name = "apTransferFileService")
	private ApTransferFileService apTransferFileService;

	@Resource(name = "apTransferFileProcService")
	private ApTransferFileProcService apTransferFileProcService;

	/**
	 * 이체파일 처리 화면
	 */
	@RequestMapping(value = "/ap/apTransferFile/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("transferNo") String transferNo, ModelMap model) throws Exception {
		ApTransferFileVO vo = new ApTransferFileVO();
		vo.setTransferNo(transferNo);
		vo = apTransferFileService.selectApTransferFile(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ApTransferFileFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ApTransferFileFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", apTransferFileProcService.retrieveHistory(transferNo));
		return "ap/apTransferFile/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ap/apTransferFile/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("transferNo") String transferNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(transferNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ApTransferFileFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("transferNo", transferNo);
		return "redirect:/ap/apTransferFile/proc.do";
	}

	private void apply(String transferNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			apTransferFileProcService.requestAprv(transferNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			apTransferFileProcService.approve(transferNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			apTransferFileProcService.reject(transferNo, user, reasonCn);
		} else if ("post".equals(action)) {
			apTransferFileProcService.post(transferNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			apTransferFileProcService.cancel(transferNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 이체파일 상태별 현황
	 */
	@RequestMapping(value = "/ap/apTransferFile/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", apTransferFileProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ApTransferFileFlow.RULE.getStateNames());
		return "ap/apTransferFile/summary";
	}
}
